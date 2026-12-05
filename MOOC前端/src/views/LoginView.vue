<template>
  <div class = "flex-container">
    <div
        class="sidebar"
        :class="{ expanded: isExpanded }"
        @click="toggleSidebar"
    >
      <span class="vertical-text">登录说明</span>
      <i :class="isExpanded ? 'el-icon-caret-left' : 'el-icon-caret-top'"></i>
    </div>

    <!-- 说明框 -->
    <div class="sidebar-content" :class="{ visible: isExpanded }">
      <p>以下是详细的登录说明：</p>
      <ul>
        <li>【注册】如果是初次使用，请先注册，一个账号只<br>能拥有一个身份。</li>
        <li>【注册】用户名的限制：（1）不可使用系统中已<br>有的用户名，（2）字数范围（4-30个字符）。</li>
        <li>【注册】密码的限制：长度在4-15个字符之间。</li>
        <li>【登录】和注册的限制一样。</li>
      </ul>
    </div>
    <div class="login-container">

      <h1 class="title">在线MOOC系统</h1>
      <h2 class="title">登录页面</h2>


      <el-form ref="loginForm" :model="loginForm" label-width="140px">


        <el-form-item label="用户名"  prop="user_name">
          <el-input v-model="loginForm.username" prefix-icon="el-icon-user" autocomplete="off"></el-input>
        </el-form-item>

        <el-form-item label="密码" prop="password" >
          <el-input v-model="loginForm.password" prefix-icon ="el-icon-lock" show-password autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="登录或注册的身份"  prop="user_category">
          <el-select v-model="loginForm.usercategory" placeholder="请选择登录或注册的身份">
            <el-option label="学习者" value="Learner" class=""></el-option>
            <el-option label="教师" value="Teacher"></el-option>
            <el-option label="管理员" value="Manager"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div class="button-group">
        <el-button type="primary" @click="handleLogin">登录</el-button>
        <el-button type="primary" @click="handleRegister">注册</el-button>
      </div>
    </div>
  </div>

</template>

<style scoped>
.login-container{
  background: radial-gradient(circle at left, rgba(232, 211, 181, 0.27), rgba(12, 237, 185, 0.18));
  border-radius: 19px;
  border: 5px solid rgba(205, 250, 236, 0.28);
  max-width: 400px;
  justify-content: center;
  align-items: center;
  margin: auto;
  padding: 20px;
  backdrop-filter: blur(44px);
}
.flex-container {
  width: 100%;
  height: 100vh;
  background: radial-gradient(#dfb3d8, #c8a7e6, #a07fe1, #e46ed0);
  background-size: 300% 800%;
  animation: gradientFlow 25s ease infinite;
}
@keyframes gradientFlow {
  0%,
  100% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
}


.flex-container{
  display: flex;

  height: 100vh;
}
.title{
  flex-grow: 1;
  display: flex;
  justify-content: center;
  margin-bottom: 40px;
}

/* 登录说明按钮（竖长方体） */
.sidebar {
  position:absolute;
  align-items: center;
  justify-content: center;
  background: #409eff;
  color: #fff;
  writing-mode: vertical-rl; /* 竖版文字 */
  text-orientation: mixed;
  cursor: pointer;
  transition: all 0.3s;
  right: 10px; /* 紧贴容器的右侧 */
  top: 50%; /* 垂直居中 */
  transform: translateY(-50%); /* 向上移动自身高度的一半 */
  width: 20px; /* 长方体的宽度 */
  height: 120px; /* 长方体的高度 */
}
/* 箭头图标 */
.sidebar i {
  position: absolute;
  bottom: 10px;
  font-size: 18px;
  transition: transform 0.3s;
}

.sidebar-content {
  position: absolute;
  display: none;
  transition: opacity 0.3s, transform 0.3s;
  opacity: 1;
  top: 25%; /* 根据需要调整位置 */
  right: 60px; /* 使说明框在按钮右侧弹出 */
  padding: 15px;
  background: #e2eaea;
  border: 1px solid #9aa5c6;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}
.sidebar-content.visible {
  display: block;
  transform: translateX(0);
}
.button-group {
  display: flex;
  justify-content: space-between;
  margin-top: 60px;
}

</style>
<script>

import request from "@/utils/request"

export default {
  name: "LoginView.vue",

  data(){
    return {
      isExpanded: false,
      loginForm:{
        password:'',
        usercategory:'',
        username:''
      },
    }
  },

  /*created() {
  },*/
  methods: {
    toggleSidebar() {
      this.isExpanded = !this.isExpanded;
    },
    checkForm(){
      if(this.loginForm.usercategory === null || this.loginForm.usercategory === ""){
        this.$message({message:"请选择你的身份",type:'error'});
        return false;
      }
      return true;
    },
    handleLogin() {

      console.log(this.loginForm)
      this.loginForm.username = this.loginForm.username.trim()
      if(!this.checkForm()){return;}
      request.post("/user/login",this.loginForm).then(res=>{
        if (res.code === '0'){
          console.log("到内层了")
          this.$message({
            message:"登录成功",
            type:'success'
          });
          localStorage.setItem("user",JSON.stringify(res.data));
          console.log(JSON.stringify(res.data));
          this.$router.push("/homepage");
          //this.dialogFormVisible = false;
        }
        else{
          this.$message.error(res.data);

        }

      });

    },
    handleRegister(){
      console.log(this.loginForm)
      this.loginForm.username = this.loginForm.username.trim()
      if(!this.checkForm()){return;}
      request.post("/user/register",this.loginForm).then(res=>{
        if (res.code === '0'){
          console.log("到注册内层了")
          this.$message({
            message:"注册成功",
            type:'success'
          });

          //this.dialogFormVisible = false;
        }
        else{
          this.$message.error(res.data);
        }

      });

    }
  }






};
</script>

