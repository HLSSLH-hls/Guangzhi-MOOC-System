<script>
import request from "@/utils/request";

export default {
  name: "CategoryManagementView.vue",
  created() {
    this.load()
  },
  data(){
    return{
      rules: {
        categoryName: [
          { required: true, message: '请输入学科类别名称', trigger: 'blur' },
          { min: 2, max: 40, message: '课程名称长度在 2 到 40 个字符', trigger: 'blur' }
        ],
        categoryDescription: [
          { required: false, message: '请输入学科类别描述', trigger: 'blur' },
          { min: 1, max: 1000, message: '课程名称长度在 1 到 1000 个字符之间', trigger: 'blur' }
        ],
        // 其他字段的验证规则...
      },
      courseName:'默认名称',
      allSelected:false,
      allExpanded:false,
      //courseCount:9,
      checkbox_not_selected: true,
      activeChapter:null,//用于鼠标hover上去后加载数据
      draggedNode: null,
      selectedRows: [],//用于标记选中的列
      // data: JSON.parse(JSON.stringify(chapters)),
      currentChapOrSecName: "",
      currentEditingNode: null,//用于显示当前编辑的节点
      dialogFormVisible: false,
      to_update:false,//当前的框是否是用于更新的
      to_addsubcategory: false,//当前的框是否是用于增加子节点的
      current_editing_categories:{
        categoryName:"",
        categoryDescription:""
      },
      subject_categories: [
        {
          id: 1,
          label: "计算机科学",
          data: {
            subjectCategoryId: 1,
            categoryName: "计算机科学",
            categoryDescription:"",
            parentCategoryId: null,
            categorySystemName:"个人自定义的分类",
            creater_Id:11
          },
          children: [
            {
              id: 2,
              label: "人工智能",
              data: {
                subjectCategoryId: 2,
                categoryName: "人工智能",
                categoryDescription:"",
                parentCategoryId: 1,
                categorySystemName:"个人自定义的分类",
                creater_Id:11
              },
              children: []
            }
          ]
        }
      ],
      //Used to store courseware_index temporarily
      sectionNumeber:[],
      definedProp: {
        children: "children",
        label: "name"
      },
      newCategory: {
        id:0,
        label:"my_tree_label",
        data:{
          subjectCategoryId:2,
          parentCategoryId: null,
          categoryName: "",
          categoryDescription:"",
          categorySystemName:"个人自定义的分类",
          creater_Id:11
        },
        children:[]
      },
    }

  },
  methods:{
    load(){
      request.get("subject-categories/tree").then(res => {
        if(res.code === "0"){
          //console.log(res.data);
          this.subject_categories = res.data;
        }
      })


    },
    // 一个辅助函数，用于递归搜索并找到给定节点的父节点
    findParentNode(nodeId, subjectCategories) {
      for (const category of subjectCategories) {
        for (const children of category.children) {
          if (children.id === nodeId) {
            // 找到匹配的节点，返回其父节点
            return children;
          }
          if (children.children && children.children.length > 0) {
            // 递归搜索子节点
            const parent = this.findParentNode(nodeId, [children]);
            if (parent) {
              return parent;
            }
          }
        }
      }
      return null; // 如果没有找到父节点，返回null
    },
    resetNewCategory(){
      this.newCategory = {
        id:0,
        label:"my_tree_label",
        data:{
          subjectCategoryId:2,
          parentCategoryId: null,
          categoryName: "",
          categoryDescription:"",
          categorySystemName:"个人自定义的分类",
          creater_Id:11
        },
        children:[]}
    },
    resetCurrentEditingCategory(){
      this.current_editing_categories = {
        categoryName:"",
        categoryDescription:""
      }
    },
    chooseAllorNot(){
      console.log(this.checkbox_not_selected);
      if(this.allSelected){
        this.$refs.tree.setCheckedKeys([]);
        this.allSelected = false;
        this.checkbox_not_selected = true;
      }
      else{
        //如果没有被全选，则全选
        this.$refs.tree.setCheckedNodes(this.subject_categories);
        this.allSelected = true;
        this.checkbox_not_selected = false;
      }
    },
    setActiveChapter(data) {
      this.activeChapter = data;
    },
    //打开对话框，然后把当前编辑的节点用数据表示
    OpenDialog(data,to_update,to_addsubcategory){
      this.resetCurrentEditingCategory()

      this.to_addsubcategory = to_addsubcategory;
      //用于之后在前端树中添加相应的data
      this.currentEditingNode = data;
      if (to_update){
        this.to_update = true
        this.current_editing_categories.categoryName = data.data.categoryName;
        this.current_editing_categories.categoryDescription = data.data.categoryDescription;
      }
      this.dialogFormVisible = true
    },

    saveChanges(){
      this.$refs.subcategory_form.validate((valid) => {
        if (valid) {
          // 表单验证通过，执行提交逻辑
          // 例如：发送请求到后端，处理数据等
          this.newCategory.data.categoryName = this.current_editing_categories.categoryName;
          this.newCategory.data.categoryDescription = this.current_editing_categories.categoryDescription;
          this.newCategory.data.parentCategoryId = this.currentEditingNode.data.parentCategoryId;
          if(this.to_addsubcategory){
            this.newCategory.data.parentCategoryId = this.currentEditingNode.data.subjectCategoryId;
          }
          //console.log(this.newCategory.data)
          //如果是更新的话，更改当前节点数据
          if(this.to_update){
            this.to_update = false;

            this.currentEditingNode.data.categoryName = this.current_editing_categories.categoryName;
            this.currentEditingNode.data.categoryDescription = this.current_editing_categories.categoryDescription;

            request.put(`subject-categories/update/${this.currentEditingNode.data.subjectCategoryId}`,this.currentEditingNode.data).then(res => {
              if (res.code === '0') {
                //console.log("到批量删除用户语句")
                this.$message({
                  message: "成功更新学科类别",
                  type: 'success'
                });

              } else {
                this.$message.error(res.data || "未成功更新");
              }
            })
          }
          else{
            console.log(this.newCategory)
            request.post("subject-categories/addCategory", this.newCategory.data).then(res => {
              if (res.code === '0') {
                //console.log("到批量删除用户语句")
                this.$message({
                  message: "成功添加学科类别",
                  type: 'success'
                });
                this.load()

              } else {
                this.$message.error(res.data || "未成功删除");
              }
            })
            //console.log(this.newCategory)

            if(this.to_addsubcategory) {
              this.to_addsubcategory = false

            }else{
              console.log("插入同级节点")
              this.load()
            }


            //console.log(this.$refs.tree)
          }

          this.dialogFormVisible = false;// 关闭对话框
        } else {
          // 表单验证失败，提示不合法
          this.$message.error('表单信息不完整或不合法！');
          // 不关闭对话框
        }
      });




      this.currentEditingNode = null;
      this.resetNewCategory()

    },
    deleteCategory(node,data){
      request.delete(`subject-categories/${data.data.subjectCategoryId}`).then(res =>{
        if (res.code === '0') {
          //console.log("到批量删除用户语句")
          this.$message({
            message: "成功删除学科类别",
            type: 'success'
          });

          this.$refs.tree.remove(node);

        } else {
          this.$message.error(res.data || "未成功删除");
        }

      })


    },
    handleBatchDelete(){
      //console.log(this.selectedRows)
      const rows = []
      for(var selectedRow of this.selectedRows){
        rows.push(selectedRow.data)
      }

      console.log(rows)


      request.put("/subject-categories/batch_delete",rows).then(res => {
        if (res.code === '0') {
          //console.log("到批量删除用户语句")
          this.$message({
            message: "成功批量删除相关学科类别",
            type: 'success'
          });
          this.load()

        } else {
          this.$message.error(res.data || "未成功删除");
        }

      })
    },
    handleCheckChange(data, checked, indeterminate) {
      // 如果当前节点被选中，直接设置为可操作
      if (checked) {
        this.checkbox_not_selected = false;
        this.selectedRows.push(data);
        //console.log("触发handlecheckchange且应响应为可批量操作")
        return;
      }
      // 如果节点取消选中，则从selectedRows列表中移除
      const index = this.selectedRows.findIndex(item => item.id === data.id);
      if (index !== -1) {
        this.selectedRows.splice(index, 1);
      }
      // 同时检查是否还有其他选中节点
      const hasCheckedNodes = this.$refs.tree.getCheckedKeys().length > 0;
      this.checkbox_not_selected = !hasCheckedNodes;

    },


  }
}
</script>

<template>
  <el-container>
    <el-main>
      <div class="high_level_operation">
        <el-button round size="small" @click="chooseAllorNot">全选/取消</el-button>
        <el-button type = "primary" size="small" @click="OpenDialog([],false,false)">新增课程类别</el-button>
        <el-button type="danger"  size = "small" icon="el-icon-delete" :disabled="checkbox_not_selected"  @click="handleBatchDelete()">批量删除</el-button>

      </div>
      <div>
        <el-tree :data="subject_categories" :props="definedProp" ref="tree" highlight-current show-checkbox
                 @check-change="handleCheckChange"

                 node-key="id"
                 :expand-on-click-node="false">
          <div class="custom-tree-node" slot-scope="{ node, data }" @mouseover="setActiveChapter(data)" @mouseout="setActiveChapter(null)">

            <div>
              <span>{{ data.data.categoryName}}</span>
            </div>

            <div v-show="activeChapter && activeChapter.id === data.id" class="action-buttons">
              <!-- 章节操作按钮 -->
              <el-button @click="OpenDialog(data,false,false)" size="mini" type="text">新增类别</el-button>
              <el-button @click="OpenDialog(data,false, true)" size="mini" type="text">新增子分类</el-button>
              <el-button @click="OpenDialog(data,true,false)" size="mini" type="text">修改类别名称</el-button>
              <el-button @click="deleteCategory(node,data)" size="mini" type="text">删除类别</el-button>
            </div>

          </div>
        </el-tree>

      </div>

    </el-main>

    <el-dialog title="学科分类信息" :visible.sync="dialogFormVisible">
      <el-form :model="this.current_editing_categories" :rules="rules" ref="subcategory_form">

        <el-form-item required label="学科分类名称" :label-width="formLabelWidth" prop="categoryName">
          <el-input v-model="current_editing_categories.categoryName" autocomplete="off"></el-input>
        </el-form-item>

        <!-- 课程代码 -->
        <el-form-item label="学科分类描述" :label-width="formLabelWidth" prop="categoryDescription">
          <el-input type="textarea" maxlength="1000" show-word-limit v-model="current_editing_categories.categoryDescription" autocomplete="off"></el-input>
        </el-form-item>


      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="saveChanges()">确 定</el-button>
      </div>
    </el-dialog>

  </el-container>




</template>

<style scoped>
.high_level_operation{
  display:flex;
  background :
      linear-gradient(to right, #dac2bd, #dac9cc);
  padding:6px 8px;
  align-items: center;

}
.el-main{
  background : #b8b9b9;
}
.custom-tree-node {
  flex: 1;
  display: flex;
  align-items: center;
  font-size: 14px;
  padding-right: 8px

}
.action-buttons {
  display: flex;
  align-items: center;
  padding-left: 30px
}
</style>