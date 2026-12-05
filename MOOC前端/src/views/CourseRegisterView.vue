

<template>
  <el-container>
    <el-header>
      <span>Courses | Consciousness research</span>
      <el-button type="success" @click="preview">Preview</el-button>
    </el-header>

    <el-main>
      <h1>Curriculum</h1>

      <el-form ref="sectionForm" :model="sectionForm" label-width="120px">
        <el-form-item label="New Section">
          <el-input v-model="sectionForm.name"></el-input>
          <el-button @click="cancel">Cancel</el-button>
          <el-button type="primary" @click="save">Save</el-button>
        </el-form-item>
      </el-form>

      <el-link @click="newLesson">New lesson</el-link>
      <el-link @click="bulkUpload">Bulk upload</el-link>
      <el-link @click="editSummary">Section summary</el-link>
    </el-main>

    <el-footer>
      <el-button type="text" @click="addNewSection">
        <i class="el-icon-plus"></i> New section
      </el-button>
    </el-footer>
  </el-container>
</template>

<script>
import { ref } from 'vue';

export default {
  name: "CourseRegisterView",
  setup() {
    const sectionForm = ref({
      name: 'New section',
    });

    const preview = () => {
      // 预览逻辑
    };

    const save = () => {
      // 保存章节逻辑
    };

    const cancel = () => {
      // 取消逻辑
    };

    const newLesson = () => {
      // 新建课程逻辑
    };

    const bulkUpload = () => {
      // 批量上传逻辑
    };

    const editSummary = () => {
      // 编辑章节摘要逻辑
    };

    const addNewSection = () => {
      // 添加新章节逻辑
    };

    return {
      sectionForm,
      preview,
      save,
      cancel,
      newLesson,
      bulkUpload,
      editSummary,
      addNewSection,
    };
  },
};
</script>

<style scoped>
.el-header, .el-footer {
  background-color: #b3c0d1;
  color: white;
  text-align: right;
  line-height: 60px;
}

.el-main {
  background-color: #e9eef3;
  color: #333;
  text-align: center;
}
</style>

