<script>
import request from "@/utils/request";

export default {
  name: "CourseEditView",
  props:['courseId'],
  created() {
    this.load()
  },
  data() {
    const data = [{
      id: 1,
      label: '一级 1',
      children: [{
        id: 4,
        label: '二级 1-1',
        children: [{
          id: 9,
          label: '三级 1-1-1'
        }, {
          id: 10,
          label: '三级 1-1-2'
        }]
      }]
    }, {
      id: 2,
      label: '一级 2',
      children: [{
        id: 5,
        label: '二级 2-1'
      }, {
        id: 6,
        label: '二级 2-2'
      }]
    }, {
      id: 3,
      label: '一级 3',
      children: [{
        id: 7,
        label: '二级 3-1'
      }, {
        id: 8,
        label: '二级 3-2'
      }]
    }];
    return {

      data: JSON.parse(JSON.stringify(data)),
      user:{},
      previousStatus:localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]["publishedStatus"]:{},//用于记录课程状态在未改变前的状态
      allowToPublish:false,
      showDialog: false,
      isLiked: false,
      isFavorited: false,
      isFollowed: false,
      userMessage: '', // 用户输入的消息
      messages: [      // 消息列表，包含用户和机器人的对话
        { sender: 'robot', text: '你好！有什么我可以帮你的吗？' },
      ],
      coursename: localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]["courseName"]:{},
      courseStatus: localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]["publishedStatus"]:{},
      course_form:{
        courseName:localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]["courseName"]:{},
        versionNumber:localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$props.courseId]["versionNumber"]:{},
        publishedStatus:'NOT_PUBLISHED',
        courseVersionId:this.$route.params.courseId
      },
      chapters: [],
      newChapter: {
        title: '',
        modules: []
      },
      newModule: {
        type: '',
        content: ''
      },
      ucinteraction:{
        userID: 0, // 示例值，实际值应替换为具体数据
        courseVersionID: 0, // 示例值，实际值应替换为具体数据
        createStatus: 0, // 示例值，实际值应替换为具体数据
        collectStatus: 0, // 示例值，实际值应替换为具体数据
        likeStatus: 0, // 示例值，实际值应替换为具体数据
        viewed: 0, // 示例值，实际值应替换为具体数据
        rateStatus: 0, // 示例值，实际值应替换为具体数据
        rateScore: 0, // 示例值，实际值应替换为具体数据或保留null
        commentStatus: 0 // 示例值，实际值应替换为具体数据
      },

    addChapterDialogVisible: false,
      addModuleDialogVisible: false,
      currentChapterIndex: null
    };
  },
  methods: {
    async load(){

        this.user = localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{}
        // console.log(this.user.id);
        // console.log(parseInt(this.$route.params.courseId));
        const res = await request.get(`course_user_interaction/getByUserCourse/${this.user.id}/${parseInt(this.$route.params.courseId)}`);
        if(res.code === "0"){
          //console.log("resdata:",res.data)
          if(res.data !== null) this.ucinteraction = res.data;
          // console.log('load:ucinteraction:',this.ucinteraction)

        }
      //进入这个课程表明用户现在看过这个课程，在用户-课程交互表记录，也在用户行为表记录
      this.ucinteraction.viewed = 1
      const res1= await request.post(`course_user_interaction/updateByUserCourse/${this.user.id}/${parseInt(this.$route.params.courseId)}`,this.ucinteraction, {
        headers: {
          'Content-Type': 'application/json'
        }})



    },
    async updateUCInteraction(){
      this.ucinteraction.viewed = 1
      // console.log('update:ucinteraction:',this.ucinteraction)

      // console.log(this.user.id)
      const courseNum = parseInt(this.$route.params.courseId);
      // console.log(courseNum)
      const res = await request.post(`course_user_interaction/updateByUserCourse/${this.user.id}/${courseNum}`,this.ucinteraction, {
        headers: {
          'Content-Type': 'application/json'
        }})
      if(res.code === "0"){
        this.$message({message:"更新用户交互信息成功",type:"success"})
      }
      else{
        this.$message({message:"更新用户交互信息错误",type:"error"})
      }

    },
    handleRateChange(value){
      if(value !== null){
        this.ucinteraction.rateScore = value;
      }

      if(this.ucinteraction.rateStatus === 0){
        this.ucinteraction.rateStatus = 1;
      }
      this.$message({message:`已评${this.ucinteraction.rateScore}分`,type:"success"})
      this.updateUCInteraction();
    },
    navigateToDashboard(){
      // console.log(this.$route.name)
      if (this.$route.name !== 'CourseDashboardView'){
        this.$router.replace({ name: 'CourseDashboardView', params: { courseId: this.courseId } });
      }
    },
    navigateToMainPage() {
      if (this.$route.name !== 'CourseEditIntroView'){
        this.$router.replace({ name: 'CourseEditIntroView', params: { courseId: this.courseId } });
      }

    },
    navigateToCatalogue() {
      if (this.$route.name !== 'courseEditCatalogue') {
        this.$router.replace({name: 'courseEditCatalogue', params: {courseId: this.courseId}});
      }
    },
    // navigateToComment(){
    //   if (this.$route.name !== 'courseEditCatalogue') {
    //     this.$router.replace({name: 'CourseCommentView', params: {courseId: this.courseId}});
    //   }
    // },

    goHome() {
      //console.log(this.coursename)
      // 从本地存储获取现有的 courseInfo 对象
      const courseInfo = JSON.parse(localStorage.getItem('courseInfo')) || {};

      // 如果存在该课程信息，则删除它
      if (courseInfo.hasOwnProperty(this.$props.courseId)) {
        delete courseInfo[this.$props.courseId];
        localStorage.setItem('courseInfo', JSON.stringify(courseInfo));
      }
      this.$router.back();
      // 关闭当前页面（如果允许）
      // if (window.history.length > 1) {
      //   this.$router.back(); // 返回上一页
      // } else {
      //   this.$router.push('/'); // 跳转到首页
      // }

      window.close()
    },
    handleBeforeClose(done) {
      this.showChat = false;  // 关闭聊天窗口的显示状态
      done();  // 执行此回调，确认关闭对话框
    },
    sendMessage() {
      if (this.userMessage.trim() === '') return;

      // 用户消息
      this.messages.push({ sender: 'user', text: this.userMessage });

      // 简单的模拟机器人回复
      setTimeout(() => {
        this.messages.push({ sender: 'robot', text: `你说的是：${this.userMessage}` });
        this.userMessage = ''; // 清空输入框
      }, 1000); // 模拟延迟
    },
    toggleLike() {
      this.ucinteraction.likeStatus = Number(!this.ucinteraction.likeStatus);
      this.updateUCInteraction();

    },
    toggleFavorite() {
      this.ucinteraction.collectStatus = Number(!this.ucinteraction.collectStatus);
      this.updateUCInteraction();
    },
    UpdateToBackendAndsaveToLocalStoarge(statusName){
      this.course_form.publishedStatus = statusName;
      let messages = '';
      if(statusName === "REVIEWING"){
        messages = "提交成功，请等待审核"
      }
      if(statusName === "PUBLISHED"){
        messages = `课程${this.coursename}第${this.course_form.versionNumber}版发布成功`
      }
      if(statusName === "NOT_PASS"){
        messages = `成功拒绝课程${this.coursename}第${this.course_form.versionNumber}版发布`
      }
      if(statusName === "OFFSHELVE"){
        messages = `成功下架课程${this.coursename}第${this.course_form.versionNumber}版`
      }
      //console.log(messages)
      this.previousStatus = this.courseStatus;
      request.post("course_version/update", this.course_form).then(res => {
        if (res.code === '0') {
          //console.log("到内层了")
          this.$message({
            message: messages,
            type: 'success'
          })

          this.courseStatus = statusName;
          
          let courseInfo = localStorage.getItem("courseInfo")
              ? JSON.parse(localStorage.getItem("courseInfo"))
              : {};
          // 假设你想更新 this.$props.courseId 对应的 versionNumber
          const courseId = this.$route.params.courseId;

          courseInfo[courseId]["publishedStatus"] = statusName;

          // 再次保存回 localStorage
          localStorage.setItem("courseInfo", JSON.stringify(courseInfo));
          
        } else {
          this.$message.error("操作失败");
        }
      })

      //如果要求课程发布，且之前不是OFFSHELVE,则进一步开始复制过程
      //console.log("同意发布:",statusName,"之前状态",this.previousStatus)
      if(statusName === "PUBLISHED" && this.previousStatus !== "OFFSHELVE"){
        request.get(`course_version/copy_to_newVersion/${this.courseId}`).then(res => {
          if (res.code === '0') {
            //console.log("到内层了")
            this.$message({
              message: "fork新课程版本成功",
              type: 'success'
            })
            this.previousStatus = statusName;
          } else {
            this.$message.error("操作失败");
          }
        })
      }
      

    },
    submitPublish() {
      this.$confirm('提交审核后将无法编辑。是否确认提交？', '确认提交', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        //将当前课程的publishedStatus变为REVIEWING
        this.UpdateToBackendAndsaveToLocalStoarge("REVIEWING")
      }).catch(() => {
        // 用户取消，不做任何处理
      });


    },
    allowPublish(allowed){
      //如果允许发布，则往后端发送相关指令，启动发布相关的后端处理
      if(allowed){
        this.UpdateToBackendAndsaveToLocalStoarge("PUBLISHED")
        //后端相关处理
      }
      else{
        this.UpdateToBackendAndsaveToLocalStoarge("NOT_PASS")
      }
      //如果不允许发布，则将课程的publishedStatus变为NOT_PASS
    },
    offshelve(){
      if(this.courseStatus === "PUBLISHED"){
        this.UpdateToBackendAndsaveToLocalStoarge("OFFSHELVE")
      }
      else{
        this.UpdateToBackendAndsaveToLocalStoarge("PUBLISHED")
      }
    }
  }
}
</script>


<template>
  <el-container style="height: 100vh;"
                v-show="(user.usercategory === 'Learner' && courseStatus === 'PUBLISHED')
                || user.usercategory !== 'Learner'">
  <!--对header的状态进行配置-->
    <el-header>
      <el-button @click="goHome">离开课程</el-button>
      <div class="header-content">
        <h1>{{this.coursename}}</h1>
      </div>
      <div v-if="user.usercategory === 'Learner'" class="right-side-button-group">
<!--        如果是学生，可以点赞收藏之类的，如果是老师，只有发布的按钮-->
        <el-button
            :icon="ucinteraction.likeStatus  ? 'el-icon-caret-top': 'el-icon-arrow-up'"
            :type="ucinteraction.likeStatus ? 'info' : 'danger'"
            round
            size="small"
            @click="toggleLike"
        >
          {{ ucinteraction.likeStatus ? '已点赞' : '点赞' }}
        </el-button>

        <el-button
            :icon="ucinteraction.collectStatus ? 'el-icon-star-on' : 'el-icon-star-off'"
            :type="ucinteraction.collectStatus ? 'info' : 'primary'"
            round
            size="small"
            @click="toggleFavorite"
        >
          {{ ucinteraction.collectStatus ? '已收藏' : '收藏' }}
        </el-button>

        <div class="rate-container">
          <el-rate
              v-model="ucinteraction.rateScore"
              @change="handleRateChange"
              text-color="#ff9900"
              score-template="{value}">
          </el-rate>
        </div>
<!--        <el-button-->
<!--            :icon="isFollowed ? 'el-icon-check': 'el-icon-plus'"-->
<!--            :type="isFollowed ? 'info' : 'success'"-->
<!--            round-->
<!--            size="small"-->
<!--            @click="toggleFollow"-->
<!--        >-->
<!--          {{ isFollowed ? '已关注' : '关注' }}-->
<!--        </el-button>-->
      </div>

    <div v-if="user.usercategory === 'Teacher'" class="right-side-button-group">
<!--      <el-button-->
<!--          :icon="isFollowed ? 'el-icon-check': 'el-icon-plus'"-->
<!--          :disabled="!allowToEdit"-->
<!--          type="info"-->
<!--          round-->
<!--          size="small"-->
<!--          @click="toggleFollow"-->
<!--      >-->
<!--        {{ allowToEdit ? '勘误修改' : '不处于可提交状态' }}-->
<!--      </el-button>-->
      <el-button
          :icon="courseStatus !== 'PUBLISHED' && courseStatus !== 'REVIEWING' ? 'el-icon-s-claim': 'el-icon-s-release'"
          :type="courseStatus !== 'PUBLISHED' && courseStatus !== 'REVIEWING' ? 'primary':'info'"
          :disabled ="courseStatus === 'PUBLISHED' || courseStatus === 'REVIEWING'"
          round
          size="small"
          @click="submitPublish"
      >
        {{ (courseStatus !== 'PUBLISHED' && courseStatus !== 'REVIEWING')  ? '提交审核' : '不处于可提交状态' }}
      </el-button>

    </div>

      <div v-if="user.usercategory === 'Manager'" class="right-side-button-group">
        <!--      <el-button-->
        <!--          :icon="isFollowed ? 'el-icon-check': 'el-icon-plus'"-->
        <!--          :disabled="!allowToEdit"-->
        <!--          type="info"-->
        <!--          round-->
        <!--          size="small"-->
        <!--          @click="toggleFollow"-->
        <!--      >-->
        <!--        {{ allowToEdit ? '勘误修改' : '不处于可提交状态' }}-->
        <!--      </el-button>-->
        <el-button v-if="courseStatus === 'REVIEWING'"
            icon="el-icon-s-claim"
            type="success"
            round
            size="small"
            @click="allowPublish(true)"
        >
          允许发布
        </el-button>
        <el-button v-if="courseStatus === 'REVIEWING'"
            icon= 'el-icon-s-release'
            type="danger"
            round
            size="small"
            @click="allowPublish(false)"
        >
          拒绝发布
        </el-button>
        <el-button v-if="courseStatus === 'PUBLISHED' || courseStatus === 'OFFSHELVE'"
            :icon="courseStatus === 'PUBLISHED'? 'el-icon-bottom': 'el-icon-s-shop'"
            type="info"
            round
            size="small"
            @click="offshelve">
          {{ courseStatus === 'PUBLISHED' ? '下架' : '上架' }}
        </el-button>

      </div>
    </el-header>
    <el-container>
      <el-aside width="200px" style="background-color: #9693e1;">
        <el-menu default-active="$route.path" router
                 background-color= "#8264cd"
                 text-color="#dbc6ac"
                 active-text-color="#ffd04b">
          <el-menu-item @click="navigateToDashboard">
            <template slot="title"><i class="el-icon-data-analysis" style="color:#dbc6ac"></i>课程审计信息</template>
          </el-menu-item>
          <el-menu-item  @click="navigateToMainPage">
            <template slot="title"><i class="el-icon-s-order" style="color:#dbc6ac"></i>课程主要信息</template>
          </el-menu-item>
          <el-menu-item @click="navigateToCatalogue">
            <template slot="title"><i class="el-icon-s-unfold" style="color:#dbc6ac"></i>课程目录</template>
          </el-menu-item>
<!--          <el-menu-item @click="navigateToComment">-->
<!--            <template slot="title"><i class="el-icon-s-unfold" style="color:#dbc6ac"></i>讨论区</template>-->
<!--          </el-menu-item>-->
<!--          <el-submenu index="2">-->
<!--            <template slot="title"><i class="el-icon-menu"></i>模块选择</template>-->
<!--            <el-menu-item-group>-->
<!--              <el-menu-item index="/coursesEdit/:courseName/catalogue">公告/FAQ页面</el-menu-item>-->
<!--              <el-menu-item index="2-2">资料下载页面</el-menu-item>-->
<!--              &lt;!&ndash; 更多模块选项 &ndash;&gt;-->
<!--            </el-menu-item-group>-->
<!--          </el-submenu>-->
<!--          <el-menu-item index="/coursesEdit/:courseId/setting">-->
<!--            <template slot="title"><i class="el-icon-setting" style="color:#dbc6ac"></i>课程相关设置</template>-->
<!--          </el-menu-item>-->
<!--          <el-menu-item index="/coursesEdit/:courseId/publish_status_checklist">-->
<!--            <template slot="title"><i class="el-icon-s-operation" style="color:#dbc6ac"></i>发布信息管理</template>-->
<!--          </el-menu-item>-->
        </el-menu>

      </el-aside>

      <el-main>
        <router-view></router-view>
      </el-main>
<!--      &lt;!&ndash; 以下是AI助手的代码 &ndash;&gt;-->
<!--      <div>-->
<!--        &lt;!&ndash; 触发悬浮窗的按钮 &ndash;&gt;-->
<!--        <el-button @click="showDialog = !showDialog" type="primary" icon="el-icon-service" circle class="floating-btn">-->

<!--        </el-button>-->

<!--        &lt;!&ndash; 悬浮窗（使用element-ui的Dialog组件）&ndash;&gt;-->
<!--        <el-dialog-->
<!--            :visible.sync="showDialog"-->
<!--            title="悬浮窗"-->
<!--            width="300px"-->
<!--            :before-close="handleBeforeClose"-->
<!--            :modal="false"-->
<!--            custom-class="chat-dialog"-->
<!--        >-->
<!--          <div class="chat-box">-->
<!--            <div class="messages">-->
<!--              <div v-for="(msg, index) in messages" :key="index" :class="msg.sender">-->
<!--                <p>{{ msg.text }}</p>-->
<!--              </div>-->
<!--            </div>-->
<!--            <el-input-->
<!--                v-model="userMessage"-->
<!--                placeholder="请输入你的问题"-->
<!--                @keyup.enter.native="sendMessage"-->
<!--            >-->
<!--              <template slot="append">-->
<!--                <el-button @click="sendMessage" icon="el-icon-chat-dot-round" circle></el-button>-->
<!--              </template>-->
<!--            </el-input>-->
<!--          </div>-->
<!--        </el-dialog>-->
<!--      </div>-->
    </el-container>


  </el-container>


</template>


<style scoped>
  .el-main{
    background:
      /* 中心径向渐变，中心稍微偏向左侧，使用柔和的蓝色和白色 */
        radial-gradient(circle at left, rgb(230, 219, 151), #8ad6cd);

    background-repeat: no-repeat;
  }
  .el-header{
    background:
        radial-gradient(circle at left, rgb(174, 172, 232), rgba(166, 189, 239, 0.77));
    display: flex;
    align-items: center; /* 垂直居中 */
    justify-content: space-between; /* 分散对齐，这里可以根据需要调整 */
  }
  .header-content {
    flex-grow: 1;
    display: flex;
    justify-content: center;
  }

  /* 悬浮机器人头像按钮 */
  .floating-btn {
    position: fixed;
    bottom: 20px;  /* 距离底部的距离 */
    right: 20px;   /* 距离右侧的距离 */
    z-index: 9999; /* 确保在页面最上层 */
    cursor: pointer;
  }

  .floating-btn img {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    transition: transform 0.3s ease-in-out;
  }

  .floating-btn img:hover {
    transform: scale(1.1);
  }

  /* 聊天对话框样式 */
  /deep/ .chat-dialog {
    position: fixed;
    bottom: 80px;
    right: 20px;
    z-index: 9999;
    border-radius: 10px;
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
    transition: transform 0.3s ease-in-out;
  }

  /deep/ .chat-dialog .el-dialog__body {
    padding: 10px;
    max-height: 400px;
    overflow-y: auto;
  }

  .chat-box {
    display: flex;
    flex-direction: column;
    height: 300px;
  }

  .messages {
    flex-grow: 1;
    margin-bottom: 10px;
    overflow-y: auto;
  }

  .messages .user p {
    background-color: #f0f0f0;
    padding: 5px 10px;
    border-radius: 10px;
    margin: 5px 0;
    max-width: 70%;
    word-wrap: break-word;
  }

  .messages .robot p {
    background-color: #007bff;
    color: white;
    padding: 5px 10px;
    border-radius: 10px;
    margin: 5px 0;
    max-width: 70%;
    word-wrap: break-word;
  }

  .rate-container {
    background-color: rgba(240, 248, 255, 0.9); /* 淡蓝白色 + 不透明度 */
    padding: 10px;
    margin-left: 20px;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    display: inline-block;
  }

  .right-side-button-group {
    display: flex;
    gap: 10px;
    margin: 10px 0;
  }

  .el-input {
    margin-top: auto;
  }
</style>
