<template>
  <div class="mooc-homepage">
    <!-- Header Navigation -->
    <el-header class="header">
      <div class="logo">
        <img src="/moocIcon.png"  class="logo-img" />
        <span class="logo-text">广知MOOC</span>
      </div>
      <div class="nav-item">
        <span @click="goTo('courses')">课程广场</span>
      </div>
<!--      <div class="nav-item">-->
<!--        <span @click="goTo('knowledge')">学科分类广场</span>-->
<!--      </div>-->
<!--      <div class="nav-item">-->
<!--        <span @click="goTo('courseware')">课件广场</span>-->
<!--      </div>-->
      <div class="user-name">
        <el-dropdown trigger="click" @command="handleUserMenuCommand">
          <span class="user-name-text">{{this.user.username}}</span>
          <el-dropdown-menu>
            <el-dropdown-item command="profile">个人中心</el-dropdown-item>
            <el-dropdown-item command="logout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>
      </div>
    </el-header>

    <!-- Main Content -->
    <el-main class="main">

      <div class="system-title">博学而笃志，切问而近思</div>
      <div class="search-container">
        <el-input
            v-model="searchQuery"
            placeholder="搜索课程..."
            size="large"
            @keyup.enter="search"
            class="search-input"
        ></el-input>
        <el-button type="primary" size="large" @click="search" class="search-button">
          搜索
        </el-button>
      </div>
    </el-main>
  </div>
</template>

<script>
export default {
  name: "HomePageView",
  data() {
    return {
      searchQuery: "",
      user:localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{}
    };
  },
  methods: {
    goTo(page) {
      if (page === "home") {
        this.$router.push("/");
      } else if (page === "courses") {
        this.$router.push("/search");
      } else if (page === "knowledge") {
        this.$router.push("/knowledge");
      }
    },
    handleUserMenuCommand(command) {
      if (command === "profile") {
        window.open("/home","_blank");
      } else if (command === "logout") {
        // Logic to handle logout
        console.log("成功退出登录");
        localStorage.removeItem("user");
        this.$router.push("login");
      }
    },
    search() {
      if (this.searchQuery.trim() !== "") {
        this.$router.push({path: "/search", query: {q: this.searchQuery}});
      }
    },
  },
};
</script>

<style scoped>
.mooc-homepage {
  display: flex;
  flex-direction: column;
  height: 100vh;
  font-family: 'Arial', sans-serif;
  background-color: #f0f0f0;
  color: #333;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  background-color: #1f1f1f;
  border-bottom: 2px solid #444;
  color: #fff;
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
  font-size: 20px;
  font-weight: bold;
}

.nav-item {
  font-size: 16px;
  cursor: pointer;
  margin-right: 20px;
  transition: color 0.3s;
}

.nav-item:hover {
  color: #00bcd4;
}

.user-name {
  display: flex;
  align-items: center;
  position: relative;
}

.user-name-text {
  margin-right: 5px;
  font-family:"KaiTi",serif;
  font-size: 26px;
  color: #dbcccc;
  cursor: pointer;
}

.main {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 20px;
}

.system-title {
  font-family: "STKaiti", "KaiTi", "FangSong", serif;
  font-size: 2.8rem;
  font-weight: bold;
  color: #fdf6ec; /* 柔和的米白色，适配紫蓝背景 */
  text-align: center;
  margin-bottom: 1rem;

  letter-spacing: 0.2em;
  line-height: 1.6;
  background: linear-gradient(90deg, #e2bdb0, #fbfae9, #d9e6dd);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  animation: fadeInSlide 4.1s ease-out;
}


@keyframes fadeInSlide {
  from {
    opacity: 0;
    transform: translateY(-20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.search-container {
  display: flex;
  gap: 10px;
  justify-content: center;
  align-items: center;
}

.search-input {
  width: 400px;
  border-radius: 5px;
}

.search-button {
  margin-left: 10px;
  background-color: #00bcd4;
  border-color: #00bcd4;
  color: #fff;
  font-weight: bold;
}

.search-button:hover {
  background-color: #0199a4;
  border-color: #0199a4;
}
</style>
