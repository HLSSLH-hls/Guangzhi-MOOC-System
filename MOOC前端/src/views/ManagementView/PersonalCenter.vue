<template>
  <div >
    <el-row type="flex" justify="center">
      <el-col :span="8">
        <el-card class="user-info-card">
          <div class="user-info">
            <h2>个人信息</h2>
            <div class="info-item" v-for="(value, label) in user" :key="label">
              <span class="label">{{ label }}:</span>
              <span class="value">{{ value }}</span>
            </div>
          </div>
          <div class="actions">
            <el-button type="primary" @click="openEditDialog">编辑信息</el-button>
            <el-button type="danger" @click="logout">退出登录</el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 编辑信息对话框 -->
    <el-dialog :visible.sync="editDialogVisible" title="编辑个人信息">
      <el-form :model="editForm">
        <el-form-item label="用户名">
          <el-input v-model="editForm.username"></el-input>
        </el-form-item>
        <el-form-item label="详细信息">
          <el-input type="textarea" v-model="editForm.user_info" maxlength="1000" show-word-limit></el-input>
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input type="textarea" v-model="editForm.contact_info" maxlength="300" show-word-limit></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveChanges">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import request from "@/utils/request";

export default {
  name: 'SettingView',
  created() {
    this.loadUser()
  },
  data() {
    return {
      //user:localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{}
      logined_user:{},
      user: {
        名称: "张三",
        详细信息: "这个用户的详细信息不超过100字。",
        联系方式: "zhangsan@example.com",
        角色: "普通用户",
        创建于: "2023-01-01",
      },
      editForm:{
        id:null,
        username:'',
        user_info:'',
        contact_info:'',
      },
      editDialogVisible: false,
      color:'#f37012'
  };
  },
  methods: {
    handleResetEditForm(){
      this.editForm={
            id:null,
            username:'',
            user_info:'',
            contact_info:'',
      }
    },
    loadUser(){
      this.logined_user = localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{};
      this.user["名称"] = this.logined_user.username;
      this.user["创建于"] = this.logined_user.create_time;
      this.user["详细信息"] = this.logined_user.user_info;
      this.user["联系方式"] = this.logined_user.contact_info;
      this.user["角色"] = this.logined_user.usercategory;
    },
    openEditDialog() {
      // 初始化表单数据
      this.editForm.username = this.logined_user.username;
      this.editForm.user_info = this.logined_user.user_info;
      this.editForm.contact_info = this.logined_user.contact_info;
      this.editDialogVisible = true;
    },
    saveChanges() {
      this.editForm.id = this.logined_user.id;
      this.editDialogVisible = false;
      request.post("/user/update", this.editForm).then(res => {
        if (res.code === '0') {
          console.log("到更新用户内层了")
          this.$message({
            message: "更新用户成功",
            type: 'success'
          });
          // 保存修改到当前登录的用户信息
          this.logined_user["username"] = this.editForm.username;
          this.logined_user["contact_info"] = this.editForm.contact_info;
          this.logined_user["user_info"] = this.editForm.user_info;
          this.handleResetEditForm()
          localStorage.setItem("user",JSON.stringify(this.logined_user));
          this.loadUser()
        } else {
          this.$message.error(res.data);
        }

      });
    },
    logout() {
      // 这里应该有退出登录的逻辑，比如清除token，跳转到登录页面等
      localStorage.removeItem("user");
      this.$message.success('退出成功');
      this.$router.push('/login');
    }
  },
};


</script>

<style scoped>
.setting-view {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
}

.user-info-card {
  text-align: center;
}

.info-item {
  display: flex;
  align-items: baseline;
  margin-bottom: 10px;
}
.info-item .label {
  font-weight: bold;
  width: 100px;
  text-align: left;
}
.info-item .value {
  margin-left: 10px;
  flex: 1;
  text-align: left;
}
.actions {
  margin-top: 20px;
  display: flex;
  justify-content: space-between;
}
</style>
<style>

</style>
