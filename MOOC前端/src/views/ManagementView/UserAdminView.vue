<template>
  <div class="user-management">
    <div class="action-bar">
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="用户名">
          <el-input v-model="searchForm.username" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="用户类型" >
          <el-select v-model="searchForm.userType" placeholder="请选择用户类型">
            <el-option label="不限" value="ALL"></el-option>
            <el-option label="教师" value="Teacher"></el-option>
            <el-option label="学生" value="Learner"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

    </div>
    <div class="action-bar2">
      <el-button type="primary" icon="el-icon-circle-plus-outline" @click="handleAdd">添加用户</el-button>

      <!-- 导入按钮（带提示） -->
      <el-tooltip content="注意只支持xlsx的导入" placement="top" effect="light">
        <div>
          <el-upload
              ref="uploadRef"
              action=""
              :http-request="handleImport"
              :show-file-list="false"
              accept=".xls,.xlsx"
          >
            <el-button type="primary" icon="el-icon-upload2">导入用户数据</el-button>
          </el-upload>
        </div>
      </el-tooltip>

      <el-button type="success" icon="el-icon-download" :disabled="!canBatchExport" @click="batchExport(false)">
        批量导出
      </el-button>

      <el-button type="info" icon="el-icon-printer" @click="batchExport(true)">
        导出所有数据
      </el-button>

      <el-button type="danger" icon="el-icon-delete" :disabled="!canBatchDelete" @click="handleBatchDelete()">
        批量删除
      </el-button>
    </div>

    <el-table :data="userList" border style="width: 100%" @selection-change="handleSelectionChange" :row-key="getRowKeys">

      <el-table-column type="selection" :reserve-selection="true"></el-table-column>
      <el-table-column prop="id" label="ID" width="50"></el-table-column>
      <el-table-column prop="username" label="用户名">
        <template slot-scope="scope">
<!--          <i class="dotClass" style="background-color: #67C23A"></i>-->
          <span>{{scope.row.username}}</span>
        </template>


      </el-table-column>

      <el-table-column prop="password" label="密钥"></el-table-column>
      <el-table-column prop="usercategory" label="用户类型"></el-table-column>
      <el-table-column prop="is_active" label="是否还存在" sortable>
        <template #default="scope">
          <el-tag :type="scope.row.is_active ? 'success' : 'danger'">
            {{ scope.row.is_active ? '是' : '否' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="create_time" label="创建时间" sortable></el-table-column>
      <el-table-column label="操作" width="190">
        <template #default="scope">
          <el-button size="mini" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
          <el-button size="mini" type="danger" v-show = "scope.row.is_active === true" @click="handleDelete(scope.row,true)">软删除</el-button>
          <el-button size="mini" type="success" v-show = "scope.row.is_active === false" @click="handleDelete(scope.row,false)">恢复</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 新增与对话的信息对话框 -->
    <el-dialog :visible.sync="DialogVisible" title="用户信息" @closed = "handleResetUserForm">
      <el-form :model="userForm">
        <el-form-item label="用户名">
          <el-input v-model="userForm.username"></el-input>
        </el-form-item>
        <el-form-item label="密码" v-show = "this.Dialog_for_add === true">
          <el-input v-model="userForm.password"></el-input>
        </el-form-item>
        <el-form-item label="详细信息">
          <el-input type="textarea" v-model="userForm.user_info" maxlength="1000" show-word-limit></el-input>
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input type="textarea" v-model="userForm.contact_info" maxlength="300" show-word-limit></el-input>
        </el-form-item>
        <el-form-item label="用户角色" v-show = "this.Dialog_for_add === true">
          <el-select v-model="userForm.usercategory" placeholder="请选择用户类型">
            <el-option label="教师" value="Teacher"></el-option>
            <el-option label="学生" value="Learner"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="DialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveChanges">保存</el-button>
      </div>
    </el-dialog>

    <el-pagination
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="totalUsers"
        :page-size="pageSize"
        :current-page.sync="currentPage"
        :page-sizes="[10,20,30,40]"
        @size-change="handleSizeChange"
        @current-change="handlePageChange">
    </el-pagination>

  </div>
</template>

<script>


import request from "@/utils/request";

export default {
  name: "UserAdminView",

  data() {
    return {
      DialogVisible: false,
      Dialog_for_add:false,
      pageSize:10,
      searchForm: {
        username: '',
        userType: ''
      },
      userForm:{
        username:'',
        usercategory: 'Manager',
        is_active: true,
        user_info:'',
        create_time:'',
        contact_info:'',
      },
      selectedRows:[],
      userList: [],
      currentOffset: 0,
      totalUsers: 0,
      currentPage: 1,
    };
  },
  computed:{
    canBatchDelete(){
      return this.selectedRows.length >= 2;
    },
    canBatchExport(){
      return this.selectedRows.length >= 1;
    }
  },
  methods: {
    findBySearch(includeUserRole,includeUserName){
      let findPath = '';
      this.userForm.username = this.searchForm.username;
      if(includeUserRole === false){
        findPath = 'find_by_username'
      }
      else{
        findPath = 'find_by_usernameAndRole'
        this.userForm.usercategory = this.searchForm.userType;
      }
      console.log("/user/"+findPath+"/"+this.currentOffset+"/"+this.pageSize);
      console.log(this.userForm);
      request.post("/user/"+findPath+"/"+this.currentOffset+"/"+this.pageSize,this.userForm,{
        headers: {
          'Content-Type': 'application/json'
        }}).then(res => {
        if (res.code === '0') {
          console.log(res);
          this.userList = res.data;
          this.totalUsers = res.pageTotal;
        } else {
          console.log("请求/user/"+findPath+"出错")
        }
      })
    },
    getRowKeys(row){
      return row.id;
    },
    handleSearch() {
      //request.get("api/user/")
      if(this.searchForm.userType === '' || this.searchForm.userType === "ALL"){
        this.findBySearch(false,true);
      }
      else{
        this.findBySearch(true,true);
      }
      console.log('搜索', this.searchForm);
    },
    handleReset() {
      this.searchForm = { username: '', userType: '' };
      this.handleResetUserForm();
    },
    handleResetUserForm(){
      console.log("正在重置")
      this.userForm = {
            username:'',
            usercategory: 'Manager',
            is_active: true,
            user_info:'',
            create_time:'',
            contact_info:'',
      }
    },
    handleAdd() {
      this.DialogVisible = true
      this.Dialog_for_add = true

      console.log('添加用户');
    },
    // 抽象出通用的用户操作函数(新增和编辑用户）
    async handleUserOperation(url, userForm, successMessage) {
      try {
        const res = await request.post(url, userForm);
        if (res.code === '0') {
          console.log(successMessage);
          this.$message({
            message: successMessage,
            type: 'success'
          });
        } else {
          this.$message.error(res.data);
        }
      } catch (error) {
        console.error(`${successMessage}失败:`, error);
        this.$message.error(`${successMessage}失败，请稍后重试`);
      }
    },

    // 主函数
    async saveChanges() {
      if (this.Dialog_for_add) {
        // 检查用户类别是否正确
        if (this.userForm.usercategory === "Manager" || this.userForm.usercategory === "null") {
          this.$message({ message: "请选择你的身份", type: 'error' });
          return;
        }

        // 调用通用函数处理新增用户
        await this.handleUserOperation.call(this, "/user/register", this.userForm, "新增用户成功");
        this.Dialog_for_add = false; // 关闭新增对话框
      } else {
        // 调用通用函数处理更新用户
        await this.handleUserOperation.call(this, "/user/update", this.userForm, "更新用户成功");
      }

      // 关闭对话框并执行其他操作
      this.DialogVisible = false;
      this.handleResetUserForm();
      this.handleSearch();
    },

    // 数据导入的处理逻辑
    async handleImport(option) {
      const file = option.file;
      const formData = new FormData();
      formData.append("file", file);

      try {
        const res = await request.post('/user/import', formData, {
          headers: {
            'Content-Type': 'multipart/form-data'
          }
        });

        if (res.code ==='0') {
          this.$message.success(res.message || "导入成功！");
        } else {
          this.$message.error(res.message || "导入失败！");
        }
        this.findBySearch(false,false);
      }
      catch (err) {
        this.$message.error("导入出错！");
        console.error(err);
      }
    },

    //export_all用于检查是否全部导出

    batchExport(export_all){
      if(this.totalUsers === 0){
        return;
      }
      let address = "/user/batch_export"


      // 获取当前时间
      let now = new Date();

      // 格式化时间，例如：YYYY-MM-DD HH:mm:ss
      let year = now.getFullYear();
      let month = (now.getMonth() + 1).toString().padStart(2, '0'); // 月份从0开始，因此需要+1
      let day = now.getDate().toString().padStart(2, '0');
      let hours = now.getHours().toString().padStart(2, '0');


      // 拼接时间戳
      let timestamp = `${year}-${month}-${day}-${hours}点`;

      // 生成文件名
      let download_name = `选择的用户数据（${timestamp}下载）.xlsx`;
      let export_rows = this.selectedRows;
      //全部输出
      if(export_all){
        // 导出全部
        download_name = `全部用户数据（${timestamp}下载）.xlsx`
        request.get("user/export_all",{responseType:'blob'}).then(res=>{
          console.log(res.data)
          const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
          const link = document.createElement('a');
          link.href = URL.createObjectURL(blob);
          link.download =download_name;
          link.click();
        })
        return
      }
      //输出选中的部分
      request.post(address, export_rows, {
        responseType: 'blob' // 👈 关键：告诉浏览器这是一个文件流
      }).then(res => {
        console.log(res.data)
        const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' });
        const link = document.createElement('a');
        link.href = URL.createObjectURL(blob);
        link.download =download_name;
        link.click();

      });
    },
    handleEdit(row) {
      this.DialogVisible = true
      this.Dialog_for_add = false
      this.userForm = row
      console.log('编辑用户', row);
    },
    handleDelete(row, to_delete) {
      this.userForm = row;
      const url = to_delete
          ? "/user/soft_delete/" + row.id
          : "/user/recover_soft_delete/" + row.id;
      const successMessage = to_delete ? "软删除用户成功" : "恢复用户成功";
      const errorMessage = to_delete ? "软删除失败" : "恢复失败";
      this.handleDeleteRequest(url, successMessage, errorMessage);
    },
    handleDeleteRequest(url, successMessage, errorMessage) {
      request.delete(url).then(res => {
          if (res.code === '0') {
            console.log("到删除用户内层了")
            this.$message({
              message: successMessage,
              type: 'success'
            });

          } else {
            this.$message.error(res.data || errorMessage);
          }
          this.handleResetUserForm()
          this.handleSearch()
        });

    },
    handleSelectionChange(selection){
      this.selectedRows = selection;
      console.log(selection)
    },
    //批量删除
    handleBatchDelete() {
      if(this.totalUsers <= 1){
        return;
      }
      console.log(this.selectedRows)
      request.put("/user/batch_delete",this.selectedRows).then(res => {
        if (res.code === '0') {
          console.log("到批量删除用户语句")
          this.$message({
            message: "成功批量删除相关用户",
            type: 'success'
          });


        } else {
          this.$message.error(res.data || "未成功删除");
        }
        this.handleResetUserForm()
        this.handleSearch()
      });

    },


    //页面大小改变后，重置回第一页
    handleSizeChange(size) {
      this.currentPage = 1;
      this.pageSize = size;
      this.currentOffset = 0;
      this.handleResetUserForm();
      this.handleSearch();
      console.log("页面大小改变",size);
    },
    //页面改变后，做一些计算然后重新搜索
    handlePageChange(page) {
      this.currentPage = page;
      this.currentOffset = (this.currentPage - 1) * this.pageSize;
      this.handleResetUserForm();
      this.handleSearch();
      console.log('页码改变', page);
    },
    generateTestCase(){
      request.get("/user/generate_test").then(res=>{
        this.handleSearch()
      })
    }
  }
};
</script>

<style scoped>
.user-management {
  padding: 20px;
  background-color: #d4dddf;
  color: #096402;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.action-bar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 20px;
  background: #9eafd1;
  padding: 10px 15px;
  border-radius: 8px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.1);
}
.action-bar2 {
  display: flex;
  flex-wrap: wrap; /* 按需换行 */
  align-items: center;
  gap: 10px; /* 按钮之间的间距 */
  margin-bottom: 20px;
  background: #b9c0cb;
  padding: 10px 15px;
  border-radius: 8px;
  box-shadow: 0 1px 6px rgba(0, 0, 0, 0.1);
}
.search-form {
  display: flex;
  align-items: center;


}

.dotClass {
  width: 12px;
  height: 12px;
  border-radius: 50%;
  display: block;
}

.search-form .el-form-item {
  margin-right: 15px;
}

.add-user-button {
  margin-left: auto;
}

.allexport_button{
  margin-left: auto;
  background-color: #6bbf59;
}
.el-table {
  margin-bottom: 20px;
  background: #fff;
}
</style>
