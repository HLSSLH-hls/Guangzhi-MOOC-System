<script>
export default {
  name: "CourseDetailPageHeader",
  props: {
    title: {
      type: String,
      default: "标题", // 默认标题
    },
    showBackButton: {
      type: Boolean,
      default: true, // 是否显示返回上一页按钮
    },
    showHomeButton: {
      type: Boolean,
      default: true, // 是否显示回到首页按钮
    },
  },
  methods: {
    goToHomePage() {
      this.$emit("home-click"); // 触发父组件定义的逻辑
    },
    goBack() {
      this.$emit("back-click"); // 触发父组件定义的逻辑
    },
  },
};
</script>

<template>
  <div class="header-container">
    <div class="left-group">
      <button v-if="showHomeButton" @click="goToHomePage">回到首页</button>
      <button v-if="showBackButton" @click="goBack">返回上一页</button>
    </div>
    <div class="title">{{ title }}</div>
    <div class="right-group">
      <!-- 右侧插槽 -->
      <slot name="right"></slot>
    </div>
  </div>
</template>

<style scoped>
.header-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px;
  border-bottom: 1px solid #ddd;
}

.left-group {
  display: flex;
  gap: 10px;
}

.title {
  text-align: center;
  flex-grow: 1;
  font-size: 20px;
  font-weight: bold;
}

.right-group {
  display: flex;
  gap: 10px;
}
</style>


<!-- 以下为示例的父组件使用代码

<template>
  <div>
    <CourseDetailPageHeader
      :title="'课程详情页'"
      :showBackButton="true"
      :showHomeButton="false"
      @home-click="handleHomeClick"
      @back-click="handleBackClick"
    >

<template #right>
  <button @click="handleExtraAction">额外功能1</button>
  <button @click="handleAnotherAction">额外功能2</button>
</template>
</CourseDetailPageHeader>
</div>
</template>

<script>
import CourseDetailPageHeader from "./CourseDetailPageHeader.vue";

export default {
  components: {
    CourseDetailPageHeader,
  },
  methods: {
    handleHomeClick() {
      console.log("回到首页被点击");
      this.$router.push("/");
    },
    handleBackClick() {
      console.log("返回上一页被点击");
      this.$router.back();
    },
    handleExtraAction() {
      console.log("额外功能1被点击");
    },
    handleAnotherAction() {
      console.log("额外功能2被点击");
    },
  },
};
</script>

定义右侧插槽内容 -->
