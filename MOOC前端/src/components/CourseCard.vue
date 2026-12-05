<script>
export default {
  name: "CourseCard",
  props: {
    course: {
      type: Object,
      required: true,
      default: () => ({
        image: "",
        extraInfo: "",
        title: "",
        description: "",
        actions: [],
      }),
    },
  },
  methods: {
    handleAction(action) {
      if (action.callback) {
        action.callback();
      }
    },
  },
};
</script>

<template>
  <div class="course-card-container">
    <el-card shadow="hover" class="course-card">
      <!-- 图片部分 -->
      <div class="course-image">
        <img :src="course.image" alt="课程图片" />
        <div class="image-overlay">
          <!-- 图片上的额外信息 -->
          <span class="extra-info">{{ course.extraInfo }}</span>
        </div>
      </div>

      <!-- 课程信息部分 -->
      <div class="course-info">
        <h3 class="course-title">{{ course.title }}</h3>
        <p class="course-description">{{ course.description }}</p>
        <div class="course-buttons">
          <el-button
              v-for="(action, index) in course.actions"
              :key="index"
              size="small"
              type="primary"
              @click="handleAction(action)"
          >
            {{ action.label }}
          </el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<style scoped>
.course-card-container {

  width: 300px; /* 可调整卡片宽度 */
  margin: 10px;
}

.course-card {
  padding: 0;
  overflow: hidden;
  border-radius: 8px;
}

.course-image {
  position: relative;
  height: 50%; /* 占上半部分 */
  overflow: hidden;
}

.course-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.image-overlay {
  position: absolute;
  bottom: 10px;
  right: 10px;
  background: rgba(0, 0, 67, 0.6);
  color: #fff;
  padding: 5px 10px;
  border-radius: 4px;
  font-size: 12px;
}

.course-info {
  padding: 15px;
  height: 50%; /* 占下半部分 */
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.course-title {
  font-size: 16px;
  font-weight: bold;
  margin: 0;
}

.course-description {
  font-size: 14px;
  color: #666;
  margin: 5px 0;
}

.course-buttons {
  display: flex;
  gap: 10px;
  justify-content: flex-start;
}
</style>