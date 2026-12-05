<template>
  <div>
    <el-container>
      <!-- 文件路径导航 -->
      <el-breadcrumb separator="/" class="file-path">
        <el-breadcrumb-item v-for="item in path" :key="item.id">{{ item.name }}</el-breadcrumb-item>
      </el-breadcrumb>

      <!-- 文件列表 -->
      <el-table :data="fileList" @row-click="selectFile" border>
        <el-table-column prop="name" label="文件名" />
        <el-table-column prop="size" label="大小" width="100" />
        <el-table-column prop="time" label="修改时间" width="180" />
      </el-table>


      <el-footer>
        <!-- 分页控件 -->
        <el-pagination
            background
            layout="sizes, prev, pager, next"
            :total="totalFiles"
            :page-size="pageSize"
            @current-change="fetchFiles"
        />
      </el-footer>
    </el-container>

  </div>
</template>

<script>
export default {
  name:"CloudFilePicker",
  data() {
    return {
      path: [{ id: 1, name: "全部文件" }], // 路径导航
      fileList: [], // 文件列表数据
      totalFiles: 0,
      pageSize: 10,
      selectedFile: null,
    };
  },
  methods: {
    fetchFiles(page = 1) {
      // 模拟从服务器获取文件数据
      this.fileList = [
        { id: 1, name: "课件1.ppt", size: "2MB", time: "2024-01-01" },
        { id: 2, name: "文档.pdf", size: "1MB", time: "2024-01-02" },
      ];
      this.totalFiles = 20; // 假设总文件数
    },
    selectFile(row) {
      this.selectedFile = row; // 选中文件
      this.$emit("file-selected", row); // 向父组件传递选中文件
    },
  },
  mounted() {
    this.fetchFiles();
  },
};
</script>

<style scoped>
.file-path {
  margin-bottom: 10px;
}
.el-footer{
  padding: 10px;
}

</style>
