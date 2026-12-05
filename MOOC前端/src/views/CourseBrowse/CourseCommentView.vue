<script>
export default {
  name: "CourseCommentView",
  props: {
    targetType: { type: String, required: true },
    targetID: { type: Number, required: true },
  },
  data() {
    return {
      newComment: {
        content: '',
        parentId: null,
        isQuestion: false
      },
      replyTo: null,
      replyContent: '',
      comments: [
        {
          id: 1001,
          data: {
            "commentId": 1001,
            "content": "这节课讲得很好！",
            "parentCommentId":null,
            "createTime": "2025-06-17 10:11:22",
            "isQuestion": false,
            "userId": 12,
            "userName": "张三",
            "userAvatar": "https://example.com/avatar/12.png",
            "replyToUserId": null,
            "replyToUserName": null,
            "likeCount": 6,
            "likedByCurrentUser": false
          },
          children: [
            {
              "id": 1002,
              "data": {
                "commentId": 1002,
                "content": "谢谢支持~",
                "createTime": "2025-06-17 10:30:11",
                "parentCommentId": 1001,
                "isQuestion": false,
                "userId": 99,
                "userName": "李老师",
                "userAvatar": "https://example.com/avatar/99.png",
                "replyToUserId": 12,
                "replyToUserName": "张三",
                "likeCount": 2,
                "likedByCurrentUser": true
              },
              "children": []
            }
          ]
        }
      ],
    };
  },
  computed: {
    sortedComments() {
      return this.comments
          .filter(c => !c.parentCommentID)
          .sort((a, b) => b.likeCount - a.likeCount)
          .map(c => ({
            ...c,
            replies: this.comments.filter(r => r.parentCommentID === c.commentID),
          }));
    },
  },
  methods: {
    fetchComments() {
      // TODO: 替换为API请求
      this.comments = [];
    },
    formatTime(time) {
      return new Date(time).toLocaleString();
    },
    submitComment() {
      if (!this.newComment.content.trim()) return;
      // TODO: 替换为API提交逻辑
      this.comments.push({
        commentID: Date.now(),
        userID: 1,
        content: this.newComment.content,
        createTime: new Date(),
        parentCommentID: null,
        likes: 0,
        liked: false,
        isQuestion: this.newComment.isQuestion
      });
      this.newComment =  {
        content: '',
        parentId: null,
        isQuestion: false
      };
    },
    reply(commentID) {
      this.replyTo = commentID;

    },
    cancelReply() {
      this.replyTo = null;
      this.replyContent = '';
    },
    submitReply(parentID) {
      if (!this.replyContent.trim()) return;
      this.comments.push({
        commentID: Date.now(),
        userID: 1,
        content: this.replyContent,
        createTime: new Date(),
        parentCommentID: parentID,
        likes: 0,
        liked: false,
      });
      this.cancelReply();
    },
    likeComment(comment) {
      if (!comment.liked) {
        comment.likes ++;
        comment.liked = true;
        // TODO: 同步到后端
      }
    },
  },
  mounted() {
    this.fetchComments();
  }
}
</script>

<template>
  <div>

    <el-card class="comment-section">

      <div slot="header" class="clearfix" style="font-size:20px;font-weight: bold">
        <span>评论区</span>
      </div>
      <!-- 评论发布框 -->
      <div class="comment-input">
        <el-input
            type="textarea"
            v-model="newComment.content"
            :rows="3"
            placeholder="欢迎发表您的看法，如要提问老师，请勾选提问复选框..."

        ></el-input>

        <div class="comment-actions">
          <el-checkbox style="font-family: 'FangSong';" v-model="newComment.isQuestion">向课程创作者提问</el-checkbox>
          <el-button type="primary" size="mini" @click="submitComment">发表评论</el-button>
        </div>
      </div>

      <!-- 评论列表 -->
      <div class="comment-list">
        <div style="margin-top:40px;margin-bottom: 25px;font-size:20px;font-weight: bold">
          全部评论
        </div>
        <div class="comment-actions" style="margin-bottom: 20px">
          <el-switch
              v-model="filterQuestionOnly"
              active-text="只看提问"
              style="margin-bottom: 10px;"
          ></el-switch>
          <el-select  placeholder="选择排序">
            <el-option label="无" value="NO_SORT"></el-option>
            <el-option label="最新" value="NEWEST"></el-option>
            <el-option label="最早" value="OLDEST"></el-option>
            <el-option label="最多点赞" value="LIKE_MOST"></el-option>
          </el-select>
        </div>




        <div
            v-for="comment in sortedComments"
            :key="comment.commentID"
            class="comment-item"
        >

          <div class="comment-meta">

            <span class="comment-user">
              <template v-if="comment.isQuestion">
                <el-tag type="warning" size="mini" style="margin-right: 5px;">提问</el-tag>
              </template>
              用户{{ comment.userID }}
            <template>
              <el-tag type="success" size="mini" style="margin-right: 5px;">我</el-tag>
            </template>
              </span>
            <span class="comment-time">{{ formatTime(comment.createTime) }}</span>
          </div>
          <div class="comment-content">{{ comment.content }}</div>

          <div class="comment-actions2">
            <el-button type="text" @click="reply(comment.commentID)" style="margin-right: 20px">
              回复
            </el-button>
            <el-button

                type="text"
                @click="likeComment(comment)"
                :disabled="comment.liked"
            >
              👍 {{ comment.likes }}
            </el-button>

          </div>

          <!-- 回复框 -->
          <div v-if="replyTo === comment.commentID" class="reply-box">
            <el-input
                type="textarea"
                v-model="replyContent"
                :rows="2"
                placeholder="回复..."
            ></el-input>
            <div class="reply-actions">
              <el-button size="mini" type="primary" @click="submitReply(comment.commentID)">发送</el-button>
              <el-button size="mini" @click="cancelReply">取消</el-button>
            </div>
          </div>

          <!-- 子评论 -->
          <div class="sub-comments" v-if="comment.replies">
            <div
                v-for="sub in comment.replies"
                :key="sub.commentID"
                class="comment-item sub"
            >
              <div class="comment-meta">
                <div>

                  <span class="comment-user">用户{{ sub.userID }}</span>
                  <template>
                    <el-tag type="success" size="mini" style="margin-right: 5px;">我</el-tag>
                  </template>
                  <span> >> </span>
                  <span class="comment-user">{{ sub.replyToUserName }}</span>
                  <template>
                    <el-tag type="success" size="mini" style="margin-right: 5px;">我</el-tag>
                  </template>
                </div>

                <span class="comment-time">{{ formatTime(sub.createTime) }}</span>
              </div>
              <div class="comment-content">{{ sub.content }}</div>
              <div class="comment-actions2">
                <el-button size="mini" type="text" @click="reply(comment.commentID)" style="margin-right: 20px">
                  回复
                </el-button>
                <el-button
                    size="mini"
                    type="text"
                    @click="likeComment(comment)"
                    :disabled="comment.liked"
                    icon="el-icon-caret-top"
                >
                   {{ comment.likes }}
                </el-button>

              </div>
            </div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>
<style scoped>
.comment-section {
  background: rgba(255, 255, 255, 0.2); /* 半透明背景 */
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 12px;
  box-shadow: 0 4px 30px rgba(0, 0, 0, 0.1);
  -webkit-backdrop-filter: blur(10px); /* 兼容性前缀 */
  backdrop-filter: blur(10px); /* 磨玻璃效果 */
  margin: 20px auto;
  max-width: 800px;
}
.comment-input {
  margin-bottom: 20px;
}
.comment-actions {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  vertical-align: center;
  margin-top: 5px;
  text-align: right;
}
.comment-actions2 {
  display: flex;
  justify-content: right;
  margin-top: 5px;
  text-align: right;
}
.comment-list {
  margin-top: 10px;
}
.comment-item {
  border-bottom: 1px solid #eee;
  padding: 10px 0;
}
.comment-item.sub {
  padding-left: 30px;
  color: #666;
}
.comment-meta {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #888;
  margin-bottom: 5px;
}
.comment-user {
  font-weight: bold;
  margin-right: 10px;
}
.comment-time {
  margin-left: 10px;
  color: #351111;
  font-size: 12px;

}
.comment-content {
  font-size: 14px;
}
.sub-comments {
  margin-top: 5px;
}
.reply-box {
  margin: 10px 0 10px 30px;
}
.reply-actions {
  margin-top: 5px;
  text-align: right;
}
</style>