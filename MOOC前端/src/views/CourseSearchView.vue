<template>
  <el-container class="main-layout">


    <!-- 主内容区域 -->
    <el-container>
      <el-header class="main-header">
        <div class="logo" @click="goHome">
          <img src="/moocIcon.png"  class="logo-img"/>
          <span class="logo-text">广知MOOC</span>
        </div>
        <div>
          <el-input
              v-model="courseHomePageRequest.searchName"
              placeholder="搜索课程"
              class="search-bar"
              clearable
          >
            <!--          <template #prefix>-->
            <!--            <i class="el-icon-search"></i>-->
            <!--          </template>-->
          </el-input>
          <el-button icon="el-icon-search" round @click="searchRequest('RESET')">查询</el-button>

        </div>

        <div class="user-name">
          <el-dropdown trigger="click" @command="handleUserMenuCommand">
            <span class="user-name-text">{{this.user.username}}</span>
            <el-dropdown-menu>
              <el-dropdown-item command="profile">个人中心</el-dropdown-item>
              <el-dropdown-item command="logout">退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
        </div>
      </el-header>

      <el-main>
        <div class="center-box">
          <!-- 筛选表单 -->
          <div class="section filter-section">
            <el-form :inline="true" class="filter-form" :rules="searchRequestRules" ref="courseHomePageRequest" :model="courseHomePageRequest" >
              <el-form-item label="分类">
                <el-cascader :options ="this.cascaderOptions" v-model="courseHomePageRequest.category" placeholder="选择分类">

                </el-cascader>
              </el-form-item>
              <el-form-item label="版本号">
                <el-input
                  v-model="courseHomePageRequest.versionNumber"
                >

                </el-input>
              </el-form-item>

              <el-form-item label="排序">
                <el-select v-model="courseHomePageRequest.sortCode" placeholder="选择排序">
                  <el-option label="无" value="NO_SORT"></el-option>
                  <el-option label="最新发布" value="NEWEST"></el-option>
                  <el-option label="最受欢迎" value="MOST_POPULAR"></el-option>
                  <el-option label="最多收藏" value="MOST_COLLECTED"></el-option>
                  <el-option label="最多点赞" value="LIKE_MOST"></el-option>
                  <el-option label="评分最高" value="HIGHEST_SCORE"></el-option>
                </el-select>
              </el-form-item>

              <el-form-item>
                <el-button type="primary" @click="searchRequest('RESET')">应用筛选</el-button>
                <el-button @click="resetCourseHomepageRequest">重置过滤和查询框</el-button>
              </el-form-item>
            </el-form>
            <!-- 分隔线 -->
            <div class="section-divider"></div>
          </div>



          <!-- 课程列表 -->
          <div class="section"> <!-- 空状态或课程列表 -->
            <el-empty v-if="!result.length" description="未找到相关课程">
            </el-empty>
            <el-row :gutter="20" class="course-list">
              <el-col :span="6" v-for="course in result" :key="course.id">
                <div
                    class="course-card"
                    @click="goToCourseDetail(course.id)"
                >
                  <!-- 顶部区域：标题 -->
                  <div class="card-title" :style="{ background: getCourseColor(course.id) }">
                    <span :style="getTitleStyle(course.courseName)">
                      {{ course.courseName }}<br>【第{{course.versionNumber}}版】
                    </span>
                  </div>

                  <!-- 内容区域 -->
                  <div class="card-content">
                    <div class="rating-row">
                      <el-rate
                          :value="course.rateScore"
                          disabled
                          show-score
                          score-template="{value}"
                      />
                      <span class="count-text">（{{ course.rateNumber }} 人评分）</span>
                    </div>


                    <div class="stat-row">
                      <span>🌐 {{ course.viewNumber }} 人看过</span>
                      <span style="color: rgba(212,121,30,0.89)">❤️ {{ course.likeNumber }}</span>
                      <span style="color: #4e88af">📚 {{ course.collectNumber }}</span>

                    </div>

                    <div class="teacher-row">
                      授课教师：<strong>{{ course.teacherName }}</strong>

                    </div>
                  </div>
                </div>
              </el-col>
            </el-row>

          </div>

          <div>
            <!-- 分隔线 -->
            <div class="section-divider"></div>
            <!-- 分页 -->
            <div class="section pagination-section">


              <!-- 分页控件 -->
              <el-pagination
                  background
                  layout="total, sizes, prev, pager, next, jumper"
                  :total="totalCourses"
                  :page-size="pageSize"
                  :current-page.sync="currentPage"
                  :page-sizes="[1,10,20,40,80]"
                  @size-change="handleSizeChange"
                  @current-change="handlePageChange">
              </el-pagination>
            </div>

          </div>
        </div>


      </el-main>
    </el-container>
  </el-container>
</template>

<script>
import request from "@/utils/request";

export default {
  name:"courseSearch",
  created(){
    this.load()
  },
  // mounted() {
  //
  // },
  data() {
    return {
      user:localStorage.getItem("user")?JSON.parse(localStorage.getItem("user")):{},
      currentOffset: 0,
      totalCourses: 0,
      currentPage: 1,
      bgGradient: '',
      pageSize: 10,
      cascaderOptions:{},
      searchQuery: '',
      selectedCategory: '',
      selectedLanguage: '',
      publishYear: null,
      sortOption: 'newest',
      courseResults:{
        id:0,
        courseName:'',
        likeNumber: 0,
        collectNumber: 0,
        rateNumber: 0,//多少人评分
        rateScore: 0,
        teacherName:'',
        versionNumber:0,
        commentNumber:0,
        viewNumber:0,
      },
      result:{

      },
      courseHomePageRequest: {
        searchName: '',
        category: 0,
        versionNumber:0,
        offset:0,
        pagesize: 10,
        sortCode:"NO_SORT"
      },
      hasSearched: false,
      categories: ['编程', '设计', '市场营销', '语言学习'],
      languages: ['中文', '英文', '日文', '法文'],
      courses: [],
      filteredCourses: [],

      searchRequestRules: {
        versionNumber: [
          {
            type: 'number',
            message: '版本号必须是数字',
            transform(value) {
              if (value === '' || value === null || value === undefined) {
                return NaN; // 为空时转NaN，后续判断用validator做
              }
              return Number(value);
            },
            trigger: 'blur',
          },
          {
            validator(rule, value, callback) {
              if (value === '' || value === null || value === undefined) {
                // 允许空白，直接通过
                callback();
                return;
              }
              const number = Number(value);
              if (Number.isNaN(number)) {
                callback(new Error('版本号必须是数字'));
              } else if (number < 1 || number > 1000 || !Number.isInteger(number)) {
                callback(new Error('版本号必须是1到1000的整数'));
              } else {
                callback();
              }
            },
            trigger: 'blur',
          },
        ],
      }
    };
  },
  watch: {
    '$route.query.q': {
      immediate: true,
      handler(newQuery) {
        if (newQuery) {
          this.performSearch(newQuery);
        }
      }
    }
  },

  methods: {
    load(){


      request.get("subject-categories/tree").then(res => {
        if(res.code === "0"){
          //console.log(res.data);
          this.subject_categories = res.data
          //console.log(this.subject_categories);
          this.cascaderOptions = this.transformData(this.subject_categories);
          this.searchRequest("")


        }
      })
    },
    getTitleStyle(title) {
      const length = title.length;
      let fontSize = 24;
      if (length >= 12) fontSize = 20;
      if (length >= 20) fontSize = 16;
      return {
        fontSize: fontSize + "px",
      };
    },
    getCourseColor(courseId) {
      const key = `course-color-${courseId}`;
      let color = localStorage.getItem(key);
      if (!color) {
        color = this.randomSoftBrightGradient();
        localStorage.setItem(key, color);
      }
      return color;
    },
    randomSoftBrightColor() {
      const channel = () => Math.floor(160 + Math.random() * 60);
      return `rgb(${channel()}, ${channel()}, ${channel()})`;
    },
    randomSoftBrightGradient() {
      return `linear-gradient(135deg, ${this.randomSoftBrightColor()}, ${this.randomSoftBrightColor()})`;
    },
    //从学科分类中提取前端cascader要展示的数据
    transformData(data) {
      return data.map(item => {
        return {
          value: item.data.subjectCategoryId, // 使用 id 作为唯一标识符
          label: item.data.categoryName,
          children: item.children && item.children.length > 0 ? this.transformData(item.children) : null // 递归转换子级
        };
      });
    },

    goHome(){
      this.$router.push("/homepage");
    },
    //这一搜索用于从主页来的从路径的搜索，而不是在页面里的搜索
    performSearch(query) {
      // 执行搜索逻辑，比如发请求
      //console.log("搜索关键词：", query);
      this.courseHomePageRequest.searchName = query;
      this.searchRequest("RESET")

    },
    resetCourseHomepageRequest(){
      this.courseHomePageRequest =  {
        searchName: '',
        category: 0,
        versionNumber:0,
        offset:0,
        pagesize: 10,
        sortCode:"NO_SORT"
      }
    },
    searchRequest(signal) {
      //console.log(this.courseHomePageRequest)
      this.$refs.courseHomePageRequest.validate((valid) => {
        if(valid) {
          if (Array.isArray(this.courseHomePageRequest.category)) {
            this.courseHomePageRequest.category = this.courseHomePageRequest.category.slice(-1)[0];
            //console.log(this.courseHomePageRequest.category);
          }
          //this.handlePageChange();
          //如果搜索要求是要重新查询，那么重置下标
          if(signal==="RESET"){
            this.currentPage = 1;
            this.currentOffset = 0;
            this.courseHomePageRequest.offset = 0;

          }
          console.log("搜索前的courseHomePageRequest",this.courseHomePageRequest);
          request.post("/course_version/search_in_main_page", this.courseHomePageRequest, {
            headers: {
              'Content-Type': 'application/json'
            }
          }).then(res => {
            if (res.code === '0') {
              this.totalCourses = res.pageTotal;
              console.log(res.pageTotal,res.data);
              this.result = res.data;

            } else {
              console.log("返回结果出错");
            }
          })
        }});

    },
    handleUserMenuCommand(command) {
      if (command === "profile") {
        window.open("/home","_blank");
      } else if (command === "logout") {
        // Logic to handle logout
        //console.log("成功退出登录");
        localStorage.removeItem("user");
        this.$router.push("login");
      }
    },

    //页面大小改变后，重置回第一页
    handleSizeChange(size) {
      this.currentPage = 1;
      this.pageSize = size;
      this.courseHomePageRequest.pagesize = size;
      this.currentOffset = 0;
      this.courseHomePageRequest.offset = 0;
      this.searchRequest("");
      //console.log("页面大小改变",size);
    },
    //页码跳转后，做一些计算然后重新搜索
    handlePageChange(page) {
      this.currentPage = page;
      this.currentOffset = (this.currentPage - 1) * this.pageSize;
      this.courseHomePageRequest.offset = this.currentOffset;
      // this.resetCourseForm();
      this.searchRequest("");

      //console.log('页码改变', page,'courseHomePageRequestOffset',this.currentOffset);

    },
    // resetFilters() {
    //   this.searchQuery = '';
    //   this.selectedCategory = '';
    //   this.selectedLanguage = '';
    //   this.publishYear = null;
    //   this.sortOption = 'newest';
    //   this.hasSearched = false;
    //   this.filteredCourses = [];
    // },
    // changePage(page) {
    //   this.currentPage = page;
    //   this.filterCourses();
    // },
    goToCourseDetail(id) {
      request.get(`course_version/getCourseById/${id}`).then(res => {
        if(res.code === '0'){
          //console.log("返回的数据")
          //console.log(res.data)
          // 尝试从本地存储获取现有的 courseInfo 对象
          const courseInfo = JSON.parse(localStorage.getItem('courseInfo')) || {};
          // 更新数据
          courseInfo[id] = res.data;
          // 然后将更新后的 courseInfo 对象保存回本地存储
          localStorage.setItem('courseInfo', JSON.stringify(courseInfo));

          const {href} = this.$router.resolve({
            name: "courseEdit",
            params:{ courseId: id},
          });

          //console.log(localStorage)
          window.open(href,'_blank');
        }
      })


    },
  },
};
</script>

<style scoped>
.main-layout {
  height: 97vh;
}

.center-box {
  display: flex;
  flex-direction: column; /* 垂直排列子元素 */

  padding: 20px;
  gap: 20px; /* 子元素之间间距 */

  background: linear-gradient(to right, rgba(247, 248, 218, 0.62), rgba(241, 237, 214, 0.65));
  border-radius: 18px;
  box-shadow: 0 5px 17px rgb(158, 126, 221);
  backdrop-filter: blur(10px);
}

/* 每一大块区域 */
.section {
  padding: 10px 0;
}

/* 分隔线 */
.section-divider {
  height: 4px;
  background-color: rgba(125, 100, 162, 0.3);

}

/* 分页居中 */
.pagination-section {
  display: flex;
  justify-content: center;
}
.sidebar .el-menu-item {
  display: flex;
  justify-content: center;
}
.main-header {
  padding: 20px;
  background-color: #a1b2e8;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.logo-img {
  height: 40px;
  width: 40px;
  margin-right: 10px;
  border-radius: 8px;
  box-shadow: 0 0 6px rgba(0, 0, 0, 0.2);
  object-fit: cover;
}

.logo-text {
  font-size: 22px;
  font-weight: bold;
  color: #ffffff;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.3);
  font-family: "Segoe UI", "Microsoft YaHei", sans-serif;
}

.user-name {
  display: flex;
  align-items: center;
  position: relative;
}

.user-name-text {
  margin-right: 5px;
  font-family:"KaiTi",serif;
  font-size: 26px;
  color: #252222;
  cursor: pointer;
}
.search-bar {
  width: 300px;
  margin-right: 30px;
}
.filter-form {
  margin: 20px 0;
}

.course-list {
  padding: 20px;
  margin-top: 20px;
  border-radius: 12px;
  min-height: 300px; /* 防止空列表时高度塌陷 */
}
.course-card {
  width: 300px;
  height: 200px;
  border-radius: 16px;
  overflow: hidden;
  margin-bottom: 40px;
  background-color: rgba(230, 224, 206, 0.91);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.06);
  cursor: pointer;
  display: flex;
  flex-direction: column;
  transition: transform 0.3s ease, box-shadow 0.3s ease;
}
.course-card:hover {
  transform: scale(1.03);
  box-shadow: 0 8px 20px rgba(0, 0, 0, 0.12);
}

/* 顶部渐变标题  background: linear-gradient(135deg, #8ec5fc, #e0c3fc); */

.card-title {
  height: 66%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  padding: 0 10px;
  text-align: center;
  color: rgb(103, 95, 173);
  backdrop-filter: blur(6px);
  font-family: 'Segoe UI', 'Arial Rounded MT Bold', sans-serif;
}

.card-content {
  flex: 1;
  padding: 12px;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
  font-size: 14px;
  color: #333;
}

.rating-row {
  display: flex;
  align-items: center;
}
.count-text {
  margin-left: 8px;
  color: #999;
}

.stat-row {
  display: flex;
  justify-content: space-between;
  margin-top: 8px;
  color: #666;
}

.teacher-row {
  margin-top: 8px;
  color: #444;
}
</style>
