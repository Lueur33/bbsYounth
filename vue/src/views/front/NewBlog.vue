<template>
  <div style="width: 50%;margin:5px auto">
    <div class="card" style="margin-bottom: 5px">
      <div style="font-weight: bold;font-size: 24px;">发表新内容/编辑新内容</div>
    </div>
    <div class="card">
      <el-form :model="form" label-width="100px" style="padding-right: 50px" :rules="rules" ref="formRef">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="标题"></el-input>
        </el-form-item>
        <el-form-item label="简介" prop="descr">
          <el-input type="textarea" v-model="form.descr" placeholder="简介"></el-input>
        </el-form-item>
        <el-form-item label="封面" prop="cover">
          <el-upload
              :action="$baseUrl + '/files/upload'"
              :headers="{ token: user.token }"
              list-type="picture"
              :on-success="handleCoverSuccess"
          >
            <el-button type="primary">上传封面</el-button>
          </el-upload>
        </el-form-item>
        <el-form-item label="分类" prop="categoryId">
          <el-select v-model="form.categoryId" style="width: 100%">
            <el-option v-for="item in categoryList" :key="item.id" :value="item.id" :label="item.name"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="标签" prop="tags">
          <el-select v-model="tagsArr" multiple filterable allow-create default-first-option style="width: 100%">
            <el-option value="教务教学"></el-option>
            <el-option value="校园美景"></el-option>
            <el-option value="科研探讨"></el-option>
            <el-option value="学生互助"></el-option>
            <el-option value="活动宣传"></el-option>
            <el-option value="失物招领"></el-option>
<!--            <el-option value="就业创业"></el-option>-->
<!--            <el-option value="温理之声"></el-option>-->
            <el-option value="新生报道"></el-option>
            <el-option value="实事典例"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <div id="editor"></div>
        </el-form-item>

        <div style="text-align:center">
          <el-button type="primary" size="medium" style="width:200px" @click="save">保 存</el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script>
import E from "wangeditor";
import hljs from "highlight.js";

export default {
  name: "NewBlog",
  data() {
    return {
      form: {},
      user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
      rule: {},
      tagsArr: [],
      categoryList: [],
      editor: null,
      blogId: this.$route.query.blogId
    }
  },
  mounted() {
    this.$request.get('/category/selectAll').then(res => {
      this.categoryList = res.data.filter(item=> !['就业创业','温理之声'].includes(item.name)) || []
      console.log(this.categoryList)
    })
    if (this.blogId) {
      this.$request.get('/blog/selectById/' + this.blogId).then(res => {
        this.form = res.data || {}
        if (this.form.id) {
          this.tagsArr = JSON.parse(this.form.tags || '[]')
          setTimeout(() => {
            this.editor.txt.html(this.form.content)
          }, 0)
        }
      })
    }
    this.setRichText()
  },
  methods: {
    save() {   // 保存按钮触发的逻辑  它会触发新增或者更新
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          // 获取富文本内容并执行深度空内容检测
          const editorContent = this.editor.txt.html()
          //标题必填校验
          if(this.title===null){
            this.$message.error('标题不能为空')
            return // 阻断后续操作
          }
        //分类必选校验
          if(!this.form.categoryId){
            this.$message.error('请选择分类类别')
            return // 阻断后续操作
          }
          // 新增内容有效性校验（支持纯文本/HTML空内容识别）
          if (this.isEmptyContent(editorContent)) {
            this.$message.error('内容不能为空')
            return // 阻断后续操作
          }
          // 数据预处理
          this.form.tags = JSON.stringify(this.tagsArr)
          this.form.content = editorContent
          // 提交请求逻辑
          this.$request({
            url: this.form.id ? '/blog/update' : '/blog/add',
            method: this.form.id ? 'PUT' : 'POST',
            data: this.form
          }).then(res => {
            res.code === '200' ?
                this.$message.success('保存成功') :
                this.$message.error(res.msg)
          })
        }
      })
    },

    // 深度检测富文本空内容（过滤HTML标签和空白字符）
    isEmptyContent(html) {
      const tempDiv = document.createElement('div')
      tempDiv.innerHTML = html
      // 提取纯文本并移除首尾空白
      const textContent = (tempDiv.textContent || tempDiv.innerText || '')
          .trim()
          .replace(/\u200B/g, '') // 过滤零宽字符
      // 检测有效内容长度
      return textContent.length === 0
    },
    handleCoverSuccess(res) {
      this.form.cover = res.data
    },
    setRichText() {
      this.$nextTick(() => {
        this.editor = new E(`#editor`)
        this.editor.highlight = hljs
        this.editor.config.uploadImgServer = this.$baseUrl + '/files/editor/upload'
        this.editor.config.uploadFileName = 'file'
        this.editor.config.uploadImgHeaders = {
          token: this.user.token
        }
        this.editor.config.uploadImgParams = {
          type: 'img',
        }
        this.editor.config.zIndex = 0
        this.editor.create()  // 创建
      })
    },
  }
}

</script>

<style scoped>

</style>