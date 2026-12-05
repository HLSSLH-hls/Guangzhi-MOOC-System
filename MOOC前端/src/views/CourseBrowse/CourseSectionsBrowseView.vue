<script>

import hljs from "highlight.js";
import 'highlight.js/styles/monokai-sublime.css';
import chapterIndexing from "@/components/chapterIndexing.vue";
import request from "@/utils/request";

export default {
  name: "CourseSectionBrowseView",
  components:{chapterIndexing},
  mounted() {
    this.load()
  },
  data() {

    return {
      courseName: '默认名称',
      chapters: [],
      appendix: '',
      testUrl:"file/courseware/pdf/1748089825301-（2016）From human attention to Computational Attention.pdf.pdf",
      coursewareTypes: [
        { label:"视频",value: 'VIDEO', requiresFile: true },
        { label:"音频",value: 'AUDIO', requiresFile: true },
        { label:"PPT演示",value: 'PPT', requiresFile: true },
        { label:"PDF",value: 'PDF', requiresFile: true },
        { label:"作业",value: 'Assignment', requiresFile: true },
        { label:"富文本",value: 'RichText', requiresFile: false},
        { label:"测验",value: 'Quiz', requiresFile: true},
        { label:"其它类型文件",value:'OTHER_FILE',requiresFile: true }
      ],
      allowedEditOrView: true,
      definedProp: {
        children: "children",
        label: "name"
      },
      material: {
        title: '',
        type: '',
        description: '',
        videoUrl: '',
        content: '',
        fileUrl: '',
        downloadUrl:'',
        fileName: '',
        head_str: ''
      },
      files_Info:{

      },
      progress: 30, // 当前学习进度
      isFavorited: false, // 是否已收藏

      currentChapterIndex: null
    };
  },
  computed: {


    coursewareIconMap() {
      return {
        VIDEO: "el-icon-video-camera",
        AUDIO: "el-icon-headset",
        PPT: "el-icon-s-marketing",
        PDF: "el-icon-tickets",
        Assignment: "el-icon-edit-outline",
        RichText: "el-icon-document",
        Quiz: "el-icon-s-order",
        OTHER_FILE: "el-icon-folder",
      };
    },
  },
  methods: {
    load(){
      console.log("this is", this);
      const courseId = this.$route.params.courseId;
      this.courseName = localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[courseId]["courseName"]:{}
      console.log("courseId is:",courseId);
      request.get(`course-section/tree/${courseId}`).then(res => {
        if(res.code === "0"){
          console.log(res.data);

          this.chapters = res.data;
          //console.log(this.$route.params.coursewareId)
          if(this.$route.params.coursewareId && this.$route.params.coursewareId >= 0){
            this.newModule = this.findModuleInChapters(this.$route.params.coursewareId)
            if(!this.newModule){

              this.allowedEditOrView = false;
              return
            }

            this.material.head_str = this.newModule.section_head_str;
            this.material.title = this.newModule.section_title_name;
            this.material.type = this.newModule.material_type;
            this.material.content = this.newModule.content;
            this.material.description = this.newModule.basic_info;
            this.material.fileName = this.newModule.file_name;

            switch (this.material.type) {
              case 'VIDEO':
                this.appendix = "courseware/video/";
                break;
              case 'AUDIO':
                this.appendix = "courseware/audio/";
                break;
              case 'PPT':
                this.appendix = "courseware/ppt/";
                break;
              case 'PDF':
                this.appendix = "courseware/pdf/";
                break;
              case 'Assignment':
                this.appendix = "courseware/assignment/";
                break;
              case 'Quiz':
                this.appendix = "courseware/quiz/";
                break;
              case 'OTHER_FILE':
                this.appendix = "courseware/other/";
                break;
              default:
                this.appendix = "courseware/";
            }


            request.get(`files/getInfo/${this.newModule.file_id}`).then(res=>{
              if(res.code === "0"){
                this.material.fileUrl = `http://localhost:8081/fileResources/${this.appendix+encodeURIComponent(this.extractFileName(res.data.filePath))}`;
                console.log(this.material.fileUrl)
              }
              console.log(res);
            })
          }
          else{
            this.allowedEditOrView = false;
          }

          this.chapters = res.data;

        }
      })
    },
    extractFileName(filePath) {
      // 找到最后一个"/"的位置
      const lastSlashIndex = filePath.lastIndexOf("/");
      if (lastSlashIndex !== -1) {
        // 提取最后一个"/"之后的字符
        return filePath.substring(lastSlashIndex + 1);
      } else {
        // 如果没有找到"/"，则返回原字符串
        return filePath;
      }
    },

    findModuleInChapters(request_id){
      // 递归遍历所有章节
      const search = (nodes) => {
        for (const node of nodes) {
          // console.log(node.data.courseware_id,request_id)
          // console.log("node_data")
          // console.log(node.data)
          // console.log((node.data && node.data.courseware_id === request_id))
          // 判断是否匹配
          if (node.data && node.data.courseware_id === parseInt(request_id)) {
            //console.log("match")
            return node.data;
          }
          // 递归子节点
          if (node.children && node.children.length > 0) {
            const found = search(node.children);
            if (found) return found;
          }
        }
        return null; // 没找到返回null
      };

      // 假设this.chapters是树的根节点数组
      return search(this.chapters);
    },
    getCoursewareIcon(type) {
      return this.coursewareIconMap[type] || "el-icon-document";
    },

    goBack() {
      window.close()
    },

    handleNodeClick(nodeData) {
      console.log(nodeData)
      let the_coursewareId = 0;
      //如果是课件，则允许点击并跳转
      if(nodeData.data.is_courseware === true){
        the_coursewareId = nodeData.data.courseware_id;
      }
      const route = this.$router.resolve({
        name: 'CourseSectionBrowse',
        params: {
          courseId: this.$route.params.courseId,
          coursewareId: the_coursewareId,
        }
      });
      window.location.href = route.href;


    },
    markComplete() {
      this.$message.success('课件已标记为完成！');
    },
    toggleFavorite() {
      this.isFavorited = !this.isFavorited;
      const message = this.isFavorited ? '已收藏课件！' : '已取消收藏！';
      this.$message.success(message);
    },
    getMaterialTypeLabel(type) {
      const types = {
        VIDEO: '视频',
        AUDIO: '音频',
        PDF: 'PDF 文件',
        PPT: 'PPT 文件',
        RichText: '富文本',
        Assignment: '作业',
        Quiz: '测验',
        OTHER_FILES: '其他',
      };
      return types[type] || '未知类型';
    },
    downloadFile(){
      const fileUrl = this.material.fileUrl; // 你的文件地址

      const a = document.createElement('a');
      a.href = fileUrl;
      a.download = ''; // 这个属性告诉浏览器是下载文件
      document.body.appendChild(a);
      a.click();
      document.body.removeChild(a);
    },
    findPreviousAndNextCoursewareId(chapters, targetCoursewareId){
      let previousId = null;
      let nextId = null;
      let foundTarget = false;
      // console.log("TargetID",targetCoursewareId)
      function traverse(chapter) {
        // console.log("Section")
        // console.log(chapter.data.section_head_name)
        if (chapter.data.is_courseware) {
          //console.log("找到的courseware_id",chapter.data.courseware_id)
          if (chapter.data.courseware_id === parseInt(targetCoursewareId)) {
            //console.log("找到目标节点",chapter.data.section_head_name)
            foundTarget = true;
          } else if (!foundTarget) {
            // 记录目标课件之前的上一个课件节点
            //console.log("找到前一个节点",chapter.data.section_head_name)
            previousId = chapter.data.courseware_id;
          } else {
            // 记录目标课件之后的下一个课件节点
            //console.log("找到后一个节点",chapter.data.section_head_name)
            nextId = chapter.data.courseware_id;
            return;
          }
        }

        if (chapter.children && chapter.children.length > 0) {
          for (let i = 0; i < chapter.children.length; i++) {
            const childChapter = chapter.children[i];
            traverse(childChapter);
            if (nextId) break; // 如果已经找到下一个节点，停止遍历
          }
        }
      }
      for(let j = 0; j < chapters.length;j++){
        traverse(chapters[j]); // 遍历所有章节
        if(nextId) break;
      }


      return {
        previous: previousId,
        next: nextId
      }
    },
    SkipToCourseware(signal){
      const { coursewareId, courseId } = this.$route.params;
      const result = this.findPreviousAndNextCoursewareId(this.chapters, coursewareId);
      console.log(result)
      const targetId = signal === "PREV" ? result?.previous : result?.next;


      if (targetId) {
        const route = this.$router.resolve({
          name: 'CourseSectionBrowse',
          params: {
            courseId,
            coursewareId: targetId,
          }
        });
        window.location.href = route.href;
      } else {
        const direction = signal === "PREV" ? "上一节课件" : "下一节课件";
        this.$message.warning(`未找到${direction}`);
      }



    },

    handleNodeDrop(draggingNode, dropNode, dropType, ev) {
      // 处理节点拖拽的逻辑
    }
  }
}
</script>


<template>
  <el-container>
    <!--对header的状态进行配置-->
    <el-header class="section_header">
      <el-button @click="goBack">返回课程章节页</el-button>
      <div class="header-content">
        <h1>{{ courseName }}</h1>
      </div>
    </el-header>
    <el-container>
<!--      #9693e1-->
      <el-aside  class="custom-aside">
        <!-- 使用el-tree来展示章节和内容 -->
        <el-tree  :data="chapters" :props="definedProp" ref="tree"
                 highlight-current
                 default-expand-all
                 @node-click="handleNodeClick"
                 node-key="id"
                 :expand-on-click-node="false"
        >
          <div class="custom-tree-node" slot-scope="{ node, data }"">

            <div v-if="data.data.is_courseware !== true">
              <span class="small-font bold-font artist-font">{{ data.data.section_head_name }}</span>
              <span class="small-font artist-font"> {{ data.data.section_title_name }}</span>
            </div>
            <!-- 动态显示课件 -->
            <div v-if="data.data.is_courseware === true">
              <span class="small-font bold-font artist-font">{{ data.data.section_head_name }} </span>
              <el-icon :class="getCoursewareIcon(data.data.material_type)"></el-icon>
              <el-tag size="small" v-for="type in coursewareTypes" v-if="type.value === data.data.material_type" :key="type.value">
                {{ type.label }}
              </el-tag>

              <el-label v-if="data.data.courseware_id !== parseInt($route.params.coursewareId)" class="small-font artist-font"> {{  data.data.section_title_name }}</el-label>
              <el-label v-if="data.data.courseware_id === parseInt($route.params.coursewareId)" class="small-font bold-font artist-font colored-font"> {{  data.data.section_title_name }}</el-label>

              <!--            <el-tag :type="data.data.is_complete ? 'success' : 'warning'">-->
              <!--              {{ data.data.is_complete ? '通过完整度校验' : '请编辑具体内容' }}-->
              <!--            </el-tag>-->
            </div>
          </div>
        </el-tree>
      </el-aside>

      <el-container style="margin-left: 300px; height: 89vh; overflow-y: auto;">
        <el-main>


          <div v-if="allowedEditOrView" class="course-detail-page">
            <!-- 标题栏 -->
            <div class="header-bar">
              <h2 class="title">{{ material.title }}</h2>
<!--              <div class="progress">上次浏览时间：{{ progress }}%</div>-->
            </div>

            <!-- 课件基本信息展示 -->
            <div class="section-box material-info">
              <h3>课件基本信息</h3>
              <p><strong>课件类型：</strong>{{ getMaterialTypeLabel(material.type) }}</p>
              <p><strong>课件描述：</strong>{{ material.description }}</p>
            </div>

            <!-- 内容展示区 -->
            <div v-if="material.type !== 'RichText'" class="section-box content-display">
              <h3>文件内容</h3>
              <span class="middle-arrange">文件名:{{material.fileName}}</span>
              <div v-if="material.type === 'VIDEO'" class="middle-arrange">
                <video controls :src="material.fileUrl" width="600"></video>
              </div>
              <div v-else-if="material.type === 'AUDIO'" class="middle-arrange">
                <audio controls :src="material.fileUrl"></audio>
              </div>

              <div v-else-if="['PDF'].includes(material.type)" class="middle-arrange">
<!--                <div>{{material.fileUrl}}</div>-->
                <iframe :src="material.fileUrl" width="100%" height="1000px"></iframe>

              </div>

              <div v-else>
                <p style="margin-bottom: 20px;">该文件类型不支持在线预览。</p>

              </div>
              <el-button type="primary" round style="margin-top: 40px" @click="downloadFile">下载文件</el-button>



            </div>

            <div v-else class="section-box_1 content-display">
              <h3 class="section-title">课件内容</h3>
              <div class="content-render" v-html="material.content"></div>

            </div>



<!--            &lt;!&ndash; 交互功能区 &ndash;&gt;-->
<!--            <div class="section-box interaction-bar">-->

<!--              <h3 style="margin-right:40px">交互栏</h3>-->
<!--              <el-button type="success" @click="markComplete">标记完成</el-button>-->
<!--              <el-button :type="isFavorited ? 'warning' : 'primary'" @click="toggleFavorite">-->
<!--                {{ isFavorited ? '取消收藏' : '收藏课件' }}-->
<!--              </el-button>-->
<!--            </div>-->

            <div class="footer-bar">
              <el-button @click="SkipToCourseware('PREV')">上一节</el-button>
              <el-button @click="SkipToCourseware('NEXT')">下一节</el-button>
              <!--            <h2>{{ material.title }}</h2>-->
            </div>
          </div>



          <div v-else>
            <el-empty description="请选择要浏览的课件"></el-empty>
          </div>


        </el-main>
      </el-container>

    </el-container>

  </el-container>
</template>


<style scoped>
.el-main {
  background: radial-gradient(circle at left, rgb(221, 226, 222), #c4e8c4);
  background-repeat: no-repeat;
}

.el-header {
  background-color:#d5d0ea;
  display: flex;
  align-items: center; /* 垂直居中 */
  justify-content: space-between; /* 分散对齐，这里可以根据需要调整 */
}

.header-content {
  flex-grow: 1;
  display: flex;
  justify-content: center;
}

.course-detail-page {
  font-family: 'Noto Serif SC', serif;
}

.header-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
.title{
  flex-grow: 1; text-align: center;
}
.progress{
  text-align: right;
}

.middle-arrange{
  display: flex;
  flex-direction: column; /* 垂直排列内容 */
  justify-content: center; /* 垂直居中 */
  align-items: center; /* 水平居中 */
  text-align: center; /* 文字居中 */
}
.section-box {

  border-radius: 18px;
  padding: 15px;
  margin-bottom: 20px;
  backdrop-filter: blur(10px);
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.8), rgba(230, 230, 250, 0.6));
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
}
.section-box_1 {

  border-radius: 18px;
  padding: 15px;
  margin-bottom: 20px;
  backdrop-filter: blur(10px);
  background: linear-gradient(135deg, rgba(241, 225, 246, 0.8), rgb(225, 232, 228));
  box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
}

.material-info p,
.content-display p {
  margin: 0;
  padding: 5px 0;

}

.rich-text {
  background: #fff;
  padding: 15px;
  border: 1px solid #ddd;
  border-radius: 8px;
}

.custom-aside {

  overflow-y: auto; /* 启用垂直滚动 */
  height: 100vh;
  position: fixed;
  box-sizing: border-box;
}

.interaction-bar {
  display: flex;
  gap: 10px;
  align-items: center;
}
.footer-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 20px;
  margin-top: 2px;
}

.small-font{
  font-size:16px;

}

/* 这里需要用到深度选择器，否则改变不了样式，
无论scoped是否存在都需要使用到深度选择器 */
/deep/ .el-tree-node {
  white-space: normal;
  outline: 0;
}

/deep/ .el-tree-node__content {
  text-align: left;
  align-items: start;
  margin: 1px;
  height: 100%;

}
.bold-font{
  font-weight:bold;
}
.artist-font{
  font-family: 'Playfair Display', serif;
}
.colored-font{
  color: #290b52;
  background-color: #94df9b;
}

</style>
