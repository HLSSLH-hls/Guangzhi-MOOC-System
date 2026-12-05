<template>
  <div class="course-management">
    <div>
      <el-tabs
          v-model="activeTab"
          @tab-click="handleTabClick"
          class="custom-tab"
          type="card"
      >
        <el-tab-pane v-if="this.user.usercategory === 'Manager'" label="我管理的课程" name="managedCourses"></el-tab-pane>
        <el-tab-pane v-if="this.user.usercategory === 'Teacher'" label="我创建的课程" name="createdCourses"></el-tab-pane>
        <el-tab-pane v-if="this.user.usercategory === 'Learner'" label="我收藏的课程" name="collectedCourses"></el-tab-pane>
        <el-tab-pane v-if="this.user.usercategory === 'Learner'" label="我点赞的课程" name="likedCourses"></el-tab-pane>
        <el-tab-pane v-if="this.user.usercategory === 'Learner'" label="我评分过的课程" name="ratedCourses"></el-tab-pane>
        <el-tab-pane label="我浏览过的课程" name="viewedCourses"></el-tab-pane>
      </el-tabs>
      <el-collapse v-model="activeCollapse">
        <el-collapse-item>
          <template slot="title">

            <span>&nbsp&nbsp过滤和查询栏</span>
            <el-tooltip placement="top" effect="light" content="过滤和查询栏只支持基本的查询操作，更多数据分析请将数据下载至本地用excel或其他软件分析">
              <i class="el-icon-question"></i>
            </el-tooltip>
          </template>
          <el-form :model="courseSearchRequest" :rules="rules.searchRequestRules" ref="courseSearchRequest" label-width="100px">
            <el-form-item label="课程名称" prop="name" class="el_input_50">
              <el-input
                  v-model="courseSearchRequest.name"
                  maxlength="100"
                  show-word-limit
                  placeholder="请输入课程名称"
              ></el-input>
            </el-form-item>
            <el-form-item label="课程代码" prop="coursecode" class="el_input_50">
              <el-row>
                <el-col :span ="12">
              <el-input
                  v-model="courseSearchRequest.coursecode"
                  maxlength="40"
                  show-word-limit
                  placeholder="请输入课程代码"
              ></el-input>
              </el-col>
              <el-col :span="6">
                <span>&nbsp</span>
              </el-col>
              <el-col :span="6">
                <el-switch
                    v-model="courseSearchRequest.betweenNC"
                    active-text="和"
                    inactive-text="或">
                </el-switch>
              </el-col>
            </el-row>
            </el-form-item>

            <el-form-item label="版本号" prop="versionNumber" class="el_input_50">
              <el-row>
                <el-col :span ="12">
                  <el-input
                    v-model="courseSearchRequest.versionNumber"
                    placeholder="请输入版本号"
                ></el-input>
                </el-col>
                <el-col :span="6">
                  <span>&nbsp</span>
                </el-col>
                <el-col :span="6">
                  <el-switch
                      v-model="courseSearchRequest.betweenCV"
                      active-text="和"
                      inactive-text="或">
                  </el-switch>
                </el-col>
              </el-row>

            </el-form-item>

            <el-form-item label="课程分类" prop="category">
              <el-row>
                <el-col :span ="13">
              <el-cascader
                  :options ="this.cascaderOptions"
                  v-model="courseSearchRequest.category"
                  placeholder="请选择课程分类"
              ></el-cascader>
                </el-col>

                <el-col :span="6">
                  <el-switch
                      v-model="courseSearchRequest.betweenVC"
                      active-text="和"
                      inactive-text="或">
                  </el-switch>
                </el-col>
              </el-row>
            </el-form-item>
            <el-form-item label="发布状态" prop="publishstatus">
              <el-row>
                <el-col :span ="13">
              <el-select
                  v-model="courseSearchRequest.publishstatus"
                  placeholder="请选择发布状态"
              >
                <el-option label="已发布" value="PUBLISHED"></el-option>
                <el-option label="未发布" value="NOT_PUBLISHED"></el-option>
                <el-option label="审核中" value="REVIEWING"></el-option>
                <el-option label="未通过" value="NOT_PASS"></el-option>
                <el-option label="已下架" value="OFFSHELVE"></el-option>
              </el-select>
                </el-col>

                <el-col :span="6">
                  <el-switch
                      v-model="courseSearchRequest.betweenCP"
                      active-text="和"
                      inactive-text="或">
                  </el-switch>
                </el-col>
              </el-row>
            </el-form-item>




            <el-form-item>
              <el-button type="primary" @click="searchRequest('RESET')">查询</el-button>
              <el-button type = "primary" @click="resetSearchRequest()">重置搜索框</el-button>
            </el-form-item>
          </el-form>
        </el-collapse-item>
        <el-collapse-item name = "2" v-if="user.usercategory !== 'Learner'">
          <template slot="title">
            &nbsp&nbsp其它操作栏
          </template>
          <el-button v-if="user.usercategory === 'Teacher'" type="primary" icon ="el-icon-circle-plus-outline" class="add-user-button" @click="add()">新增课程</el-button>
<!--          <el-tooltip content = "解析课程" placement="top" effect="light">-->
<!--            <el-button type="primary" icon ="el-icon-upload2" class="add-user-button">导入课程数据</el-button>-->
<!--          </el-tooltip>-->

<!--          <el-button type="success" :disabled="!canBatchExport" icon ="el-icon-download"  class="add-user-button" >导出选择的课程信息（excel）</el-button>-->

          <el-button type="danger" :disabled="!canBatchDelete"  @click="handleBatchDelete()" icon="el-icon-delete" class="add-user-button" >批量删除</el-button>

        </el-collapse-item>

      </el-collapse>
    </div>

<!--新增的表单信息    -->
    <div>
      <el-dialog title="请填写要添加/修改的课程信息" :visible.sync="dialogFormVisible" :close-on-click-modal="false">
        <el-form :model="course_form" :rules="rules" ref="course_form">

<!--          <el-form-item label="学科分类" :label-width="formLabelWidth" prop="subjectCategory">-->
<!--            <el-select v-model="course_form.subjectCategory" placeholder="请选择学科分类">-->
<!--              <el-option label="未知" value="未知"></el-option>-->
<!--              <el-option label="计算机科学" value="计算机科学"></el-option>-->
<!--              <el-option label="人工智能" value="人工智能"></el-option>-->
<!--              <el-option label="认知科学" value="认知科学"></el-option>-->
<!--              <el-option label="语言学" value="语言学"></el-option>-->
<!--              <el-option label="神经科学" value="神经科学"></el-option>-->
<!--            </el-select>-->
<!--          </el-form-item>-->
          <!-- 课程名称 -->
          <el-form-item required label="课程名称" :label-width="formLabelWidth" prop="courseName">
            <el-input v-model="course_form.courseName" autocomplete="off"></el-input>
          </el-form-item>

          <!-- 课程代码 -->
          <el-form-item required label="课程代码" :label-width="formLabelWidth" prop="courseCode">
            <el-input v-model="course_form.courseCode" autocomplete="off"></el-input>
          </el-form-item>


          <!-- 学科分类 -->
          <el-form-item label="学科分类" prop="subjectCategory">
            <el-cascader
                v-model="course_form.subjectCategoryId"
                :options="this.cascaderOptions"
                placeholder="请选择学科分类"

            ></el-cascader>
          </el-form-item>
<!--          <el-form-item label="预估学时" :label-width="formLabelWidth" prop="timeCost">-->
<!--            <el-input v-model="course_form.timeCost" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="课程语言" :label-width="formLabelWidth" prop = "languageUsage">-->
<!--            <el-input v-model="course_form.languageUsage" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="先修课程" :label-width="formLabelWidth" prop = "prerequisites">-->
<!--            <el-input v-model="course_form.prerequisites" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="课程发布年份" :label-width="formLabelWidth" prop = "coursePublishYear">-->
<!--            <el-input v-model="course_form.coursePublishYear" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="教学者名称" :label-width="formLabelWidth" prop = "teacherName">-->
<!--            <el-input v-model="course_form.teacherName" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="教学者信息" :label-width="formLabelWidth" prop = "teacherInfo">-->
<!--            <el-input v-model="course_form.teacherInfo" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="课程概览" :label-width="formLabelWidth" prop = "courseOverview">-->
<!--            <el-input type = "textarea" v-model="course_form.courseOverview" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
<!--          <el-form-item label="课程详细描述" :label-width="formLabelWidth" prop = "courseDescription">-->
<!--            <div id = 'editor'></div>-->
<!--            <el-input type = "textarea" v-model="course_form.courseDescription" autocomplete="off"></el-input>-->
<!--          </el-form-item>-->
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="dialogFormVisible = false">取 消</el-button>
          <el-button type="primary" @click="submit()">确 定</el-button>


        </div>
      </el-dialog>
    </div>
    <!-- 视图切换按钮 -->
    <el-radio-group v-model="viewMode" class="toggle-buttons">
<!--      <el-radio-button label="list">列表模式</el-radio-button>-->
<!--      <el-radio-button label="card">卡片模式</el-radio-button>-->
    </el-radio-group>

    <div v-if="viewMode === 'card'" class="card-view">
      <el-card
          v-for="course in tableData"
          :key="course.courseId"
      >
        <div class="course-info">
          <h3 class="course-title">{{ course.courseName }}</h3>
          <p class="course-description">{{ course.description }}</p>
          <div class="course-buttons">
            <el-button
                v-for="(action, index) in course.actions"
                :key="index"
                size="small"
                type="primary"
                @click="handleAction(action)"
            >
              预览
            </el-button>
          </div>
        </div>

      </el-card>
    </div>
    <div v-else>
      <el-table :data="filteredTableData" style="width: 100%" border @selection-change="handleSelectionChange" :row-key="getRowKeys" >
        <el-table-column type="selection" :reserve-selection="false"></el-table-column>
        <el-table-column prop="courseId" label="课程UID"></el-table-column>
        <el-table-column prop="courseVersionId" label="版本UID"></el-table-column>
        <el-table-column prop="courseName" label="课程名称"></el-table-column>
        <el-table-column prop="versionNumber" label="版本号"></el-table-column>
        <el-table-column prop="subjectCategoryId" label="学科分类">
          <template slot-scope="scope">
            {{ formatCategoryPath(scope.row.subjectCategoryId) }}
          </template>
        </el-table-column>

        <el-table-column prop="publishedStatus" label="发布状态">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.publishedStatus)">
              {{ getStatusText(scope.row.publishedStatus) }}
            </el-tag>
          </template>

        </el-table-column>
        <el-table-column v-if="this.userRole === 'Manager'" sortable prop="isdeleted" label="删除状态">
          <template slot-scope="scope">
            <el-tag :type="scope.row.isdeleted ? 'danger' : 'success'">
              {{ scope.row.isdeleted ? '已删除' : '未删除' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="courseCode" label="课程代码"></el-table-column>
<!--        <el-table-column prop="learningObjective" label="学习目标"></el-table-column>-->
<!--        <el-table-column prop="courseOverview" label="课程概览"></el-table-column>-->
<!--        <el-table-column  prop="subjectCategoryId" label="学科类别ID"></el-table-column>-->
<!--        <el-table-column prop="teacherUserId" label="教师用户ID"></el-table-column>-->
        <el-table-column prop="teacherName" label="教师名称"></el-table-column>
<!--        <el-table-column prop="prerequisites" label="先修课程"></el-table-column>-->
<!--        <el-table-column prop="referenceInfo" label="参考信息"></el-table-column>-->
        <el-table-column prop="coursePublishYear" label="课程发布年份"></el-table-column>
        <el-table-column sortable prop="createTime" label="创建时间"></el-table-column>
        <el-table-column sortable prop="lastUpdated" label="最后更新时间"></el-table-column>
<!--        <el-table-column prop="coursesPictureFileId" label="课程图片文件ID"></el-table-column>-->



        <el-table-column fixed="right" label="操作" width="200">
          <template slot-scope="scope">
            <div style="text-align: center">
            <el-button v-show="userRole === 'Manager' && scope.row.publishedStatus === 'REVIEWING'" @click="ReviewCoursePublish(scope.row,'PUBLISHED')" type="text">允许发布</el-button>
            <el-button v-show="userRole === 'Manager' && scope.row.publishedStatus === 'REVIEWING'" @click="ReviewCoursePublish(scope.row,'NOT_PASS')" type="text">不允许发布</el-button>
            <el-button v-show="userRole === 'Manager' && scope.row.publishedStatus === 'PUBLISHED'" @click="ReviewCoursePublish(scope.row,'OFFSHELVE')" type="text">下架课程</el-button>
            <el-button v-show="userRole === 'Manager' && scope.row.publishedStatus === 'OFFSHELVE' " @click="ReviewCoursePublish(scope.row,'PUBLISHED')" type="text">上架课程</el-button>



            <el-button @click="Export(scope.row)" type="text" class="purple-text-button">下载课程包</el-button>
            <el-button v-show="userRole !== 'Teacher' || (userRole === 'Teacher' && activeTab !== 'createdCourses')" @click="viewCourse(scope.row)" type="text">查看课程</el-button>
            <el-button v-show="userRole === 'Teacher' && activeTab === 'createdCourses' && scope.row.publishedStatus !== 'PUBLISHED'" @click="editCourse(scope.row)" type="text">修改基本信息</el-button>
          <!--未来需要将教师能否修改的权限转移到课程详情编辑里，发布以后只能修改公告和FAQ不能修改其它信息-->  <el-button v-show="userRole === 'Teacher' && activeTab === 'createdCourses' && scope.row.publishedStatus !== 'REVIEWING'" @click="editCourseContent(scope.row)" type="text">编辑具体内容</el-button>
            <el-button v-show="userRole !== 'Learner' && (activeTab === 'createdCourses' || activeTab === 'managedCourses') && scope.row.isdeleted === false" @click="deleteCourse(scope.row,true)" type="text" class="red-text-button">删除课程</el-button>
            <el-button v-show="userRole === 'Manager' && scope.row.isdeleted === true" type="text" class ="green-text-button" @click="deleteCourse(scope.row,false)">恢复课程</el-button>
            </div>
          </template>
        </el-table-column>

      </el-table>

      <el-pagination
          background
          layout="total, sizes, prev, pager, next, jumper"
          :total="totalCourses"
          :page-size="pageSize"
          :current-page.sync="currentPage"
          :page-sizes="[10,20,30,40]"
          @size-change="handleSizeChange"
          @current-change="handlePageChange">
      </el-pagination>
    </div>
  </div>


</template>


<style scoped>
.custom-tab{

  padding: 10px 15px;
  border-radius: 8px;
  border-color: #42b983;
  background-color: #c3d4d8;
}
.custom-tab /deep/ .el-tabs__header{
  background-color: #dbdde4; /* Tab头部背景 */
  box-shadow: 0 9px 19px rgba(0, 0, 4, 0.1);
}

.el-collapse-item {
  margin-top: 20px;
  margin-bottom: 20px; /* 间距 */
  border-radius: 8px; /* 圆角 */
  border: 1px solid #f8f4f4;
  overflow: hidden;
  align-items: center ;
}

/deep/ .el-collapse-item__header {
  background-color: #acbfb7;
  font-size: 18px;
  font-weight: bold;
}

/deep/ .el-collapse-item__wrap {
  background-color: #d7d0df;
  color: white; /* 可根据需要调整文字颜色 */
}
.add-user-button {
  margin-right: 10px; /* 按钮间距 */
  border-radius: 5px; /* 按钮圆角 */
  margin-left: 20px;
  margin-top:10px;
}
.course-management {
  padding: 20px;
  background-color: #cecfe1;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}
.allexport_button {
  margin-right: 10px;
  border-radius: 5px;
}
.el-tooltip .el-button {
  margin-right: 10px;
}
.el-table{
  margin-top:20px;
  margin-bottom: 20px;
}
.el-form-item {
  margin-top: 25px;
  margin-bottom: 20px;
  margin-left:40px;
  margin-right: 30px;/* 表单项间距 */
}
.el_input_50{
  width: 70%;
}
.red-text-button {
  color: #ff8800; /* 设置字体颜色为红色 */
}

.purple-text-button {
  color: #7d6088; /* 设置字体颜色为红色 */
}
.green-text-button {
  color: #45a655; /* 设置字体颜色为绿色 */
}


</style>

<script>
import CourseCard from "@/components/CourseCard.vue";
import request from "@/utils/request";
import E from 'wangeditor'


let editor
function initWangEditor(content){
  setTimeout(()=>{
    if(!editor){
      editor = new E("#editor")
      editor.config.placeholder = '请输入内容'
      editor.config.uploadFileName = 'file'
      //editor.config.uploadImgServer
      editor.create()
    }
    editor.txt.html(content)
  },0)
}


export default {
  name: "CoursesView.vue",
  components: { CourseCard },

  created() {



    this.load()

  },
  computed: {
    canBatchDelete(){
      return this.selectedRows.length >= 2;
    },
    canBatchExport(){
      return this.selectedRows.length >= 1;
    },

    filteredTableData() {

      // // 如果用户不是管理员，过滤掉已删除的行
      // if (this.userRole !== 'Manager') {
      //   return this.tableData.filter(row => row.isdeleted !== true);
      // }

      // 返回转换后的数据
      return this.tableData;
    }
  },

  data() {
    return {
      user: [],
      userRole: '',
      currentOffset: 0,
      totalCourses: 0,
      currentPage: 1,
      pageSize: 10,
      subject_categories:{},
      previousStatus:'',
      formLabelWidth: "120",
      cascaderOptions:{},
      activeTab:'',
      viewMode:'list',
      to_update:false,
      tableData: [],
      selectedRows:[],
      activeCollapse: ['2'],

      courseSearchRequest: {
        userId:0,
        name: '',
        userCategory:'',
        betweenNC: true,
        category: '',
        betweenCV: true,
        versionNumber:0,
        betweenVC: true,
        coursecode:'',
        betweenCP: true,
        publishstatus:'',
        offset:0,
        pagesize: 10,
        onlyCollected: false,
        onlyLiked: false,
        onlyCreated: false,
        onlyRated: false,
        onlyCommented: false,
        onlyViewed: false,
        hasBehaviorFilter: true,
      },
      dialogFormVisible:false,
      course_form:{
        courseName:'',
        courseCode:'',
        teacherName:'',
        versionNumber:1,
        publishedStatus:'NOT_PUBLISHED',
        teacherUserId:'',
        subjectCategoryId:'',

      },

      rules:{

        searchRequestRules: {
          name: [
            { required: false, message: '课程名称不能为空', trigger: 'blur' },
            { max: 100, message: '课程名称不能超过100个字', trigger: 'blur' },
          ],
          coursecode: [
            { required: false, message: '课程代码不能为空', trigger: 'blur' },
            { max: 40, message: '课程代码不能超过40个字', trigger: 'blur' },
          ],
          versionNumber: [
            { required: false, message: '版本号不能为空', trigger: 'change' },
            {
              type: 'number',
              message: '版本号必须是数字',
              transform(value) {
                return Number(value);
              },
              trigger: 'blur',
            },
            {
              validator(rule, value, callback) {
                const number = Number(value);
                if (number < 0 || number > 1000) {
                  callback(new Error('版本号必须是0到1000的整数,0表示不搜索版本号'));
                } else {
                  callback();
                }
              },
              trigger: 'blur',
            },
          ],
        },
      }
    }
  },
  methods: {
    resetSearchRequest(){
      this.courseSearchRequest = {
        userId: this.user.id,
        name: '',
        userCategory: this.user.usercategory,
        betweenNC: true,
        category: '',
        betweenCV: true,
        versionNumber:0,
        betweenVC: true,
        coursecode:'',
        betweenCP: true,
        publishstatus:'',
        offset:0,
        pagesize: 10,
        onlyCollected: false,
        onlyLiked: false,
        onlyCreated: false,
        onlyRated: false,
        onlyCommented: false,
        onlyViewed: false,
        hasBehaviorFilter: true,
      }
    },
    //转换分类ID为具体路径
    formatCategoryPath(id) {
      // 调用 findCategoryPath 函数来获取分类路径
      const categoryPath = this.findCategoryPath(this.cascaderOptions, id);
      return categoryPath;
    },
    //表格转换发布状态为不同颜色
    getStatusType(status) {
      switch (status) {
        case 'PUBLISHED':
          return 'success'; // 已发布
        case 'NOT_PUBLISHED':
          return 'info'; // 未发布
        case 'REVIEWING':
          return 'warning'; // 审核中
        case 'NOT_PASS':
          return 'danger'; // 未通过
        case 'OFFSHELVE':
          return 'danger'; // 已下架，如果没有特定的颜色，可以返回空字符串
        default:
          return ''; // 默认颜色
      }
    },

    //表格转换发布状态为具体名称
    getStatusText(status) {
      const statusMap = {
        'PUBLISHED': '已发布',
        'NOT_PUBLISHED': '未发布',
        'REVIEWING': '审核中',
        'NOT_PASS': '未通过',
        'OFFSHELVE': '已下架'
      };
      return statusMap[status] || '未知状态';
    },
    resetCourseForm(){
      this.course_form = {
        courseName:'',
        courseCode:'',
        teacherName:'',
        versionNumber:1,
        publishedStatus:'NOT_PUBLISHED',
        teacherUserId:'',
        subjectCategoryId:'',

      }
    },
    handleSelectionChange(selection){
      this.selectedRows = selection;
    },
    findCategoryPath(categories, categoryId, path = []) {
      for (const category of categories) {
        //console.log(categories,categoryId,path);
        if (category.value === categoryId) {
          return path.concat(category.label).join('/');
        }
        if (category.children) {
          const foundPath = this.findCategoryPath(category.children, categoryId, path.concat(category.label));
          if (foundPath) {
            return foundPath;
          }
        }
      }
      return null;
    },
    handleTabClick(tab,event){
      console.log("当前活跃的tab",tab.name)
      this.activeTab = tab.name;
      this.courseSearchRequest.hasBehaviorFilter = true;
      this.courseSearchRequest.onlyCreated = false;
      this.courseSearchRequest.onlyCommented = false;
      this.courseSearchRequest.onlyLiked = false;
      this.courseSearchRequest.onlyRated = false;
      this.courseSearchRequest.onlyCollected = false;
      this.courseSearchRequest.onlyViewed = false;
      if(this.activeTab === "managedCourses"){
        this.courseSearchRequest.hasBehaviorFilter = false;
      }
      if(this.activeTab === "createdCourses"){
        this.courseSearchRequest.onlyCreated = true;
      }
      if(this.activeTab === "likedCourses"){
        this.courseSearchRequest.onlyLiked = true;
      }
      if(this.activeTab === "collectedCourses"){
        this.courseSearchRequest.onlyCollected = true;
      }
      if(this.activeTab === "ratedCourses"){
        this.courseSearchRequest.onlyRated = true;
      }
      if(this.activeTab === "viewedCourses"){
        this.courseSearchRequest.onlyViewed = true;
      }

      this.searchRequest();
      console.log("当前活跃的tab",tab.name)
    },
    transformData(data) {
      return data.map(item => {
        return {
          value: item.data.subjectCategoryId, // 使用 id 作为唯一标识符
          label: item.data.categoryName,
          children: item.children && item.children.length > 0 ? this.transformData(item.children) : null // 递归转换子级
        };
      });
    },

    load() {
      this.user = localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{}
      console.log(this.user);
      this.courseSearchRequest.userCategory = this.user.usercategory;
      this.courseSearchRequest.userId = this.user.id;

      request.get("subject-categories/tree").then(res => {
        if(res.code === "0"){
          //console.log(res.data);
          this.subject_categories = res.data
          console.log(this.subject_categories);
          this.cascaderOptions = this.transformData(this.subject_categories);
          this.currentOffset = 0;
          this.courseSearchRequest.offset = 0;
          //this.searchRequest("")

        }
      })
      if(this.user.usercategory === "Manager"){
        this.activeTab = "managedCourses"
      }
      if(this.user.usercategory === "Teacher"){
        this.activeTab = "createdCourses"
      }
      if(this.user.usercategory === "Learner"){
        this.activeTab = "collectedCourses"
      }


    },

    getRowKeys(row){
      return row.id;
    },
    //signal参数用于实现是否重新查询，还是在当前页面查询
    searchRequest(signal){

      //console.log(this.courseSearchRequest.category);
      this.$refs.courseSearchRequest.validate((valid) => {
        if(valid){
          console.log("路径显示")
         // console.log(this.cascaderOptions)
          if(Array.isArray(this.courseSearchRequest.category)){
            this.courseSearchRequest.category = this.courseSearchRequest.category.slice(-1)[0];
          }
          console.log("查询的request")
          console.log(this.courseSearchRequest)
          //如果搜索要求是要重新查询，那么重置下标
          if(signal==="RESET"){
            this.currentPage = 1;
            this.currentOffset = 0;
            this.courseSearchRequest.offset = 0;
          }

          request.post("/course_version/search",this.courseSearchRequest,{
            headers: {
              'Content-Type': 'application/json'
            }}).then(res => {
            if (res.code === '0') {

              this.userRole = this.user.usercategory
              console.log("用户类型",this.courseSearchRequest.userCategory)
              console.log("结果:",res)
              this.totalCourses = res.pageTotal;
              console.log("",this.totalCourses)
              this.tableData = res.data;

              console.log(this.tableData);

            } else {
              console.log("请求/course_version/search出错");
            }
          })
        }
        else {
          this.$message.error("查询输入不合法")
        }
      })

    },

    add(){
      this.resetCourseForm();
      this.dialogFormVisible = true;
      this.to_update = false;
    },
    async ReviewCoursePublish(row,statusName){
      //console.log("开始审核")
      //console.log(row,statusName)

      //临时变量，用于之后判断要不要复制课程到新的版本中
      this.previousStatus = row.publishedStatus;
      row.publishedStatus = statusName;
      let messages = '';
      if(statusName === "PUBLISHED"){
        messages = `课程${row.courseName}第${row.versionNumber}版发布成功`
      }
      if(statusName === "NOT_PASS"){
        messages = `成功拒绝课程${row.courseName}第${row.versionNumber}版发布`
      }
      if(statusName === "OFFSHELVE"){
        messages = `成功下架课程${row.courseName}第${row.versionNumber}版`
      }
      const res = await request.post("course_version/update", row);
      if (res.code === '0') {
        //console.log("到内层了")
        this.$message({
          message: messages,
          type: 'success'
      })

      } else {
        this.$message.error("操作失败");
      }
      //如果要求课程发布，且之前不是OFFSHELVE,则进一步开始复制过程
      // console.log("同意发布:",statusName,"之前状态",this.previousStatus,"row",ro)
      //如果要求课程发布，且之前不是OFFSHELVE,则进一步开始复制过程
      if(statusName === "PUBLISHED" && this.previousStatus !== "OFFSHELVE"){
        request.get(`course_version/copy_to_newVersion/${row.courseVersionId}`).then(res1 => {
          if (res1.code === '0') {
            //console.log("到内层了")
            this.$message({
              message: "fork新课程版本成功",
              type: 'success'
            })
            this.previousStatus = statusName;
          } else {
            this.$message.error("操作失败");
          }
        })
      }

    },
    editCourse(row){
      console.log("要修改的名称");
      console.log(row.courseName);
      this.course_form.courseName = row.courseName;
      this.course_form.subjectCategoryId = row.subjectCategoryId;
      this.course_form.courseCode = row.courseCode;
      this.course_form.versionNumber = row.versionNumber;
      this.dialogFormVisible = true;
      this.to_update = true;

    },
    submit() {

      this.$refs.course_form.validate((valid) => {
        if (valid) {
          console.log("合法的添加或更新课程的输入")
          console.log("课程form",this.course_form)
          console.log("submit时的subjectCategoryId",this.course_form.subjectCategoryId )
          //取出学科分类中最后一个ID，这才是当前学科分类的真正ID，其它的是这个ID的父ID
          if(Array.isArray(this.course_form.subjectCategoryId )) {
            this.course_form.subjectCategoryId = this.course_form.subjectCategoryId.slice(-1)[0];
          }
          let file_path = "/course_version/add_course";
          let success_message = "课程添加成功";

          if (this.to_update === true) {
            file_path = "/course_version/update";
            success_message = "课程更新成功";
            this.to_update = false;
          }
          else{
            this.course_form.teacherUserId = this.user.id;
            this.course_form.teacherName = this.user.name;
          }

          //
          // console.log(row);


          request.post(file_path, this.course_form).then(res => {
            if (res.code === '0') {
              //console.log("到内层了")
              this.$message({
                message: success_message,
                type: 'success'
              })
              this.dialogFormVisible = false;
              this.searchRequest("RESET");
            } else {
              this.$message.error("返回错误值");
            }
            this.resetCourseForm();
          })

        } else {
          this.$message.error("输入不合法")
        }
      })
    },


    deleteCourse(row,to_delete){
      if(this.user.usercategory === "Teacher" && row.publishedStatus !== "NOT_PUBLISHED"){
        this.$message.error("教师只能删除未发布的课程")
        this.$message.error("教师只能删除未发布的课程")
        return;
      }

      row.isdeleted = to_delete ? true : false
      row.publishedStatus = "OFFSHLVE"
      //console.log(this.courseSearchRequest.category);
      //console.log(row);
      request.post("/course_version/update",row).then(res => {
        if (res.code === '0') {
          this.$message({
            message:"操作成功",
            type:'success'
          })
        }

            //console.log("我这儿设置了")
          //console.log(res.data);
         else {
          this.$message({
            message:"操作失败",
            type:'error'
          })
        }
        this.searchRequest();
      });


    },
    //批量删除
    handleBatchDelete() {
      if(this.totalCourses <= 1){
        return;
      }
      //console.log("选中的课程:",this.selectedRows)
      request.put("/course_version/batch_delete",this.selectedRows).then(res => {
        if (res.code === '0') {
          console.log("到批量删除课程语句")
          this.$message({
            message: "成功批量删除相关课程",
            type: 'success'
          });


        } else {
          this.$message.error(res.data || "未成功删除");
        }
        this.searchRequest("RESET")
      });

    },
    newWindow(){
      const {href} = this.$router.resolve({
        path:'/courses'
      });
      window.open(href,'_blank');

    },
    viewCourse(row){
      console.log(row.publishedStatus)
      this.setCourseToLocalStorage(row)
      //console.log(localStorage);
      const {href} = this.$router.resolve({
        name: "courseEdit",
        params:{ courseId: row.courseVersionId},
      });

      //console.log(localStorage)
      window.open(href,'_blank');
    },
    editCourseContent(row){
      console.log(row.publishedStatus)
      this.setCourseToLocalStorage(row)
      //console.log(localStorage);
      const {href} = this.$router.resolve({
        name: "courseEdit",
        params:{ courseId: row.courseVersionId},
      });

      //console.log(localStorage)
      window.open(href,'_blank');
    },

    setCourseToLocalStorage(row){
      // 尝试从本地存储获取现有的 courseInfo 对象
      const courseInfo = JSON.parse(localStorage.getItem('courseInfo')) || {};
      // 更新数据
      courseInfo[row.courseVersionId] = row;
      // 然后将更新后的 courseInfo 对象保存回本地存储
      localStorage.setItem('courseInfo', JSON.stringify(courseInfo));


    },


    //页面大小改变后，重置回第一页
    handleSizeChange(size) {
      this.currentPage = 1;
      this.pageSize = size;
      this.courseSearchRequest.pagesize = size;
      this.currentOffset = 0;
      this.courseSearchRequest.offset = 0;
      this.resetCourseForm();
      this.searchRequest("");
      console.log("页面大小改变",size);
    },
    //页码跳转后，做一些计算然后重新搜索
    handlePageChange(page) {
      this.currentPage = page;
      this.currentOffset = (this.currentPage - 1) * this.pageSize;
      this.courseSearchRequest.offset = this.currentOffset;
      this.resetCourseForm();
      this.searchRequest("");
      console.log('页码改变', page);
    },
    Export(row){
      console.log(row)
      //console.log("选中的课程:",this.selectedRows)
      request.get(`/course_version/courseExport`,{
        params: { courseVersionId: row.courseVersionId, includeExcel: 1 },
        responseType: 'blob'
      }).then(res => {
        const url = window.URL.createObjectURL(new Blob([res.data], { type: 'application/zip' }));
        const link = document.createElement('a');
        link.href = url;
        link.setAttribute('download', '课程导出包.zip');
        document.body.appendChild(link);
        link.click();
        link.remove();

        this.$message.success("成功下载课程包");
      }).catch(err => {
        this.$message.error("下载失败：" + err.message);
      });

    },


  }
}
</script>
