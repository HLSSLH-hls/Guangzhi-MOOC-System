
<script>

import CloudFilePicker from "@/views/FileSystem/CloudFilePicker.vue";
import request from "@/utils/request";

export default {
  name: "CourseEditCatelogueView",
  props:["courseId"],
  components: { CloudFilePicker },
  created() {
    this.load()
  },
  computed: {
    coursewareIconMap() {
      return {
        VIDEO: "el-icon-video-camera",
        AUDIO:"el-icon-headset",
        PPT: "el-icon-s-marketing",
        PDF: "el-icon-tickets",
        Assignment: "el-icon-edit-outline",
        RichText: "el-icon-document",
        Quiz: "el-icon-s-order",
        OTHER_FILE:"el-icon-folder",
      };
    },
  },
  data() {
    return {
      courseName:'默认名称',
      courseInfo:{},
      user:{},
      currentUser:{},
      loading: false,//用于删除或新增时操作
      file_loading: null,
      allSelected:false,
      allExpanded:false,
      selectedRows:[],
      checkbox_not_selected: true,
      activeChapter:null,//用于鼠标hover上去后加载数据
      currentNodeRequireFile: false,
      currentNodeFileUploaded: false,
      checkForFileChange: false,//用于编辑课件时判断
      draggedNode: null,
      selectedFile: null,
      to_upload_file: {
        file_content:null,
        file_name:"",
        file_cs_type: '',
        file_path_for_request:'',
        file_postfix: ''
      }, // 文件内容
      // data: JSON.parse(JSON.stringify(chapters)),
      currentChapOrSecName: "",
      currentEditingNode: null,//用于显示当前编辑的节点
      showFileSelection:false,
      serverFiles: [
        { id: 1, name: '文件1.pptx', size: '10MB', date: '2024-01-01' },
        { id: 2, name: '文件2.pdf', size: '5MB', date: '2024-02-15' },
        { id: 3, name: '文件3.docx', size: '3MB', date: '2024-03-10' },
        // 更多文件...
      ],
      chapters: [
        {
        id: 1,
        label:"",
        data:{
          is_chapter: true,
          is_courseware: false,
          is_complete: false,
          chapter_id: null,
          courseware_id: null,
          section_head_str: "1",
          section_head_name: "第1章",
          section_title_name: "示例章名",
          basic_info: "",
          material_type: "",
          content: "",
          file_id: null,
          file_name: "",
          file_size: null
        },
        children: [
          {
            id: 2,
            label: "第1-1节",
            data: {
              is_chapter: true,
              is_courseware: false,
              is_complete: false,
              chapter_id: null,
              courseware_id: null,
              section_head_str: "1-1",
              section_head_name: "第1-1节",
              section_title_name: "示例节名",
              basic_info: "",
              material_type: "",
              content: "",
              file_id: null,
              file_name: "",
              file_size: null
            },
            children:[]
          },
          // { id:3,
          //   sectionNumber: 2,
          //   sequenceNumberStr: "1-2",
          //   info:"",
          //   type:"section",
          //   name:"第1-2节",
          //   title_name:"",
          //   children: []}

        ]}
      ],
      //Used to store courseware_index temporarily
      sectionNumeber:[],
      definedProp: {
        children: "children",
        label: "name"
      },
      courseStatus: localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]["publishedStatus"]:{},
      newModule:{
        id: 4,
        label: "",
        data: {
          is_chapter: false,
          is_courseware: true,
          is_complete: false,
          chapter_id: null,
          courseware_id: null,
          section_head_str: "",
          section_head_name: "",
          section_title_name: "",
          basic_info: "",
          material_type: "",
          content: "",
          file_id: null,
          file_name: "",
          file_size: null
        },
        children:[]
      },
      newModule1: {
        id:4,
        parent_id:-1,
        sectionNumber:0,
        sequenceNumberStr:"",
        name:"",
        courseware_type: '', // 课件类型
        type:'courseware',//用于辨别是section还是课件，以便el-tree渲染
        title_name: '',
        content: '', // 课件内容
        file: {
          file_content:1,
          file_name:"",
          file_cs_type: '',
          //file_size:0,
          file_path_for_request:3
        }, // 文件内容
        file_uploaded:false,
        isComplete: false, // 完成状态
        children:[]//和树形控件的prop保持一致
      },
      coursewareTypes: [
        { label:"视频",value: 'VIDEO', requiresFile: true },
        { label:"音频",value: 'AUDIO', requiresFile: true },
        { label:"PPT演示",value: 'PPT', requiresFile: true },
        { label:"PDF",value: 'PDF', requiresFile: true },
        { label:"作业",value: 'Assignment', requiresFile: true },
        { label:"富文本",value: 'RichText', requiresFile: false},
        { label:"测验",value: 'Quiz', requiresFile: true},
        { label:"其它类型文件",value:'OTHER_FILE',requiresFile: true }
      ],
      fileUploadRules: {
        VIDEO: ['mp4', 'avi'],
        AUDIO: ['mp3','wmv'],
        PPT: ['ppt', 'pptx'],
        PDF: ['pdf'],
        Assignment: ['doc', 'docx', 'pdf','zip','html','md'],
        OTHER_FILE:[],
        Quiz:['doc','docx','pdf','zip','html','md'],
      },
      addChapterDialogVisible:false,
      editChapterDialogVisible:false,
      addModuleDialogVisible: false,
      editModuleDialogVisible: false,
      currentChapterIndex: null
    };
  },

  methods: {
    //使用时间：
    //(1)初始化页面的时候（2）新增，删除某条数据以后使用load
    load(){
      this.user = localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{}
      this.courseInfo = localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]:{}
      this.currentUser = this.user
      //console.log(this.user)//没有显示
      const courseId = this.$route.params.courseId;
      //console.log("courseId is:",courseId);
      request.get(`course-section/tree/${courseId}`).then(res => {
        if(res.code === "0"){
          // console.log(res.data);
          // console.log(this.user)//显示了
          if(res.data.length === 0){
            this.initializeData()
          }
          else{
            this.chapters = res.data;
          }
        }
      })
    },
    initializeData(){
      //console.log(this.chapters)
      this.AddToBackEnd(this.chapters[0].data)
      //console.log("now to add children")
      this.AddToBackEnd(this.chapters[0].children[0].data)
    },
    async AddToBackEnd(data){
      //如果添加成功，
      //console.log("add childrenbackend if 2")
      this.loading = true;
      try{
        const res = await request.post(`course-section/add/${this.$route.params.courseId}`,data);

        if(res.code === "0"){
          //console.log(res.data);
          this.$message({
            message: "成功完成添加操作",
            type: 'success'
          });



          // if(res.data.length === 0){
          //   this.initializeData()2
          // }
          // else{
          //   this.chapters = res.data;
          // }

        }
        this.loading = false;
        this.load()
      }catch (error){
        this.$message({
          message: "添加操作过程中前端出现问题",
          type: 'error'
        });
        this.loading = false;
      }


    },
    async EditToBackEnd(data){
      //如果添加成功，
      //console.log("add childrenbackend if 2")
      this.loading = true;
      try{
        const res = await request.put(`course-section/update/${this.$route.params.courseId}`,data);

        if(res.code === "0"){
          //console.log(res.data);
          this.$message({
            message: "成功完成更新操作",
            type: 'success'
          });



        }
        this.loading = false;
      }catch (error){
        this.$message({
          message: "更新操作过程中前端出现问题",
          type: 'error'
        });
        this.loading = false;
      }


    },
    async DeleteFromBackEnd(data) {
      //如果添加成功，
      //console.log("add childrenbackend if 2")
      this.loading = true;
      try {
        const res = await request.post(`course-section/delete/${this.$route.params.courseId}`, data);

        if (res.code === "0") {
          //console.log(res.data);
          this.$message({
            message: "成功完成删除操作",
            type: 'success'
          });

        }
        else{
          this.$message({
            message: "未成功完成删除操作",
            type: 'error'
          });
        }
        this.loading = false;
        this.load();
      } catch (error) {
        this.$message({
          message: "删除操作过程中前端出现问题",
          type: 'error'
        });
        this.loading = false;
      }

    },
    resetNewModule(){
      this.newModule = {
        id: 4,
        label: "",
        data: {
          is_chapter: false,
          is_courseware: true,
          is_complete: false,
          chapter_id: null,
          courseware_id: null,
          section_head_str: "",
          section_head_name: "",
          section_title_name: "",
          basic_info: "",
          material_type: "",
          content: "",
          file_id: null,
          file_name: "",
          file_size: null
        },
        children:[]
      };
    },


    addChapter(data) {
      const head_num = data.data.section_head_str;
      const added_num = parseInt(head_num.split('-').pop(), 10)+1;
      const added_str = added_num.toString();
      //console.log(added_num)
      const NewChapter = {
        is_chapter: true,
        is_courseware: false,
        is_complete: false,
        chapter_id: null,
        courseware_id: null,
        section_head_str: `${added_str}`,
        section_head_name: `第${added_str}章`,
        section_title_name: "",
        basic_info: "",
        material_type: "",
        content: "",
        file_id: null,
        file_name: "",
        file_size: null
      }

      // 隐藏对话框
      this.addChapterDialogVisible = false;


      this.AddToBackEnd(NewChapter)

      //保持至本地
      //this.saveChaptersToLocal();
    },
    addSection(data) {

      const head_num = data.data.section_head_str;
      const added_num = parseInt(head_num.split('-').pop(), 10)+1;
      const added_str = added_num.toString();

      // 找到原始字符串中最后一个横杠 - 的位置
      const lastIndex = head_num.lastIndexOf('-');

      // 将这个位置后面的所有内容替换为新的整数
      const new_str = head_num.substring(0, lastIndex + 1) + added_str;
      //console.log(new_str)
      const NewSection= {
        is_chapter: false,
        is_courseware: false,
        is_complete: false,
        chapter_id: null,
        courseware_id: null,
        section_head_str: `${new_str}`,
        section_head_name: `第${new_str}节`,
        section_title_name: "",
        basic_info: "",
        material_type: "",
        content: "",
        file_id: null,
        file_name: "",
        file_size: null
      }
      this.AddToBackEnd(NewSection)

      // if (data && data.id) {
      //   const parent = this.findParentNode(data.id, this.chapters);
      //   if (parent == null) {
      //     console.log("Fail to find parent")
      //   }
      //   ;
      //   //console.log(parent);
      //   const index = parent.children.findIndex(section => section.id === data.id);
      //   if (index === -1) {
      //     console.log("Fail to add section");
      //     return;
      //   }
      //   const seqNum = `${parent.sequenceNumberStr}-${index + 2}`;
      //   const newSection = {
      //     id: Date.now(), // 使用时间戳作为临时ID
      //     sectionNumber: index + 2,
      //     sequenceNumberStr: seqNum,
      //     name: `第${seqNum}节`,
      //     type:"section",
      //     title_name: "",
      //     info: "",
      //     children: []
      //   };
      //   parent.children.splice(index + 1, 0, newSection);
      //   console.log(index);
      //   this.updateTreeSectIndex(index, parent, 0, parent.children);
      //   //保持至本地
      //   this.saveChaptersToLocal();

    },

    //根据当前的节的数据，往下一级添加一个新节
    addSubSection(data) {
      const head_num = data.data.section_head_str;
      const new_num = data.children.length+1;
      const added_str = new_num.toString();

      // 往后缀加一个-和数字
      const new_str = head_num+"-"+ added_str;
     // console.log(new_str)
      const NewSection= {
        is_chapter: false,
        is_courseware: false,
        is_complete: false,
        chapter_id: null,
        courseware_id: null,
        section_head_str: `${new_str}`,
        section_head_name: `第${new_str}节`,
        section_title_name: "",
        basic_info: "",
        material_type: "",
        content: "",
        file_id: null,
        file_name: "",
        file_size: null
      }
      this.AddToBackEnd(NewSection)
      // ||[]可以避免错误
      // if (data) {
      //   //以下两个变量用于安全的提取data的属性，以防null值
      //   const siblings = data.children || [];
      //   const saveStr = data.sequenceNumberStr || "Unknown";
      //   const cur_sectionNumber = siblings.length + 1;
      //   const cur_sectionNumberStr = `${saveStr}-${cur_sectionNumber}`;
      //   // 查找当前节在 chapters的children数组中的索引
      //   const index = this.chapters.findIndex(section => section.id === data.id);
      //   // 创建新小节对象
      //   const newSection = {
      //     id: Date.now(), // 使用时间戳作为临时ID
      //     sectionNumber: cur_sectionNumber,
      //     sequenceNumberStr: cur_sectionNumberStr,
      //     name: `第${cur_sectionNumberStr}节`,
      //     type:"section",
      //     title_name: "",
      //     info: "",
      //     children: []
      //   };
      //   data.children.push(newSection);
      //   //保持至本地
      //   this.saveChaptersToLocal();
      // } else {
      //   console.log("数据有误")
      // }

      // 获取当前节点的深度和父节点
      //const currentNode = data.children;
      //console.log(data);
      // 如果 currentNode 存在，尝试获取其父节点
      //const parentNode = data;
      /*// 计算小节的深度和名称
    const calculateSectionName = (node, parentNode) => {
      if (parentNode) {
        // 如果有父节点，则计算父节点的子节点数量
        const siblings = parentNode.children || [];
        const sectionNumber = siblings.length + 1;
        console.log(sectionNumber);
        parentNode.children.push(newSection);
        // 更新节的sectionNumber和sequenceNumberStr
        newSection.sectionNumber = sectionNumber;
        newSection.sequenceNumberStr = `${parentNode.sequenceNumberStr}-${sectionNumber}`;
        calculateSectionName(parentNode, parentNode.parent);
      } else {
        // 如果没有父节点，则直接添加到章节
        console.log("没找到当前节点的父节点");
      }
      // 更新节的name
      newSection.name = `第${section.sequenceNumberStr}节`;
    };*/

      // 开始计算小节的名称
      //calculateSectionName(currentNode, parentNode);

      // 隐藏对话框
      this.addChapterDialogVisible = false;
    },
    // 根据课件类型动态添加表单项，同时每次更改，删除selectedFiles和改变currentFileUploaded这个参数
    handleModuleTypeChange(type) {
      const selectedType = this.coursewareTypes.find(t => t.value === type);
      //console.log(selectedType)
      if (selectedType) {
        this.currentNodeRequireFile = selectedType.requiresFile;
      }
      else{
        this.currentNodeRequireFile = false;
      }

      this.selectedFile = null;
      this.currentNodeFileUploaded = false;
      //this.newModule.data.is_complete = !selectedType.requiresFile; // 如果不需要文件则标记为完成
    },

    // 添加课件模块
    OpenAddModuleDialog(nodeData) {
      this.addModuleDialogVisible = true;
      this.currentEditingNode = nodeData;
      this.currentNodeRequireFile = false;
      this.currentNodeFileUploaded = false;
      this. to_upload_file =  {
        file_content:null,
        file_name:"",
        file_cs_type: '',
        file_path_for_request:'',
        file_postfix: ''
      },
      this.resetNewModule();
      //console.log(this.newModule);
    },
    checkModuleFormRule(){
      if (this.newModule.data.material_type === "") {
        this.$message.error("请选择模块类型");
        return false;
      }
      if (this.currentNodeRequireFile && !this.currentNodeFileUploaded) {
        this.$message.error("请上传对应的文件");
        return false;
      }

      return true;
    },

    //保存课件模块
    async addModule(){



      if(!this.checkModuleFormRule()){return}

      this.addModuleDialogVisible = false;


      const head_num = this.currentEditingNode.data.section_head_str;
      const new_num = this.currentEditingNode.children.length+1;
      const added_str = new_num.toString();

      // 往后缀加一个-和数字
      const new_str = head_num+"-"+ added_str;

      // 包装好序号（比如1-4-5），送往后端解析
      this.newModule.data.section_head_str = new_str;

      if(this.currentNodeRequireFile){
        this.to_upload_file.file_content = this.selectedFile;
        this.to_upload_file.file_name = this.newModule.data.file_name;
        this.to_upload_file.file_cs_type = this.newModule.data.material_type;
        switch (this.to_upload_file.file_cs_type) {
          case 'VIDEO':
            this.to_upload_file.file_path_for_request = "courseware/video/";
            break;
          case 'AUDIO':
            this.to_upload_file.file_path_for_request = "courseware/audio/";
            break;
          case 'PPT':
            this.to_upload_file.file_path_for_request = "courseware/ppt/";
            break;
          case 'PDF':
            this.to_upload_file.file_path_for_request = "courseware/pdf/";
            break;
          case 'Assignment':
            this.to_upload_file.file_path_for_request = "courseware/assignment/";
            break;
          case 'Quiz':
            this.to_upload_file.file_path_for_request = "courseware/quiz/";
            break;
          case 'OTHER_FILE':
            this.to_upload_file.file_path_for_request = "courseware/other/";
            break;
          default:
            this.to_upload_file.file_path_for_request = "courseware/";
        }
        this.to_upload_file.file_postfix = this.selectedFile.type;
        // console.log(this.to_upload_file.file_content)
        // console.log(this.to_upload_file.file_postfix)
        this.newModule.data.file_size = this.selectedFile.size;

        // console.log("待上传的课件属性如下:",this.newModule)
        // console.log(this.to_upload_file)


        this.loading = true;
        //console.log(this.to_upload_file);
        //传文件
        const res = await request.post("/files/upload",this.to_upload_file,{
          headers: {
            'Content-Type': 'multipart/form-data'
          }})
        this.loading = false;
        if (res.code === '0') {
          this.$message({message:'文件上传成功',type:"success"})
          //console.log("传回来的文件参数")
          this.newModule.data.file_id = res.data.fileId;
          //console.log(res.data);

        } else {
          this.$message({message:'文件上传失败',type:"error"})
          //console.log("请求files/upload出错");
        }
      }







      //没有需要上传的文件或者文件上传好了，可以传课件
      this.AddToBackEnd(this.newModule.data);
      // 重置表单
      this.currentEditingNode = null;
      this.resetNewModule();

      this.saveChaptersToLocal();
    },

    // 文件上传验证
    validateFileType(file, type) {
      if(type === "OTHER_FILE"){
        //console.log("发现其他类型文件")
        return true;
      }
      const allowedExtensions = this.fileUploadRules[type];
      if (!allowedExtensions) return false;
      const fileExtension = file.name.split(".").pop().toLowerCase();
      return allowedExtensions.includes(fileExtension);
    },

    handleFileUpload(event, type) {
      // console.log(event.target);
      // console.log(event.target.files);
      const file = event.target.files[0];
      if (!this.validateFileType(file, type)) {
        this.$message.error("文件格式不符合要求");
        //console.log("sjier");
        return;
      }
      //console.log(this.newModule);
      this.selectedFile = file;
      this.checkForFileChange = true;
      //console.log("3gh");
      //console.log(this.newModule.data.file_id);
      this.newModule.data.file_name = file.name;

      this.currentNodeFileUploaded = true;// 上传文件后标记完成
      this.newModule.data.is_complete = true; //发布验证系统表示完成
    },
    beforeUpload(file) {
      const allowedExtensions = ['.pdf', '.md'];
      const fileExtension = file.name.substring(file.name.lastIndexOf('.'));

      if (!allowedExtensions.includes(fileExtension)) {
        this.$message.error(`只支持 ${allowedExtensions.join(', ')} 文件`);
        return false;
      }
      return this.$confirm('导入将覆盖原有课程结构，是否继续？', '确认导入', {
        type: 'warning'
      });
    },

    async handleImport(option) {
      const formData = new FormData();
      formData.append('file', option.file);
      formData.append('courseVersionId', this.$route.params.courseId); // 替换为你的版本 ID

      console.log(option.file)
      // 开启全屏 loading
      this.file_loading = this.$loading({
        lock: true,
        text: "正在解析课程结构，请稍候...",
        spinner: "el-icon-loading",
        background: "rgba(0, 0, 0, 0.7)",
      });
      try {

          const res = await request.post('/course_version/importStructure', formData);

          this.$message.success('导入成功');

          if(res.code !== '0'){
            throw new Error(res.message)
          }

          // this.$emit('refresh');
      } catch (e) {
        this.$message.error('导入失败:'+e.message);
      } finally {
        // 关闭 loading
        if (this.file_loading) {
          this.file_loading.close();
        }
        this.load();
      }
      return false;
    },
    OpenEditChapterDialog(node, data) {
      this.editChapterDialogVisible = true;
      this.currentChapOrSecName = data.data.section_title_name; // 将当前章节的名字赋值到输入框
      this.currentEditingNode = data; // 保存正在编辑的章节节点
    },

    OpenEditSectionDialog(node, data) {
      this.editChapterDialogVisible = true;
      this.currentChapOrSecName = data.data.section_title_name; // 同样绑定到输入框
      this.currentEditingNode = data; // 保存正在编辑的小节节点
    },
    saveChapterName() {
      if (this.currentEditingNode) {

        this.currentEditingNode.data.section_title_name = this.currentChapOrSecName; // 将修改后的名字保存回节点
        this.EditToBackEnd(this.currentEditingNode.data)
        this.editChapterDialogVisible = false; // 关闭对话框
      }
      //保持至本地
      this.saveChaptersToLocal();
    },
    OpenEditModuleDialog(nodeData){
      this.currentNodeRequireFile = nodeData.data.material_type !== "RichText";
      this.currentNodeFileUploaded = nodeData.data.material_type !== "RichText";
      this.checkForFileChange = false;

      this.to_upload_file =  {
        file_content:null,
        file_name:"",
        file_cs_type: '',
        file_path_for_request:'',
        file_postfix: ''
      },
      // 打开编辑对话框，将模块内容绑定到表单
      //console.log("Binding!")
      this.newModule = { ...nodeData };
      // console.log(`currentNodeRequiresFile${this.currentNodeRequireFile}`);
      // console.log(`送过来的this.newModule.data`);
      // console.log(this.newModule.data)

      this.currentEditingNode = nodeData;
      this.editModuleDialogVisible = true;
    },
    async editModule(){
      if(!this.checkModuleFormRule()){return}

      this.editModuleDialogVisible = false;


      if(this.checkForFileChange){
        this.to_upload_file.file_content = this.selectedFile;
        this.to_upload_file.file_name = this.newModule.data.file_name;
        this.to_upload_file.file_cs_type = this.newModule.data.material_type;
        switch (this.to_upload_file.file_cs_type) {
          case 'VIDEO':
            this.to_upload_file.file_path_for_request = "courseware/video/";
            break;
          case 'AUDIO':
            this.to_upload_file.file_path_for_request = "courseware/audio/";
            break;
          case 'PPT':
            this.to_upload_file.file_path_for_request = "courseware/ppt/";
            break;
          case 'PDF':
            this.to_upload_file.file_path_for_request = "courseware/pdf/";
            break;
          case 'Assignment':
            this.to_upload_file.file_path_for_request = "courseware/assignment/";
            break;
          case 'Quiz':
            this.to_upload_file.file_path_for_request = "courseware/quiz/";
            break;
          case 'OTHER_FILE':
            this.to_upload_file.file_path_for_request = "courseware/other/";
            break;
          default:
            this.to_upload_file.file_path_for_request = "courseware/";
        }
        this.to_upload_file.file_postfix = this.selectedFile.type;
        console.log(this.to_upload_file.file_content)
        console.log(this.to_upload_file.file_postfix)
        this.newModule.data.file_size = this.selectedFile.size;


        this.loading = true;
        //传文件
        const res = await request.post("/files/upload",this.to_upload_file,{
          headers: {
            'Content-Type': 'multipart/form-data'
          }})
        this.loading = false;
        if (res.code === '0') {
          this.$message({message:'文件上传成功',type:"success"})
          //console.log("传回来的文件参数")
          //按照file_id删除原来的文件，然后修改课件中的file_ID为之前res传过来的ID
          await request.delete(`files/delete/${this.newModule.data.file_id}`);
          this.newModule.data.file_id = res.data.fileId;
          //console.log(res.data);

        } else {
          this.$message({message:'文件上传失败',type:"error"})
          //console.log("请求files/upload出错");
        }
      }
      //如果是变成不需要文件的模块，则删除文件,修改file相关信息为null即可
      if(this.newModule.data.material_type === "RichText"){
        //如果本来就是富文本文件，那么就也不需要删除文件
        if(this.newModule.data.file_id !== null && this.newModule.data.file_id !== 0){
          await request.delete(`files/delete/${this.newModule.data.file_id}`)
        }
        this.newModule.data.file_id = null;
        this.newModule.data.file_name = null;
        this.newModule.data.file_size = null;
        //console.log("删除完文件之后",this.newModule.data)
      }

      //console.log("准备修改课件之前",this.newModule.data)

      //文件相关操作完成，可以修改课件
      this.EditToBackEnd(this.newModule.data);


      this.currentEditingNode = null;
      this.resetNewModule();




    },
    deleteSection(data) {
      this.DeleteFromBackEnd(data.data)
    },
    chooseAllorNot(){
      //console.log(this.checkbox_not_selected);
      if(this.allSelected){
        this.$refs.tree.setCheckedKeys([]);
        this.allSelected = false;
        this.checkbox_not_selected = true;
      }
      else{
        //如果没有被全选，则全选
        this.$refs.tree.setCheckedNodes(this.chapters);
        this.allSelected = true;
      }
    },
    handleBatchDelete(){
      //console.log(this.selectedRows)
      const rows = []
      for(var selectedRow of this.selectedRows){
        rows.push(selectedRow.data)
      }

      //console.log(rows)


      request.put(`/course-section/batch_delete/${this.$route.params.courseId}`,rows).then(res => {
        if (res.code === '0') {
          //console.log("到批量删除用户语句")
          this.$message({
            message: "成功批量删除相关章节及课件",
            type: 'success'
          });
          this.load()

        } else {
          this.$message.error(res.data || "未成功删除");
        }

      })
    },

    handleCheckChange(data, checked, indeterminate) {
      // 如果当前节点被选中，直接设置为可操作
      if (checked) {
        this.checkbox_not_selected = false;
        this.selectedRows.push(data);
        //console.log("触发handlecheckchange且应响应为可批量操作")
        return;
      }


      // 如果节点取消选中，则从selectedRows列表中移除
      const index = this.selectedRows.findIndex(item => item.id === data.id);
      if (index !== -1) {
        this.selectedRows.splice(index, 1);
      }
      // 如果当前节点未选中，检查是否还有其他选中节点

      const hasCheckedNodes = this.$refs.tree.getCheckedKeys().length > 0;
      this.checkbox_not_selected = !hasCheckedNodes;
      //console.log(!hasCheckedNodes);//console.log("触发handlecheckchange且应响应为不可批量操作")
    },

    setActiveChapter(data) {
      this.activeChapter = data;
    },
    loadFilesFromCloud(){
      this.showFileSelection = true;
    },
    handleFileSelected(file) {
      this.selectedFile = file; // 接收云盘组件传回的文件数据
    },
    confirmFileSelection() {
      if (this.selectedFile) {
        this.$emit("file-selected", this.selectedFile);
        this.dialogVisible = false;
      } else {
        this.$message.warning("请选择一个文件！");
      }
    },
    handleDownloadCourse(){
      request.get(`/course_version/courseExport`,{
        params: { courseVersionId:this.$route.params.courseId, includeExcel: 0 },
        responseType: 'blob'
      }).then(res => {
        const url = window.URL.createObjectURL(new Blob([res.data], { type: 'application/zip' }));
        const link = document.createElement('a');
        link.href = url;
        link.setAttribute('download', `${this.courseInfo.courseName}第${this.courseInfo.versionNumber}版课程导出包.zip`);
        document.body.appendChild(link);
        link.click();
        link.remove();

        this.$message.success("成功下载课程包");
      }).catch(err => {
        this.$message.error("下载失败：" + err.message);
      });

    },
    handleCSBrowsePage(data) {
      //console.log(this.user)
      let cswareId = 0;
      if(data && data.data && data.data.courseware_id){
        cswareId = data.data.courseware_id
      }
      if(this.user.usercategory === "Teacher" && this.courseStatus !== "REVIEWING" && this.courseStatus !== "PUBLISHED"){
        // 使用 this.$router.resolve 来获取完整的 URL
        const route = this.$router.resolve({
          name: 'CourseEditDetailsView',
          params: {
            courseId: this.$route.params.courseId,
            coursewareId: cswareId,
          }
        });
        // 使用 window.open 打开新的标签页
        window.open(route.href, '_blank');
      }
      else{
        // 使用 this.$router.resolve 来获取完整的 URL
        const route = this.$router.resolve({
          name: 'CourseSectionBrowse',
          params: {
            courseId: this.$route.params.courseId,
            coursewareId: cswareId,
          }
        });

        // 使用 window.open 打开新的标签页
        window.open(route.href, '_blank');
      }



    },
    handleClose() {
      this.selectedFile = null;
    },
    viewDetails(data){
      // 使用 this.$router.resolve 来获取完整的 URL
      const route = this.$router.resolve({
        name: 'CourseSectionBrowse',
        params: {
          courseId: this.$route.params.courseId,
          coursewareId: data.data.courseware_id
        }
      });

      // 使用 window.open 打开新的标签页
      window.open(route.href, '_blank');
    },
    // 保存章节数据到 localStorage
    saveChaptersToLocal() {
      const serializedData = JSON.stringify(this.chapters);
      localStorage.setItem("chaptersData", serializedData);
      //console.log("章节数据已保存到浏览器");
    },

    // 从 localStorage 加载章节数据
    loadChaptersFromLocal() {
      const savedData = localStorage.getItem("chaptersData");
      if (savedData) {
        try {
          this.chapters = JSON.parse(savedData);
          //console.log("章节数据已从浏览器加载");
        } catch (error) {
          console.error("加载章节数据失败", error);
        }
      } else {
        //console.log("没有找到保存的章节数据");
      }
    },
    getCoursewareIcon(type) {
      return this.coursewareIconMap[type] || "el-icon-document";
    },
    getAcceptFromRules(materialType) {
      const rules = this.fileUploadRules?.[materialType] || [];
      if (rules.length === 0) return ''; // 不限制
      return rules.map(ext => `.${ext}`).join(',');
    }
  }

  // // 一个辅助函数，用于递归搜索并找到给定节点的父节点
  // findParentNode(nodeId, chapters) {
  //   for (const chapter of chapters) {
  //     for (const section of chapter.children) {
  //       if (section.id === nodeId) {
  //         // 找到匹配的节点，返回其父节点
  //         return chapter;
  //       }
  //       if (section.children && section.children.length > 0) {
  //         // 递归搜索子节点
  //         const parent = this.findParentNode(nodeId, [section]);
  //         if (parent) {
  //           return parent;
  //         }
  //       }
  //     }
  //   }
  //   return null; // 如果没有找到父节点，返回null
  // },
  // // 更新章节索引和名称的函数
  // updateTreeChapIndex(chapter_index, parent_node) {
  //   // 遍历父节点下的所有章，从指定索引开始
  //   for (let i = chapter_index; i < parent_node.length; i++) {
  //     const chapter = parent_node[i];
  //     // 更新章的section_head_str
  //     chapter.section_head_str = `${i + 1}`;
  //     // 更新章节的name
  //     chapter.name = `第${i + 1}章`;
  //     console.log(chapter.name);
  //     // 如果章节有子节点，递归调用updateTreeSectIndex来更新子节点的索引
  //     if (chapter.children && chapter.children.length > 0) {
  //       console.log("章节有子节点");
  //       this.updateTreeSectIndex(0, chapter, 1, chapter.children);
  //     }
  //   }
  // },

  // 更新节索引和名称的函数
  // updateTreeSectIndex(section_index, parent_node, is_sub_chap, parent_node_list) {
  //   // 遍历父节点下的所有节，从指定索引开始
  //   console.log("到达updateTREESECTINDEX函数")
  //   for (let i = section_index; i < parent_node_list.length; i++) {
  //     const section = parent_node_list[i];
  //     // 更新节的sectionNumber和sequenceNumberStr
  //     section.sectionNumber = i + 1;
  //     if (is_sub_chap) {
  //       section.sequenceNumberStr = `${parent_node.chapterNumber}-${i + 1}`;
  //     } else {
  //       section.sequenceNumberStr = `${parent_node.sequenceNumberStr}-${i + 1}`
  //     }
  //     console.log(`当前遍历到的section的序号是${section.sequenceNumberStr}`);
  //     // 更新节的name
  //     section.name = `第${section.sequenceNumberStr}节`;
  //     console.log(section.name);
  //
  //     // 如果节有子节点，递归调用updateTreeSectIndex来更新子节点的索引
  //     if (section.children && section.children.length > 0) {
  //       this.updateTreeSectIndex(0, section, 0, section.children);
  //     }
  //   }
  // },

}
</script>

<template>
  <!-- 使用el-tree来展示章节和内容 -->
  <div>
    <el-container>
      <el-header class="content_header">
        <el-upload
            ref="uploadRef"
            :http-request="handleImport"
            :before-upload="beforeUpload"
            :show-file-list="false"
            accept=".pdf,.md"
            action=""
        >
          <el-tooltip content="支持PDF和Markdown格式的目录导入，形成MOOC的章节结构，暂不支持其他格式" placement="top">
            <el-button
                v-if="user.usercategory === 'Teacher' && (courseStatus === 'NOT_PASS' || courseStatus === 'NOT_PUBLISHED')"
                type="primary"
                size="small"
                icon="el-icon-upload"
                style="margin-right: 10px"
            >
              导入课程结构
            </el-button>
          </el-tooltip>
        </el-upload>


        <el-button type="success" size = "small" icon="el-icon-view" @click="handleCSBrowsePage(null)">进入详情页面</el-button>
<!--        <el-button type="danger"  size = "small" icon="el-icon-delete" :disabled="checkbox_not_selected"  @click="handleBatchDelete()">批量删除</el-button>-->
<!--        <el-button type="warning"  size = "small" icon="el-icon-download" :disabled="checkbox_not_selected" @click="handleBatchDownload()">批量下载</el-button>-->
        <el-button type="warning"  size = "small" icon="el-icon-download" @click="handleDownloadCourse()">下载课程压缩包</el-button>


      </el-header>
<!--      <div class="high_level_operation">-->
<!--        <el-button round size="small" @click="chooseAllorNot">全选/取消</el-button>-->

<!--      </div>-->
      <el-tree :data="chapters" :props="definedProp" ref="tree"
               highlight-current

               default-expand-all
               @check-change="handleCheckChange"
               node-key="id"
               :expand-on-click-node="false"
      >
        <div class="custom-tree-node" slot-scope="{ node, data }" @mouseover="setActiveChapter(data)" @mouseout="setActiveChapter(null)">

          <div v-if="data.data.is_courseware !== true">
            <span>{{ data.data.section_head_name }} {{ data.data.section_title_name }}</span>
          </div>


          <!-- 动态显示课件 -->
          <div v-if="data.data.is_courseware === true">
            <span>{{ data.data.section_head_name }} </span>
            <el-icon :class="getCoursewareIcon(data.data.material_type)"></el-icon>
            <el-tag size="small" v-for="type in coursewareTypes" v-if="type.value === data.data.material_type" :key="type.value">
              {{ type.label }}
            </el-tag>
            <span>   </span>
            <span> {{ data.data.section_title_name }}</span>
<!--            <el-tag :type="data.data.is_complete ? 'success' : 'warning'">-->
<!--              {{ data.data.is_complete ? '通过完整度校验' : '请编辑具体内容' }}-->
<!--            </el-tag>-->
          </div>


          <div v-show ="activeChapter && activeChapter.id === data.id && (user.usercategory === 'Learner' || user.usercategory === 'Manager' || user.usercategory === 'Teacher' && (courseStatus ==='REVIEWING' || courseStatus === 'PUBLISHED'))" class="action-buttons">
            <el-button v-if="data.data.is_courseware === true" @click="viewDetails(data)" size="mini" type="text" :disabled = "loading">查看详情</el-button>

          </div>

          <div v-show="activeChapter && activeChapter.id === data.id && user.usercategory === 'Teacher' && (courseStatus !=='REVIEWING' && courseStatus !== 'PUBLISHED') " class="action-buttons">
            <!-- 章节操作按钮 -->
            <el-button v-if="node.level === 1 && data.data.is_courseware !== true" @click="addChapter(data)" size="mini" type="text" :disabled = "loading">新增或插入章</el-button>
            <el-button v-if="node.level === 1 && data.data.is_courseware !== true" @click="addSubSection(data)" size="mini" type="text" :disabled = "loading">新增子章节</el-button>

            <!-- 一级小节操作按钮 -->
            <el-button v-if="node.level === 2 && data.data.is_courseware !== true" @click="addSection(data)" size="mini" type="text" :disabled = "loading">新增或插入同级节</el-button>
            <el-button v-if="node.level === 2 && data.data.is_courseware !== true" @click="addSubSection(data)" size="mini" type="text" :disabled = "loading">新增子节</el-button>

            <!-- 二级小节操作按钮 -->
            <el-button v-if="node.level === 3 && data.data.is_courseware !== true" @click="addSection(data)" size="mini" type="text" :disabled = "loading">新增或插入同级节</el-button>

            <!-- 通用课件操作按钮，适用于所有层级 -->
            <el-button v-if="data.data.is_courseware !== true" @click="OpenAddModuleDialog(data)" size="mini" type="text" :disabled = "loading">新增课件</el-button>

            <el-button v-if="node.level === 1 && data.data.is_courseware !== true" @click="OpenEditChapterDialog(node, data)" size="mini" type="text" :disabled = "loading">修改章名</el-button>
            <el-button v-if="node.level === 2 && data.data.is_courseware !== true" @click="OpenEditSectionDialog(node, data)" size="mini" type="text" :disabled = "loading">修改节名</el-button>
            <el-button v-if="node.level === 3 && data.data.is_courseware !== true" @click="OpenEditSectionDialog(node, data)" size="mini" type="text" :disabled = "loading">修改节名</el-button>


            <el-button v-if="data.data.is_courseware === true" @click="OpenEditModuleDialog(data)" size="mini" type="text"  :disabled = "loading">编辑课件</el-button>

            <el-button v-if="node.level === 1 && data.data.is_courseware !== true" @click="deleteSection(data)" size="mini" type="text" :disabled = "loading">删除章</el-button>
            <el-button v-if="node.level === 2 && data.data.is_courseware !== true" @click="deleteSection(data)" size="mini" type="text" :disabled = "loading">删除小节</el-button>
            <el-button v-if="node.level === 3 && data.data.is_courseware !== true" @click="deleteSection(data)" size="mini" type="text" :disabled = "loading">删除小节</el-button>


            <el-button v-if="data.data.is_courseware === true" @click="deleteSection(data)" size="mini" type="text" :disabled = "loading">删除课件</el-button>
          </div>




        </div>
      </el-tree>

<!--      <el-button @click="loadChaptersFromLocal()">加载数据</el-button>-->
      <!--  添加章节不用对话框，直接在名字上点击修改icon修改就行-->



      <!-- 修改章节的对话框 -->
      <el-dialog title="修改章节信息" :visible.sync="editChapterDialogVisible" :close-on-click-modal="false">
        <el-form>
          <el-form-item label="章节名称" label-width="120px">
            <el-input v-model="currentChapOrSecName" autocomplete="off"></el-input>
          </el-form-item>
        </el-form>
        <span slot="footer" class="dialog-footer">
        <el-button @click="editChapterDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="saveChapterName">确 定</el-button>
      </span>
      </el-dialog>


      <!-- 添加模块的对话框 -->
      <el-dialog title="添加课件模块" :visible.sync="addModuleDialogVisible" width="400px" :close-on-click-modal="false">
        <el-form :model="newModule">
          <el-form-item label="模块类型" label-width="120px">
            <el-select v-model="newModule.data.material_type" placeholder="请选择模块类型" @change="handleModuleTypeChange">
              <el-option
                  v-for="item in coursewareTypes"
                  :key="item.label"
                  :label="item.label"
                  :value="item.value"
              ></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="课件名称" label-width="120px">
            <el-input
                v-model="newModule.data.section_title_name"
                placeholder="请输入课件名称"
            ></el-input>
          </el-form-item>
          <el-form-item label="内容描述" label-width="120px">
            <el-input
                v-model="newModule.data.basic_info"
                placeholder="请输入内容描述"
            ></el-input>
          </el-form-item>

          <el-form-item label="上传文件" label-width="120px" v-if="currentNodeRequireFile">
            <!-- 隐藏的文件输入框，通过按钮触发 -->
            <input type="file" ref="fileInput" :accept="getAcceptFromRules(newModule.data.material_type)" @change="event => handleFileUpload(event, newModule.data.material_type)" style="display:none;" />

            <!-- 上传文件按钮 -->
            <el-button plain type="primary" size="small" @click="$refs.fileInput.click()">上传文件</el-button>

            <!-- 从服务器选择文件按钮 -->
<!--            <el-button plain type="primary" size="small" @click="loadFilesFromCloud">从课件库上传</el-button>-->
          </el-form-item>
          <el-form-item label="已上传文件名称" label-width="120px" v-if="currentNodeFileUploaded === true || (newModule.data.file_id !== null && newModule.data.file_id !== 0)">
            <el-input v-model="newModule.data.file_name" placeholder="输入文件名称"></el-input>
          </el-form-item>

<!--          <el-form-item label="完成状态" label-width="120px">-->
<!--            <el-checkbox v-model="newModule.data.is_complete" disabled>是否完成</el-checkbox>-->
<!--          </el-form-item>-->
        </el-form>

        <span slot="footer" class="dialog-footer">
        <el-button @click="addModuleDialogVisible = false;currentEditingNode=null">取 消</el-button>
        <el-button type="primary" @click="addModule()">确 定</el-button>

      </span>
      </el-dialog>

      <!-- 修改模块的对话框 -->
      <el-dialog title="修改课件" :visible.sync="editModuleDialogVisible" width="400px" :close-on-click-modal="false">
        <el-form :model="newModule">
          <el-form-item label="模块类型" label-width="120px">
            <el-select v-model="newModule.data.material_type" placeholder="请选择模块类型" @change="handleModuleTypeChange">
              <el-option
                  v-for="item in coursewareTypes"
                  :key="item.label"
                  :label="item.label"
                  :value="item.value"
              ></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="课件名称" label-width="120px">
            <el-input
                v-model="newModule.data.section_title_name"
                placeholder="请输入课件名称"
            ></el-input>
          </el-form-item>
          <el-form-item label="内容描述" label-width="120px">
            <el-input
                v-model="newModule.data.basic_info"
                placeholder="请输入内容描述"
            ></el-input>
          </el-form-item>

          <el-form-item label="上传文件" label-width="120px" v-if="currentNodeRequireFile">
            <!-- 隐藏的文件输入框，通过按钮触发 -->
            <input type="file" ref="fileInput" :accept="getAcceptFromRules(newModule.data.material_type)" @change="event => handleFileUpload(event, newModule.data.material_type)" style="display:none;" />

            <!-- 上传文件按钮 -->
            <el-button plain type="primary" size="small" @click="$refs.fileInput.click()">上传文件</el-button>

<!--            &lt;!&ndash; 从服务器选择文件按钮 &ndash;&gt;-->
<!--            <el-button plain type="primary" size="small" @click="loadFilesFromCloud">从课件库上传</el-button>-->
          </el-form-item>
          <el-form-item label="已上传文件名称" label-width="120px" v-if="currentNodeFileUploaded === true || (newModule.data.file_id !== null && newModule.data.file_id !== 0)">
            <el-input v-model="newModule.data.file_name" placeholder="输入文件名称"></el-input>
          </el-form-item>
<!--          <el-form-item label="完成状态" label-width="120px">-->
<!--            <el-checkbox v-model="newModule.data.is_complete" disabled>是否完成</el-checkbox>-->
<!--          </el-form-item>-->
        </el-form>

        <span slot="footer" class="dialog-footer">
        <el-button @click="editModuleDialogVisible = false;currentEditingNode=null">取 消</el-button>
        <el-button type="primary" @click="editModule()">确 定</el-button>
          <el-button v-show="newModule.data.material_type === 'RichText'" type="success" @click="handleCSBrowsePage(newModule)">详情编辑</el-button>
      </span>
      </el-dialog>

      <!-- 另外一种服务器文件选择方式 -->
      <el-dialog
          title="选择课件文件"
          :visible.sync="showFileSelection"
          width="70%"
          @close="handleClose"
      >
        <!-- 引入云盘文件选择组件 -->
        <cloud-file-picker @file-selected="handleFileSelected" />

        <!-- 底部操作按钮 -->
        <div slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="confirmFileSelection">确定</el-button>

        </div>
      </el-dialog>

      <!-- 其中一种服务器文件选择方式 -->
      <el-dialog title="选择服务器上的文件">
<!--        :visible.sync="sowFileSelection"-->
        <el-list>
          <el-list-item v-for="file in serverFiles" :key="file.id">
            {{ file.name }} - {{ file.size }} - {{ file.date }}
            <el-button type="text" @click="selectServerFile(file)">选择</el-button>
          </el-list-item>
        </el-list>
      </el-dialog>
    </el-container>

  </div>


</template>

<style>

</style>
<style scoped>
.right-modal {
  position: absolute;
  right: 0;
  top: 0;
  width: 33%;
  height: 70%;
  margin: 0;
  overflow: auto;
}
.el-tree{
  background:
    /* 中心径向渐变，中心稍微偏向左侧，使用柔和的蓝色和白色 */
      radial-gradient(circle at left, rgb(241, 234, 218), #e6e6da);
}
.custom-tree-node {
  flex: 1;
  display: flex;
  align-items: center;
  font-size: 14px;
  padding-right: 8px;
  //position: relative;
  //box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.custom-tree-node:hover .drag-icon {
  display: inline-block;
}
.action-buttons {
  display: flex;
  align-items: center;
  padding-left: 22px;
}

.content_header{
  display:flex;
  background :
      linear-gradient(to right, #b9b9e1, #cfc3c5);
  align-items: center;

}

.high_level_operation{
  display:flex;
  background :
      linear-gradient(to right, #dac2bd, #dac9cc);
  padding:6px 8px;
  align-items: center;

}
</style>

