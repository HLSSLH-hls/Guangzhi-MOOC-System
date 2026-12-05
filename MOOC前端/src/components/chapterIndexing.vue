<template>
  <div class="chapter-indexing">
    <el-aside width="300px" class="chapter-indexing-aside">
      <el-tree
          :data="treeData"
          :props="defaultProps"
          highlight-current
          node-key="id"
          :expand-on-click-node="false"
          @node-click="handleNodeClick"
      >
        <template v-slot="{ node, data }">
          <span>{{ data.label }}</span>
          <el-button v-if="editable" type="text" size="mini" @click="editNode(data)">编辑</el-button>
        </template>
      </el-tree>
    </el-aside>
  </div>
</template>

<script>
export default {
  name: "ChapterIndexing",
  props: {
    treeData: {
      type: Array,
      required: true,
    },
    editable: {
      type: Boolean,
      default: false,
    },
  },
  data() {
    return {
      defaultProps: {
        children: "children",
        label: "label",
      },
    };
  },
  methods: {
    handleNodeClick(node) {
      this.$emit("node-click", node);
    },
    editNode(node) {
      this.$emit("edit-node", node);
    },
  },
};
</script>

<style scoped>
.chapter-indexing {
  height: 100%;
  background-color: #f5f5f5;
  border-right: 1px solid #dcdcdc;
}

.chapter-indexing-aside {
  overflow-y: auto;
  height: 100%;
  padding: 10px;
}

.el-tree .el-tree-node__content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 5px;
}

.el-tree .el-button {
  margin-left: 10px;
}
</style>
