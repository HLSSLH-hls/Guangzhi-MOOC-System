<script>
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
  name: "RichTextEdit",
  data() {
    return{

    };
  },
  methods:  {
    openRichText(){
      initWangEditor("wo taa");

    }
  }
}
</script>

<template>
  <div>
    <el-container>
      <el-button @click = "openRichText()">打开富文本</el-button>
      <div id = "editor"></div>
    </el-container>
  </div>

</template>

<style scoped>

</style>