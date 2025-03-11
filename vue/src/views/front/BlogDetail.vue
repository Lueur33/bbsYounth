<template>
  <div class="main-content">
    <div style="display: flex;grid-gap: 10px">
      <div style="flex:1">
        <div class="card" style="padding:30px;margin-bottom: 10px">
          <div style="font-weight: bold;font-size:24px;margin-bottom: 20px">{{blog.title}}</div>
          <div style="color:#666;margin-bottom: 20px">
            <span style="margin-right:20px"><i class=" el-icon-user"></i>{{blog.userName}}</span>
            <span style="margin-right:20px"><i class="el-icon-data"></i> {{ blog.date}}</span>
            <span style="margin-right:20px"><i class="el-icon-eye"></i> {{ blog.readCount }}</span>
            <span>
              <el-tag v-for="item in tagsArr" :key="item" type="primary" style="margin-right:5px">{{item}}</el-tag>
            </span>
          </div>

          <div calss="w-e-text">
            <div v-html="blog.content"></div>
          </div>

        </div>
        <div class="card" style="margin-bottom: 5px">
          <span>点赞</span>
          <span>收藏</span>
        </div>
        <div class="card">
          <div>评论区</div>
        </div>

      </div>
      <div style="width:260px;">
        <div class="card" style="margin-bottom:10px">
          <div style="display:flex; align-items:center;grid-gap:10px;margin-bottom:10px">
            <img :src="blog.user?.avatar" alt="" style="width:50px;high:50px;border-radius: 50%">
            <div style="flex:1">
              <div style="font-weight:bold;margin-bottom:5px">{{blog.user?.name}}</div>
              <div style="color:#666;font-size:13px" class="line2">{{blog.user?.info}}</div>
            </div>
          </div>
          <div style="display: flex">
            <div style="flex: 1;text-align: center">
              <div style="margin-bottom: 5px">文章</div>
              <div style="color:#666">10</div>
            </div>
            <div style="flex: 1;text-align: center">
              <div style="margin-bottom: 5px">点赞</div>
              <div style="color:#666">10</div>
            </div>
            <div style="flex: 1;text-align: center">
              <div style="margin-bottom: 5px">收藏</div>
              <div style="color:#666">10</div>
            </div>
          </div>
        </div>
        <div class="card" style="margin-bottom: 10px">
          <div style="font-weight: bold;font-size: 20px;padding-bottom:10px;border-bottom:1px solid #ddd;margin-bottom: 10px">相关推荐</div>

          <div>
            <div style="margin-bottom: 15px" v-for="item in recommendList" :key="item.id">
              <div style="margin-bottom:5px">这是测试的标题</div>
              <div style="color:#888">
                <span>阅读</span> <span>204</span>
                <span style="margin-left: 20px">点赞</span> <span>100</span>
              </div>
            </div>

          </div>

        </div>
        <div class="card" style="margin-bottom: 10px">
          <div style="display: flex;grid-gap: 10px;align-items:center">
            <div style="flex:1;line-height: 25px">
              青春议事厅欢迎你的加入
              扫码获取更多资讯
            </div>
            <img src="@/assets/imgs/zanzan.jpg" alt="" style="width:50px;height: 50px;border-radius: 5px">
          </div>
        </div>
      </div>

    </div>

  </div>
</template>

<script>
export default {
  name:"BlogDetail",
  data(){
    return {
      blogId: this.$route.query.blogId,
      blog: {},
      tagsArr:[],
      recommendList:[
        {title:''}
      ]
    }
  },
  created(){
    this.load()
  },
  methods:{
    load(){
      this.$request.get('/blog/selectById/'+this.blogId).then(res=>
      {
        this.blog=res.data || {}

        this.tagsArr=JSON.parse(this.blog.tags||'[]')
      })
    }
  }
}
</script>

<style>
/* blockquote 样式 */
blockquote {
  display: block;
  border-left: 8px solid #d0e5f2;
  padding: 20px 10px;
  margin: 10px 0;
  line-height: 1.4;
  font-size: 100%;
  background-color: #f1f1f1;
}

/* code 样式 */
code {
  display: inline-block;
  *display: inline;
  *zoom: 1;
  background-color: #f1f1f1;
  border-radius: 3px;
  padding: 3px 5px;
  margin: 0 3px;
}
pre code {
  display: block;
}
p {
  line-height: 30px
}

</style>