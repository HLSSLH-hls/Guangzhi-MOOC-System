<script>
export default {
  name: "CourseWelcome",
  props:["courseId"],
  created(){
    this.load()
  },
  methods:{
    load(){
      this.current_course_info = localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$route.params.courseId]["courseName"]:{}
    }
  },
  data(){
    return{
      current_course_info:""
    }

  }
}
</script>

<template>
  <div class="center-box">
    <div class="glass-card">
      <p class="welcome-text">欢迎来到</p>
      <p class="course-name">{{this.current_course_info}}</p>

    </div>
  </div>

</template>

<style scoped>
.center-box {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100%; /* 占满父容器 */
  background: linear-gradient(to right, rgba(211, 204, 227, 0.5), rgba(233, 228, 240, 0.5));
}

.glass-card {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 20px;
  width: 300px;
  height: 200px;
  background: rgba(255, 255, 255, 0.2); /* 半透明背景 */
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 12px;
  box-shadow: 0 4px 30px rgba(0, 0, 0, 0.1);
  backdrop-filter: blur(10px); /* 磨玻璃效果 */
  -webkit-backdrop-filter: blur(10px); /* 兼容 Safari */
}

.course-name {
  color: #1acaaf;
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 10px;
}

.welcome-text {
  color: #1971af;
  font-size: 18px;
}
</style>