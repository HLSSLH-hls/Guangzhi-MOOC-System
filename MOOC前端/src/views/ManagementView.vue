<template>
  <div>
    <el-container>
      <!-- Header -->
      <el-header class="adminHeader">
        <div class="logo" @click="goHome">
          <img src="/moocIcon.png"  class="logo-img"/>
          <span class="logo-text">广知MOOC</span>
        </div>
<!--        <el-badge :value="12">-->
<!--          <el-button type = "text" class = "el-icon-bell"></el-button>-->
<!--        </el-badge>-->

      </el-header>
    </el-container>

    <!-- Sidebar-->
    <el-container>
      <el-aside  style="background-color: #c2cac6; min-height: 100vh;color: white;width:240px" >
        <el-menu
            default-active="$route.path" router
            background-color= "#c2cac6"
            text-color="#000"
            active-text-color="#080952"
           >
          <el-menu-item index="/admin/dashboard">
            <i class="el-icon-data-analysis"></i>
            <span slot="title">Dashboard</span>
          </el-menu-item>
          <el-menu-item v-show="this.user.usercategory === 'Manager'" index="/admin" >
            <i class="el-icon-user"></i>
            <span slot="title">人员管理</span>
          </el-menu-item>
          <el-menu-item index="/courses">
            <i class="el-icon-s-grid"></i>
            <span slot="title">课程管理</span>
          </el-menu-item>

<!--          <el-submenu index="4">-->
<!--            <template slot="title"><i class="el-icon-document"></i><span>个人资源管理</span></template>-->

<!--            <el-menu-item index="/personalResources"><i class="el-icon-document"></i>我的文件</el-menu-item>-->
<!--            <el-menu-item index="2-2">我的笔记</el-menu-item>-->
<!--            <el-menu-item index="2-3">我的书签</el-menu-item>-->
<!--            <el-menu-item index="2-4">我的作业</el-menu-item>-->
<!--            <el-menu-item index="2-8">我的书签</el-menu-item>-->
<!--            <el-menu-item index="2-8">我的任务</el-menu-item>-->
<!--            &lt;!&ndash; 更多模块选项 &ndash;&gt;-->

<!--          </el-submenu>-->
          <el-menu-item v-show="this.user.usercategory === 'Manager'" index="/courseCategory">
            <i class="el-icon-s-management"></i>
            <span slot="title">课程分类体系管理</span>

          </el-menu-item>
<!--          <el-submenu index = "7">-->
<!--            <template slot="title"><i class="el-icon-s-fold"></i><span>分类与标签管理</span></template>-->
<!--            -->
<!--            <el-menu-item index="7-2">-->
<!--              标签管理-->
<!--            </el-menu-item>-->
<!--          </el-submenu>-->

<!--          <el-menu-item index="9">-->
<!--            <i class="el-icon-copy-document"></i>-->
<!--            <span slot="title">测验管理（包括成绩）</span>-->
<!--          </el-menu-item>-->
          <el-menu-item index="/personal_setting">
            <i class="el-icon-setting"></i>
            <span slot="title">设置</span>
          </el-menu-item>
        </el-menu>
      </el-aside>

      <!-- Main Content -->
      <el-main><!-- Sidebar style="background-color: #88aaa7;"-->
        <router-view></router-view>
      </el-main>
    </el-container>
  </div>
</template>


<style scoped>

.el-main{
  background:
    /* 中心径向渐变，中心稍微偏向左侧，使用柔和的蓝色和白色 */
      radial-gradient(circle at left, rgba(83, 115, 184, 0.77), #cda0c5);

  background-repeat: no-repeat;


}
.adminHeader{
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 0 20px;

    background-color: #aebecb;

    color: #081d32;

}

.logo {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.logo-img {
  height: 40px;
  width: 40px;
  margin-right: 10px;
  border-radius: 8px;
  box-shadow: 0 0 6px rgba(0, 0, 0, 0.2);
  object-fit: cover;
}

.logo-text {
  font-size: 22px;
  font-weight: bold;
  color: #120c0c;
  text-shadow: 1px 1px 2px rgb(161, 176, 202);
  font-family: "Segoe UI", "Microsoft YaHei", sans-serif;
}
</style>
<script>
export default {
  name: 'LayoutView',

  data(){
    return{
      user:localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{}
    }
  },
  methods:{
    goHome(){
      this.$router.push("/homepage");
    },
  }
}

</script>
