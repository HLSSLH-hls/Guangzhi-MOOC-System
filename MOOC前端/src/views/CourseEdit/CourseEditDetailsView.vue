<script>
import E from 'wangeditor'
import hljs from "highlight.js";
import 'highlight.js/styles/monokai-sublime.css';
import request from "@/utils/request";

let editor
function initWangEditor(content){
  const editorContainer = document.querySelector('#editor');
  if (!editorContainer) {
    console.warn('编辑器容器 #editor 不存在');
    return;
  }

  setTimeout(()=>{
    if (editor) {
      editor.destroy(); // 清除旧的编辑器实例
    }


    editor = new E("#editor");

    // 只保留需要的菜单项，去除 image 和 video
    editor.config.menus = [
      'head',         // 标题
      'bold',         // 加粗
      'fontSize',     // 字号
      'fontName',     // 字体
      'italic',       // 斜体
      'underline',    // 下划线
      'strikeThrough',// 删除线
      'foreColor',    // 文字颜色
      'backColor',    // 背景色
      'link',         // 超链接
      'list',         // 列表
      'justify',      // 对齐方式
      'quote',        // 引用
      'emoticon',     // 表情
      'code',         // 插入代码
      'undo',         // 撤销
      'redo'          // 重做
    ];


    editor.config.placeholder = '请输入内容';
    editor.config.uploadFileName = 'file';
    editor.highlight = hljs;
    //editor.config.uploadImgServer = "http";
    editor.create();
    editor.txt.html(content);
  },0)
}

export default {
  name: "CourseEditDetailsView",
  props:["courseId"],

  mounted() {
    this.load()
  },
  beforeDestroy() {
    if (this.editor) {
      this.editor.destroy();
      this.editor = null;
    }
  },


  data() {
    return {
      material: {
        title: '',
        type: '',
        description: '',
        videoUrl: '',
        content: '',
        fileUrl: '',
        downloadUrl:'',
        fileName: '',
        head_str:''
      },
      //testUrl:`http://localhost:8081/api/files/view/${encodeURIComponent("1747973436455-（2016）From human attention to Computational Attention.pdf.pdf")}`,
      selectedFile: null,
      currentNodeRequireFile: false,
      currentNodeFileUploaded:false,
      checkForFileChange:false,//用于检查是否有文件变动，有变动意味着要往后台更新文件
      allowedEditOrView: true,//用于检查当前页面是否存在课件，不存在课件的显示不允许使用
      loading:false,//用户在缓存期间
      to_upload_file:{
        file_content:null,
        file_name:"",
        file_cs_type: '',
        file_path_for_request:'',
        file_postfix:''
      },
      user: "",
      newModule:{},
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
      definedProp: {
        children: "children",
        label: "name"
      },
      chapters:[],
     coursename: "",
    };
  },
  computed:{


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
    //
    // completionPercentage() {
    //   let progress = 0;
    //   if (this.material.title) progress += 25;
    //   if (this.material.type) progress += 25;
    //   if (this.material.description) progress += 25;
    //   if ((this.material.type === 'video' && this.material.videoUrl) ||
    //       (this.material.type === 'document' && this.material.content) ||
    //       (['assignment', 'quiz', 'pdf'].includes(this.material.type) && this.material.fileUrl)) {
    //     progress += 25;
    //   }
    //   return progress;
    // },
    isReadyToPublish() {
      return this.completionPercentage === 100;
    },
  },
  methods: {
    load(){
      this.coursename = localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]["courseName"]:{}
      this.user = localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{}

      const courseId = this.$route.params.courseId;
      console.log("courseId is:",courseId);
      request.get(`course-section/tree/${courseId}`).then(res => {
        if(res.code === "0"){
          console.log(res.data);

          this.chapters = res.data;
          //console.log(this.$route.params.coursewareId)
          if(this.$route.params.coursewareId && this.$route.params.coursewareId >= 0){
            this.newModule = this.findModuleInChapters(this.$route.params.coursewareId)
            if(!this.newModule){
              this.allowedEditOrView = false;
              return
            }
            this.material.head_str = this.newModule.section_head_str;
            this.material.title = this.newModule.section_title_name;
            this.material.type = this.newModule.material_type;
            this.material.content = this.newModule.content;
            this.material.description = this.newModule.basic_info;
            this.material.fileName = this.newModule.file_name;
          }
          else{
            this.allowedEditOrView = false;
          }


          // 等待 DOM 渲染后再初始化编辑器
          this.$nextTick(() => {
            initWangEditor(this.material.content || '');
          });
          this.$nextTick(() => {
            if(this.material.type !== "RichText") this.currentNodeFileUploaded = true;
          });







          //console.log(this.newModule)

        }
      })
    },
    async EditToBackEnd(data){
      //如果添加成功，
      //console.log("add childrenbackend if 2")
      this.loading = true;
      try{
        console.log("editToBack")
        console.log(data)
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

      this.load();


    },
    async saveModule(){
      if(!this.checkModuleFormRule()){return}

      if(this.checkForFileChange){

        this.newModule.file_name = this.material.fileName;
        this.newModule.content = "";
        this.to_upload_file.file_content = this.selectedFile;
        this.to_upload_file.file_name = this.material.fileName;
        this.to_upload_file.file_cs_type = this.material.type;
        console.log("file_cs_type:",this.to_upload_file.file_cs_type)
        //如果是video类，courseware/video,audio类courseware/audio,ppt类courseware/ppt,总之不同类（除了richtext），都有自己对应的分类
        // 根据不同的文件类型设置对应的路径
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
        this.newModule.file_size = this.selectedFile.size;

        this.loading = true;
        console.log("那么上传的文件的地址为",this.to_upload_file.file_path_for_request)
        //传文件
        const res = await request.post("/files/upload",this.to_upload_file,{
          headers: {
            'Content-Type': 'multipart/form-data'
          }})
        this.loading = false;
        if (res.code === '0') {
          this.$message({message:'文件上传成功',type:"success"})
          console.log("传回来的文件参数")
          //this.material.fileUrl = `http://localhost:8081/api/files/view/${encodeURIComponent(res.data.fileNameIncludeFlag)}`;
         // request.get(this.material.fileUrl);

          //按照file_id删除原来的文件，然后修改课件中的file_ID为之前res传过来的ID
          await request.delete(`files/delete/${this.newModule.file_id}`);
          this.newModule.file_id = res.data.fileId;

          //console.log(res.data);

        } else {
          this.$message({message:'文件上传失败',type:"error"})
          console.log("请求files/upload出错");
        }
      }
      //将newModule的相关内容改为最新的内容

      this.newModule.section_title_name = this.material.title;
      this.newModule.material_type = this.material.type;
      this.newModule.basic_info = this.material.description;

      //如果是变成不需要文件的模块，则删除文件,修改file相关信息为null即可
      if(this.newModule.material_type === "RichText"){
        //console.log("editor",editor.txt.html)
        if(editor){
          //console.log("editor",editor.txt.html())
          this.newModule.content = editor.txt.html();
        }
        //如果本来就是富文本文件，那么就也不需要删除文件
        if(this.newModule.file_id !== null && this.newModule.file_id !== 0){
          await request.delete(`files/delete/${this.newModule.file_id}`)
        }

        this.newModule.file_id = null;
        this.newModule.file_name = null;
        this.newModule.file_size = null;

      }

      console.log("准备修改课件之前",this.newModule)

      //文件相关操作完成，可以修改课件
      this.EditToBackEnd(this.newModule);






    },
    goBack(){
      window.close();
    },
    SkipToCourseware(signal){
      const { coursewareId, courseId } = this.$route.params;
      const result = this.findPreviousAndNextCoursewareId(this.chapters, coursewareId);
      console.log(result)
      const targetId = signal === "PREV" ? result?.previous : result?.next;


      if (targetId) {
        const route = this.$router.resolve({
          name: 'CourseEditDetailsView',
          params: {
            courseId,
            coursewareId: targetId,
          }
        });
        window.location.href = route.href;
      } else {
        const direction = signal === "PREV" ? "上一节课件" : "下一节课件";
        this.$message.warning(`未找到${direction}`);
      }



  },
    checkModuleFormRule(){
      if (this.material.type === "") {
        this.$message.error("请选择模块类型");
        return false;
      }
      if (this.currentNodeRequireFile && !this.currentNodeFileUploaded) {
        this.$message.error("请上传对应的文件");
        return false;
      }

      return true;
    },
    handleModuleTypeChange(type){
      // 仅在选择富文本类型时初始化编辑器
      if (this.material.type === 'RichText') {
        // 使用 $nextTick 等待 DOM 更新完成
        this.$nextTick(() => {
          initWangEditor(this.material.content || '');
        });
      }


      const selectedType = this.coursewareTypes.find(t => t.value === type);

      if (selectedType) {
        this.currentNodeRequireFile = selectedType.requiresFile;
      }
      else{
        this.currentNodeRequireFile = false;
      }

      this.selectedFile = null;
      this.currentNodeFileUploaded = false;
    },
    findModuleInChapters(request_id){
      // 递归遍历所有章节
      const search = (nodes) => {
        for (const node of nodes) {
          // console.log(node.data.courseware_id,request_id)
          // console.log("node_data")
          // console.log(node.data)
          // console.log((node.data && node.data.courseware_id === request_id))
          // 判断是否匹配
          if (node.data && node.data.courseware_id === parseInt(request_id)) {
            //console.log("match")
            return node.data;
          }
          // 递归子节点
          if (node.children && node.children.length > 0) {
            const found = search(node.children);
            if (found) return found;
          }
        }
        return null; // 没找到返回null
      };

      // 假设this.chapters是树的根节点数组
      return search(this.chapters);
    },
    findPreviousAndNextCoursewareId(chapters, targetCoursewareId){
      let previousId = null;
      let nextId = null;
      let foundTarget = false;
      // console.log("TargetID",targetCoursewareId)
      function traverse(chapter) {
        // console.log("Section")
        // console.log(chapter.data.section_head_name)
        if (chapter.data.is_courseware) {
          //console.log("找到的courseware_id",chapter.data.courseware_id)
          if (chapter.data.courseware_id === parseInt(targetCoursewareId)) {
            //console.log("找到目标节点",chapter.data.section_head_name)
            foundTarget = true;
          } else if (!foundTarget) {
            // 记录目标课件之前的上一个课件节点
            //console.log("找到前一个节点",chapter.data.section_head_name)
            previousId = chapter.data.courseware_id;
          } else {
            // 记录目标课件之后的下一个课件节点
            //console.log("找到后一个节点",chapter.data.section_head_name)
            nextId = chapter.data.courseware_id;
            return;
          }
        }

        if (chapter.children && chapter.children.length > 0) {
          for (let i = 0; i < chapter.children.length; i++) {
            const childChapter = chapter.children[i];
            traverse(childChapter);
            if (nextId) break; // 如果已经找到下一个节点，停止遍历
          }
        }
      }
      for(let j = 0; j < chapters.length;j++){
        traverse(chapters[j]); // 遍历所有章节
        if(nextId) break;
      }


      return {
        previous: previousId,
        next: nextId
      }
  },

  handleNodeClick(nodeData) {
      console.log(nodeData)
      let the_coursewareId = 0;
      //如果是课件，则允许点击并跳转
      if(nodeData.data.is_courseware === true){
        the_coursewareId = nodeData.data.courseware_id;
      }
      const route = this.$router.resolve({
        name: 'CourseEditDetailsView',
        params: {
          courseId: this.$route.params.courseId,
          coursewareId: the_coursewareId,
        }
      });
      window.location.href = route.href;


    },

    // 文件上传验证
    validateFileType(file, type) {
      if(type === "OTHER_FILE"){
        console.log("发现其他类型文件")
        return true;
      }
      const allowedExtensions = this.fileUploadRules[type];
      if (!allowedExtensions) return false;
      const fileExtension = file.name.split(".").pop().toLowerCase();
      return allowedExtensions.includes(fileExtension);
    },

    handleFileUpload(event, type) {
      console.log(event.target);
      console.log(event.target.files);
      const file = event.target.files[0];
      if (!this.validateFileType(file, type)) {
        this.$message.error("文件格式不符合要求");
        //console.log("sjier");
        return;
      }
      //console.log(this.newModule.data);
      this.selectedFile = file;

      //console.log("3gh");
      //console.log(this.newModule.data.file_id);
      this.material.fileName = file.name;

      this.checkForFileChange = true;
      this.currentNodeFileUploaded = true;// 上传文件后标记完成
    },
    getCoursewareIcon(type) {
      return this.coursewareIconMap[type] || "el-icon-document";
    },
    handleUploadSuccess(response) {
      if (this.material.type === 'video') {
        this.material.videoUrl = response.url;
      } else {
        this.material.fileUrl = response.url;
        this.material.fileName = response.fileName;
      }
    },
    handleUploadError(error) {
      this.$message.error('文件上传失败');
    },

  },
}
</script>

<template>

  <el-container >
    <!--对header的状态进行配置-->
    <el-header style="background-color: #d5d0ea; display: flex; align-items: center; justify-content: space-between;">

    <el-button @click="goBack">返回课程章节页</el-button>
    <div class="header-content">
      <h1>{{this.coursename}}</h1>
<!--{{ this.coursename }}      /-->
    </div>
    </el-header>
      <el-container  style="height: calc(100vh - 100px);">
        <!--      #9693e1-->
        <el-aside class="custom-aside">
          <!-- 使用el-tree来展示章节和内容 -->
          <el-tree :data="chapters" :props="definedProp" ref="tree"
                   highlight-current
                   default-expand-all
                   @node-click="handleNodeClick"
                   node-key="id"
                   :expand-on-click-node="false"
          >
            <div class="custom-tree-node" slot-scope="{ node, data }" >

              <div v-if="data.data.is_courseware !== true">
                <span class="small-font bold-font artist-font">{{ data.data.section_head_name }}</span>
                <span class="small-font artist-font"> {{ data.data.section_title_name }}</span>
              </div>
              <!-- 动态显示课件 -->
              <div v-if="data.data.is_courseware === true">
                <span class="small-font bold-font artist-font">{{ data.data.section_head_name }} </span>
                <el-icon :class="getCoursewareIcon(data.data.material_type)"></el-icon>
                <el-tag size="small" v-for="type in coursewareTypes" v-if="type.value === data.data.material_type" :key="type.value">
                  {{ type.label }}
                </el-tag>

                <span v-if="data.data.courseware_id !== parseInt($route.params.coursewareId)" class="small-font artist-font"> {{  data.data.section_title_name }}</span>
                <span v-if="data.data.courseware_id === parseInt($route.params.coursewareId)" class="small-font bold-font artist-font colored-font"> {{  data.data.section_title_name }}</span>
                <!--            <el-tag :type="data.data.is_complete ? 'success' : 'warning'">-->
                <!--              {{ data.data.is_complete ? '通过完整度校验' : '请编辑具体内容' }}-->
                <!--            </el-tag>-->
              </div>
            </div>
          </el-tree>
        </el-aside>

        <el-container style="margin-left: 300px; height: 100%; overflow-y: auto;">
          <el-main class="custom-main">
            <div v-if="allowedEditOrView">
              <div class="header-bar">
                <el-label style="font-size: 19px">第{{material.head_str}}节</el-label>
                <!--            <h2>{{ material.title }}</h2>-->
              </div>
              <div class="edit-material-page">
                <!-- 基本信息编辑 -->
                <h3>基本信息编辑</h3>
                <el-form :model="material" label-width="120px" class="material-form">
                  <!-- 课件标题 -->
                  <el-form-item label="课件标题">
                    <el-input v-model="material.title" placeholder="请输入课件标题"></el-input>
                  </el-form-item>

                  <!-- 课件类型 -->
                  <el-form-item label="课件类型">
                    <el-select v-model="material.type" placeholder="请选择模块类型" @change="handleModuleTypeChange">
                      <el-option
                          v-for="item in coursewareTypes"
                          :key="item.label"
                          :label="item.label"
                          :value="item.value"
                      ></el-option>
                    </el-select>
                  </el-form-item>

                  <!-- 课件描述 -->
                  <el-form-item label="课件描述">
                    <el-input type="textarea" v-model="material.description" placeholder="请输入课件描述"></el-input>
                  </el-form-item>
                </el-form>

                <!-- 内容编辑 -->
                <div class="content-editor">
                  <h3>内容编辑</h3>

                  <div v-if="material.type === 'RichText'">
                    <el-container style="justify-content: center" class="wang-editor-container">
                      <div id = "editor"></div>
                    </el-container>
                  </div>

                  <div v-else>
                    <el-form>
                      <el-form-item label="文件上传" label-width="120px" v-if="currentNodeRequireFile">
                        <!-- 隐藏的文件输入框，通过按钮触发 -->
                        <input type="file" ref="fileInput" @change="event => handleFileUpload(event, material.type)" style="display:none;" />

                        <!-- 上传文件按钮 -->
                        <el-button plain type="primary" size="small" @click="$refs.fileInput.click()">点击上传文件</el-button>

                        <!-- 从服务器选择文件按钮 -->
  <!--                      <el-button plain type="primary" size="small" @click="loadFilesFromCloud">从课件库上传</el-button>-->
                      </el-form-item>

                      <el-form-item label="已上传文件名称" label-width="120px" v-if="currentNodeFileUploaded === true">
                        <el-input v-model="material.fileName" placeholder="输入文件名称"></el-input>
                      </el-form-item>
                    </el-form>

                  </div>
                  <div v-else>
                    <el-empty description="请选择课件类型"></el-empty>
                  </div>

                  <!-- 内容展示区 -->
<!--                  <div v-if="material.type !== 'RichText'" class="section-box content-display">-->
<!--                    <h3>文件内容</h3>-->
<!--                    <span>文件名:{{material.fileName}}</span>-->
<!--                    <div v-if="material.type === 'VIDEO'">-->
<!--                      <video controls :src=material.fileUrl width="600"></video>-->
<!--                    </div>-->
<!--                    <div v-else-if="material.type === 'AUDIO'">-->
<!--                      <audio controls :src="material.fileUrl"></audio>-->
<!--                    </div>-->

<!--                    <div v-else-if="['Assignment', 'Quiz','PDF'].includes(material.type)">-->
<!--                      <div>{{material.fileUrl}}</div>-->
<!--                      <iframe :src="material.fileUrl" width="100%" height="1000px"></iframe>-->

<!--                    </div>-->

<!--                    <div v-else>-->
<!--                      <p style="margin-bottom: 20px;">该文件类型不支持在线预览。</p>-->

<!--                    </div>-->



<!--                  </div>-->


                </div>
              </div>
              <div class="footer-bar">
                <el-button @click="SkipToCourseware('PREV')">上一节</el-button>
                <el-button v-if="user.usercategory === 'Teacher'" type="primary" :disabled="loading" @click="saveModule">保存</el-button>
                <el-button @click="SkipToCourseware('NEXT')">下一节</el-button>
                <!--            <h2>{{ material.title }}</h2>-->
              </div>
            </div>
            <div v-else>
              <el-empty description="请选择要编辑的课件"></el-empty>
            </div>


          </el-main>
        </el-container>

      </el-container>

    </el-container>


</template>

<style scoped>

.custom-aside {
  background-color: #f5f5f5;
  border-radius: 8px;
  overflow-y: auto; /* 启用垂直滚动 */
  padding: 16px;
  transition: background-color 0.4s ease, box-shadow 0.4s ease;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  height: 90vh;
  position: fixed;
  box-sizing: border-box;
}

.el-main.custom-main {
  background : radial-gradient(circle at left, rgb(221, 226, 222), #c4e8c4);
  border-radius: 8px;
  padding: 16px;
  transition: background-color 0.4s ease, box-shadow 0.4s ease;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
  box-sizing: border-box;
}
  /* 可选：让 el-container 布局无缝连接 */
.el-container {
  gap: 0; /* 若使用 display: flex */
}

/* 可选：el-aside 与 el-main 之间无缝衔接 */
.el-container > .el-aside, .el-container > .el-main {
  border-radius: 0;
  margin: 0;
}
.header-content {
  flex-grow: 1;
  display: flex;
  justify-content: center;
}

.header-bar {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-bottom: 2px;
}


.footer-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 2px;
}
.small-font{
  font-size:16px;

}
/* 这里需要用到深度选择器，否则改变不了样式，
无论scoped是否存在都需要使用到深度选择器 */
/deep/ .el-tree-node {
  white-space: normal;
  outline: 0;
}

/deep/ .el-tree-node__content {
  text-align: left;
  align-items: start;
  margin: 1px;
  height: 100%;

}
.bold-font{
  font-weight:bold;
}
.artist-font{
  font-family: 'Playfair Display', serif;
}
.colored-font{
  color: #290b52;
  background-color: #94df9b;
}
.edit-material-page {
  padding: 20px;
}

.material-form {
  margin-bottom: 20px;
}
.completion-check {
  margin-top: 20px;
}

.warning-text {
  color: #f56c6c;
}
.content-editor {
  margin-top: 20px;
}
/* 加入到你的 CSS 中 */
.wang-editor-container {
  z-index: 1; /* 确保低于 Element UI 的下拉层 */
  position: relative;
}
.upload-video,
.upload-file {
  margin-bottom: 20px;
}
.section-box {

  border-radius: 18px;
  padding: 15px;
  margin-bottom: 20px;
  backdrop-filter: blur(10px);
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.8), rgba(230, 230, 250, 0.6));
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
}
.content-display p {
  margin: 0;
  padding: 5px 0;
}

</style>