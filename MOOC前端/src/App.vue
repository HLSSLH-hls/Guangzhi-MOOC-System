<template>
  <div id="app">
    <router-view/>
  </div>
</template>


<style>

.el-main{
  background:
    /* 中心径向渐变，中心稍微偏向左侧，使用柔和的蓝色和白色 */
      radial-gradient(circle at left, rgba(83, 115, 184, 0.77), #cda0c5);

  background-repeat: no-repeat;
}
</style>

