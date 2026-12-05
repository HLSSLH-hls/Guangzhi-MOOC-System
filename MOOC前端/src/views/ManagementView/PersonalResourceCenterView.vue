

<script>

import FileSystemNavigation from "@/components/FileSystemNavigation.vue";

export default {
  name: "PersonalResourceCenterView.vue",
  component:{FileSystemNavigation},
  data() {
    return {
      uploadFormVisbile:false,
      uploadForm:{},
      activeMenu: "1",
      fileTree:{},
      currentFolderId:0,
      currentFolderTree:[
        { id:0,name:"首页",children: []},
        { id: 1,
            name: "意识转移",
            upload_time:"2024-12-18 12:01:09",
            isFolder:true,
            update_time: "2024-12-18 12:02:09",
            size: "-",
            parent_id:0,
            courseware_type:null,
            path_str:"",
            path_node_list:[],
            children:[

        ]
        },
        { id:2,name: "文本内容",
            isFolder:false,
            upload_time:"2024-12-18 10:01:09",
            update_time: "2024-12-18 11:00:00",
            size: "2MB",
            parent_id:0,
            courseware_type:null,
            path_str:"",
            path_node_list:[],
            children:[

        ]
        },
      ],
      current_fileList: [
        { id: 1,
          name: "意识转移",
          upload_time:"2024-12-18 12:01:09",
          isFolder:true,
          update_time: "2024-12-18 12:02:09",
          size: "-",
          parent_id:0,
          courseware_type:null,
          path_str:"",
          path_node_list:[],
          children:[

          ]
        },
        { id:2,name: "文本内容",
          isFolder:false,
          upload_time:"2024-12-18 10:01:09",
          update_time: "2024-12-18 11:00:00",
          size: "2MB",
          parent_id:0,
          courseware_type:null,
          path_str:"",
          path_node_list:[],
          children:[

          ]
        },
      ],
      current_PathNodeList: [
        { id:0,name: 'Home'},
        { id:1,name: '意识转移' }
        // 更多路径项
      ],
    };
  },
  methods: {
    handleFileTypeFilter(fileType){
      console.log("Here");
    },
    handleFileClick(row){
      // 判断该文件是否可以查看，如果可以查看，则进入详情页面

    },
    handleFolderClick(row){
      // 设置当前路径和加载新文件夹的内容
      this.currentFolderId = folder.id;
      //this.loadFolderContent(folder.id); // 从后端获取内容
    },
    handleDownload(row){
      //location.href
    },
    handleRename(row){

    },
    handleMove(row){

    },
    handleDelete(row){

    },
    openUploadDialog(){
      this.uploadFormVisbile = true
    },
    handleFileUpload(){

    },
    handleFileUploadSuccess(){

    },
    handleFileUploadRemove(){

    },
    handleFileUploadError(){

    },
    handleFolderCreate(){

    },
    handleBatchDelete(){

    },
    handleBatchMove(){

    },
    handleBatchDownload(){

    },

    handlePathClick(node,index){
      //查询对应ID的文件列表并返回到当前文件列表中
    },
    handleBackToParent(node){

    },
    hanldeBackToHomePath(node){

    },
    showButton(row){
      row.showButton = true;
    },
    hideButton(row){
      row.showButton = false;
    },
    handleSizeChange(size) {
      console.log(`每页 ${size} 条`);
    },
    handleCurrentChange(page) {
      console.log(`当前页: ${page}`);
    },
    handleRemove(file, fileList) {
      console.log(file, fileList);
    },
    handlePreview(file) {
      console.log(file);
    },
    handleExceed(files, fileList) {
      this.$message.warning(`当前限制选择 3 个文件，本次选择了 ${files.length} 个文件，共选择了 ${files.length + fileList.length} 个文件`);
    },
    beforeRemove(file, fileList) {
      return this.$confirm(`确定移除 ${ file.name }？`);
    }
  }
}
</script>

<template>
  <el-container style="height: 100vh;">
    <!-- 左侧导航栏 -->
    <el-aside width="200px">
      <el-menu :default-active="activeMenu" class="el-menu-vertical-demo">
        <el-menu-item @click="handleFileTypeFilter('all')">
          <i class="el-icon-folder"></i>
          <span>全部</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('video')">
          <i class="el-icon-video-camera"></i>
          <span>视频</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('audio')">
          <i class="el-icon-headset"></i>
          <span>音频</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('ppt')">
          <i class="el-icon-s-marketing"></i>
          <span>PPT</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('pdf')">
          <i class="el-icon-tickets"></i>
          <span>PDF</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('richtext')">
          <i class="el-icon-document"></i>
          <span>富文本文件</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('assignment')">
          <i class="el-icon-edit-outline"></i>
          <span>作业</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('assessment')">
          <i class="el-icon-s-order"></i>
          <span>测验</span>
        </el-menu-item>
        <el-menu-item @click="handleFileTypeFilter('other')">
          <i class="el-icon-box"></i>
          <span>其他</span>
        </el-menu-item>
      </el-menu>


    </el-aside>

    <!-- 主体区域 -->
    <el-container>
      <!-- 顶部工具栏 -->
      <el-header>
        <el-button type="primary" icon="el-icon-upload" @click="openUploadDialog">上传</el-button>
        <el-button type="success" icon="el-icon-folder-add" @click="handleFolderCreate()">新建文件夹</el-button>
        <el-button type="danger" icon="el-icon-delete" @click="handleBatchDelete()">批量删除</el-button>
        <el-button type="warning" icon="el-icon-right" @click="handleBatchMove()">批量移动</el-button>
        <el-button type="info" icon="el-icon-download" @click="handleBatchDownload()" class="BatchDownloadButton">批量下载</el-button>
      </el-header>


      <!-- 文件路径导航 -->
      <div class="path-navigation">
        <el-button class = "backToParent" type = "text" @click="handleFolderClick(scope.row)">

          <span><i class="el-icon-back"></i> </span>
        </el-button>

        <el-button
            v-for="(node, index) in current_PathNodeList"
            :key="node.id"
            type="text"
            class="path-button"
            @click="handlePathClick(node,index)"
        >
          {{node.name}}
          <!-- 添加分隔符，最后一个节点不显示分隔符 -->
          <span v-if="index !== current_PathNodeList.length - 1" class="separator">/</span>
        </el-button>
      </div>

      <!-- 文件列表 -->
      <el-main>
        <el-table :data="current_fileList"  height="calc(80% - 60px)" style="width: 100%" border>
          <el-table-column prop="name">
            <template slot="header">
              <el-tooltip effect="dark" content="文件夹或文件名称" placement="top">
                <span>文件<i class="el-icon-question"></i> </span>
              </el-tooltip>
            </template>
            <template slot-scope="scope">
              <el-button v-if="scope.row.isFolder" class="el-icon-folder" type = "text"
                         @click="handleFolderClick(scope.row)"
                         > {{scope.row.name}}</el-button>
              <el-button v-if="!scope.row.isFolder" class="el-icon-tickets" type = "text"
                         @click="handleFileClick(scope.row)"> {{scope.row.name}}</el-button>

            </template>
          </el-table-column>
          <el-table-column prop="file_type" label="操作" width="260">
            <template slot-scope="scope">
              <el-button @click="handleDownload(scope.row)" icon = "el-icon-download" type = "text" class = "fileOperButton">下载</el-button>
              <el-button @click="handleDelete(scope.row)" icon = "el-icon-delete" type = "text" class = "fileOperButton">删除</el-button>
              <el-button @click="handleRename(scope.row)" icon = "el-icon-edit" type = "text" class = "fileOperButton">重命名</el-button>
              <el-button @click="handleMove(scope.row)" icon = "el-icon-rank" type = "text" class = "fileOperButton">移动到</el-button>
            </template>
          </el-table-column>
          <el-table-column prop="file_type" width="100">
            <template slot="header">
              <el-tooltip effect="dark" content="使用的是课件的类型，无论什么类型的文件，都会被归类到课件的范畴" placement="top">
                <span>文件类型 <i class="el-icon-question"></i> </span>
              </el-tooltip>
            </template>
          </el-table-column>
          <el-table-column prop="upload_time" label="上传时间" width="100"/>
          <el-table-column prop="update_time" label="修改时间" width="100" />
          <el-table-column prop="size" label="大小" width="100" />

        </el-table>
      </el-main>

      <!-- 底部分页控件 -->
      <el-footer>
        <el-pagination
            background
            layout="sizes, prev, pager, next, jumper"
            :total="100"
            :page-sizes="[15, 30, 50, 100]"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
        />
      </el-footer>
    </el-container>

    <!-- 上传文件的对话框 -->
    <el-dialog title="上传文件" :visible.sync="uploadFormVisbile" :close-on-click-modal="false">
      <el-form :model="uploadForm" label-width="100px">
        <!-- 文件上传 -->
        <el-upload
            class="upload-demo"
            action="/api/upload"
            :data="uploadForm"
            :on-success="handleFileUploadSuccess"
            :on-error="handleFileUploadError"
            :on-remove="handleFileUploadRemove"
            :file-list="fileList"
            list-type="text"
            :show-file-list="true"
            :auto-upload="true"
            multiple>
          <el-button type="primary" icon="el-icon-upload">上传文件</el-button>
        </el-upload>

        <!-- 提交按钮 -->
        <el-form-item>
          <el-button
              type="primary"
              @click="handleFileUpload"
          >
            提交文件
          </el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <!-- 新建文件夹的对话框 -->
    <el-dialog>

    </el-dialog>
  </el-container>


</template>

<style scoped>
.el-container{
  height: 85%;
}
.el-header {
  display: flex;
  align-items: center;
  background-color: #d8d1df;
  padding: 10px;
  gap: 10px;
}

.el-aside {
  height: 85%;
  background-color: #f9fafc;
  border-right: 1px solid #ebeef5;
}

.el-breadcrumb {
  padding: 10px 20px;
  font-size: 14px;
}

.fileButton{
 font-size:19px;
}

.fileOperButton{
  font-size: 13px;
}

.BatchDownloadButton{
  background-color: #42b983;
}

.el-footer {
  text-align: center;
  padding: 10px;
  background-color: #dac2bd;
}
.el-main{
  height: 100%;
  background: linear-gradient(to bottom right, #d7b0f4, #97c4f5); /* 渐变背景 */
}

.path-navigation {
  display: flex;
  align-items: center;
  font-size: 14px;
  height: 6vh;
  background-color: #d3dae6;
}
.path-button {
  margin: 0; /* 清除默认外边距 */
  padding: 0 0px; /* 为按钮内容添加左右间距 */
  color: #3a4443; /* 按钮文字颜色 */
  font-size: 14px;
  font-weight: bold;
  cursor: pointer;
  display: flex;
  align-items: center;
}
.separator {
  margin: 0 0 0 8px; /* 调整与按钮的间距 */
  color: #120f0f; /* 分隔符颜色 */
  font-size: 14px; /* 保持与按钮一致的字体大小 */
}

.backToParent{
  margin: 0 0 0 8px;
  padding-right: 10px;
  color: #0e2646;
}

.upload-demo{

}
</style>