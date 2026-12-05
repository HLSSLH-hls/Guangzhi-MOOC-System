<script>
import E from 'wangeditor'
import hljs from "highlight.js";
import 'highlight.js/styles/monokai-sublime.css';
import request from "@/utils/request";

let editor
function initWangEditor(content){
  setTimeout(()=>{
    if(!editor){
      editor = new E("#editor")
      editor.config.placeholder = '请输入内容'
      editor.config.uploadFileName = 'file'
      editor.highlight = hljs
      editor.config.uploadImgServer = "http"//用于上传图片，但是不允许上传视频，视频只能通过网络来源
      editor.create()
    }
    editor.txt.html(content)
  },0)
}

export default {
  name: "CourseEditIntroView",
  current_course_info: [],

  created(){
    this.load()
  },
  data() {
    return {
      isTeacher: false, // 假设是判断用户身份
      teacher: {
        name: '张三',
        contact: 'zhangsan@example.com',
        intro: '专注于计算机科学教育，有10年高校授课经验。'
      },
      courseInfos: {
        learningObjective: '',
        courseOverview: '',
        referenceInfo: '',
        prerequisites: '',
      },
      isSaving: false,
      courseStatus: '',
      user:localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{},
      rules:{
        courseOverview: [
          { required: true, message: '课程概览不能为空', trigger: 'blur' },
          { max: 2000, message: '课程概览不能超过2000个字', trigger: 'blur' },
        ],
        learningObjective: [
          { required: true, message: '课程学习目标不能为空', trigger: 'blur' },
          { max: 2000, message: '课程学习目标不能超过2000个字', trigger: 'blur' },
        ],
        referenceInfo: [
          { required: true, message: '参考书目不能为空', trigger: 'blur' },
          { max: 4000, message: '参考书目不能超过4000个字', trigger: 'blur' },
        ],
        prerequisites: [
          { required: true, message: '先修课程不能为空', trigger: 'blur' },
          { max: 600, message: '先修课程不能超过600个字', trigger: 'blur' },
        ]
      }
    };
  },
  computed:{
    completionPercentage() {
      let progress = 0;
      if (this.courseInfos.learningObjective) progress += 25;
      if (this.courseInfos.courseOverview) progress += 25;
      if (this.courseInfos.referenceInfo) progress += 25;
      if (this.courseInfos.prerequisites) {
        progress += 25;
      }
      return progress;
    },
    isReadyToPublish() {
      return this.completionPercentage === 100;
    },
    isEditable() {
      const isTeacher = this.user.usercategory === 'Teacher';
      const unpublished = ['NOT_PUBLISHED', 'NOT_PASS'].includes(this.courseStatus);
      return isTeacher && unpublished;
    }
  },
  methods: {
    load(){
      this.current_course_info = localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$route.params.courseId]:{}
      //console.log(this.current_course_info)

      // 将数据赋值到 courseInfos
      this.courseStatus = this.current_course_info.publishedStatus;
      this.courseInfos.learningObjective = this.current_course_info.learningObjective || "";
      this.courseInfos.courseOverview = this.current_course_info.courseOverview || "";
      this.courseInfos.referenceInfo = this.current_course_info.referenceInfo || "";
      this.courseInfos.prerequisites = this.current_course_info.prerequisites || "";


      request.get("/user/find_by_id",{ params: { id: this.current_course_info.teacherUserId }}).then(res=>{
        if(res.code === '0'){
          //console.log(res.data)
          this.teacher.name = res.data.username;
          this.teacher.contact = res.data.contact_info;
          this.teacher.intro = res.data.user_info;
        }
      })
    },
    handleUploadSuccess(response) {
      if (this.courseInfos.type === 'video') {
        this.courseInfos.videoUrl = response.url;
      } else {
        this.courseInfos.fileUrl = response.url;
        this.courseInfos.fileName = response.fileName;
      }
    },
    
    saveChanges(){


      this.$refs.courseInfos.validate((valid) => {
        if (valid) {
          this.isSaving = true;
          //console.log(this.current_course_info)

          const file_path = "/course_version/update";
          const success_message = "课程更新成功";

          this.courseInfos["courseVersionId"] = this.$route.params.courseId;

          //console.log(this.courseInfos);


          request.post(file_path, this.courseInfos).then(res => {
            if (res.data >= 0) {
              //console.log("到内层了")
              this.$message({
                message: success_message,
                type: 'success'
              })
              this.dialogFormVisible = false;
              this.isSaving = false;
              this.current_course_info.learningObjective = this.courseInfos.learningObjective;
              this.current_course_info.courseOverview = this.courseInfos.courseOverview;
              this.current_course_info.referenceInfo = this.courseInfos.referenceInfo;
              this.current_course_info.prerequisites = this.courseInfos.prerequisites
              this.saveToLocalStorage(this.current_course_info);
              //this.searchRequest();
            } else {

              this.$message.error("后端保存不成功");
            }
            //this.resetCourseForm();
          })

        } else {
          this.$message.error("输入不合法")
        }
      })
    },
    saveToLocalStorage(data){
      // 尝试从本地存储获取现有的 courseInfo 对象
      const courseInfo = JSON.parse(localStorage.getItem('courseInfo')) || {};
      // console.log(courseInfo)
      // console.log(data)
      // 更新数据
      courseInfo[data.courseVersionId] = data;
      // 然后将更新后的 courseInfo 对象保存回本地存储
      localStorage.setItem('courseInfo', JSON.stringify(courseInfo));
    },
  }

}
</script>

<template>
  <div class="edit-courseInfos-page">
    <!-- 教师信息块（非教师用户可见） -->
    <div v-if="user.usercategory !== 'Teacher'" class="teacher-info glass-background-teacher">
      <h4>授课教师</h4>
      <div class="teacher-details">
        <p><strong>姓名：&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;</strong>{{ teacher.name }}</p>
        <p><strong>联系方式：&ensp;&ensp;</strong>{{ teacher.contact }}</p>
        <p><strong>简介：&ensp;&ensp;&ensp;&ensp;&ensp;&ensp;</strong>{{ teacher.intro }}</p>
      </div>
    </div>
    <!-- 磨玻璃背景 -->
    <div class="glass-background">
      <el-form :model="courseInfos" label-width="120px" :rules="rules" ref="courseInfos">
        <!-- 课程概览 -->
        <h3>课程基本信息</h3>
        <el-form-item label="课程概览" prop="courseOverview">
          <template v-if="isEditable">
            <el-input
                type="textarea"
                v-model="courseInfos.courseOverview"
                placeholder="请输入课程概览"
                show-word-limit
                maxlength="2000"
            ></el-input>
          </template>
          <template v-else>
            <div class="readonly-text">{{ courseInfos.courseOverview || '暂无内容' }}</div>
          </template>
        </el-form-item>

        <!-- 学习目标 -->
        <el-form-item label="学习目标" prop="learningObjective">
          <template v-if="isEditable">
            <el-input
                type="textarea"
                v-model="courseInfos.learningObjective"
                placeholder="请输入学习目标"
                show-word-limit
                maxlength="2000"
            ></el-input>
          </template>
          <template v-else>
            <div class="readonly-text">{{ courseInfos.learningObjective || '暂无内容' }}</div>
          </template>
        </el-form-item>

        <!-- 先修课程 -->
        <el-form-item label="先修课程" prop="prerequisites">
          <template v-if="isEditable">
            <el-input
                type="textarea"
                v-model="courseInfos.prerequisites"
                placeholder="请输入先修课程"
                show-word-limit
                maxlength="4000"
            ></el-input>
          </template>
          <template v-else>
            <div class="readonly-text">{{ courseInfos.prerequisites || '暂无内容' }}</div>
          </template>
        </el-form-item>

        <!-- 参考书目 -->
        <el-form-item label="参考书目" prop="referenceInfo">
          <template v-if="isEditable">
            <el-input
                type="textarea"
                v-model="courseInfos.referenceInfo"
                placeholder="请输入参考书目"
                show-word-limit
                maxlength="600"
            ></el-input>
          </template>
          <template v-else>
            <div class="readonly-text">{{ courseInfos.referenceInfo || '暂无内容' }}</div>
          </template>
        </el-form-item>
      </el-form>

      <!-- 完成度校验 -->
      <div class="completion-check" v-if="isEditable">
        <h3>完成度校验</h3>
        <el-progress
            :percentage="completionPercentage"
            status="success"
            v-if="isReadyToPublish"
        ></el-progress>
        <el-progress
            :percentage="completionPercentage"
            status="exception"
            v-else
        ></el-progress>
        <p v-if="!isReadyToPublish" class="warning-text">
          请确保课程基本信息已填写完成。
        </p>
      </div>

      <!-- 保存按钮 -->
      <div class="save-button-container" v-if="isEditable">
        <el-button
            type="primary"
            @click="saveChanges"
            :loading="isSaving"
        >
          保存
        </el-button>
      </div>
    </div>
  </div>


</template>

<style scoped>
/* 磨玻璃效果背景 */
.glass-background {
  backdrop-filter: blur(10px);
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.8), rgba(230, 230, 250, 0.6));
  padding: 20px;
  border-radius: 10px;
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
}

/* 表单样式 */
.courseInfos-form {
  margin-bottom: 20px;
}

.el-input {
  border-radius: 5px;
}

/* 完成度校验 */
.completion-check {
  margin: 20px 0;
}

.warning-text {
  color: #e74c3c;
  font-size: 14px;
  margin-top: 10px;
}

/* 保存按钮 */
.save-button-container {
  text-align: center;
  margin-top: 20px;
}

.el-button {
  padding: 10px 20px;
  border-radius: 5px;
}
.readonly-text {
  background-color: #f5f5f5;
  padding: 10px;
  border-radius: 4px;
  color: #606266;
  white-space: pre-wrap;
}


/* 教师信息块的磨玻璃背景，比课程信息稍暗，形成层次 */
.glass-background-teacher {
  backdrop-filter: blur(8px);
  background: rgba(255, 255, 255, 0.5);
  border-radius: 12px;
  padding: 16px 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.07);
  border: 1px solid rgba(255, 255, 255, 0.3);
  color: #444;
  font-size: 14px;
  user-select: none;
}

/* 标题稍微简洁且与整体呼应 */
.teacher-info h4 {
  font-size: 20px;
  margin-bottom: 10px;
  font-weight: 600;
  color: #1a768b;
  border-bottom: 1px solid rgba(0,0,0,0.1);
  padding-bottom: 6px;
}

/* 教师信息文字排版 */
.teacher-details p {
  margin: 4px 0;
  line-height: 1.4;
}
</style>