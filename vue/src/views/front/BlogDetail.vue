<template>
  <div class="main-content">
    <div style="display: flex;grid-gap: 10px">
      <!--页面主体栏-->
      <div style="flex:1">
        <!--博客主体-->
        <div class="card" style="padding:30px;margin-bottom: 10px">
          <!--博客基本信息-->
          <div style="font-weight: bold;font-size:24px;margin-bottom: 20px">{{blog.title}}</div>
          <div style="color:#666;margin-bottom: 20px">
            <span style="margin-right:20px"><i class=" el-icon-user"></i>{{blog.userName}}</span>
            <span style="margin-right:20px"><i class="el-icon-data"></i> {{ blog.date}}</span>
            <span style="margin-right:20px"><i class="el-icon-eye"></i> {{blog.readCount}}</span>
            <span>
              <el-tag v-for="item in tagsArr" :key="item" type="primary" style="margin-right:5px">{{item}}</el-tag>
            </span>
          </div>
          <!--博客内容-->
          <div calss="w-e-text">
            <div v-html="blog.content"></div>
          </div>
        </div>
        <!--点赞和收藏-->
        <div class="card" style="margin-bottom: 5px;text-align: center;font-size: 20px;color:#666">
          <span style="margin-right: 30px; cursor: pointer;" @click="setLikes" :class="{'active' : blog.userLike}"><i class="el-icon-like"></i> {{ blog.likesCount }}</span>
          <span style=" cursor: pointer;" @click="setCollect" :class="{'active' : blog.userCollect}"><i class="el-icon-star-off"></i> {{ blog.collectCount }}</span>
        </div>

        <!--评论区-->
        <div class="card">
          <h2 style="margin-bottom:20px">评论 {{commentCount}}</h2>
          <div style="margin-bottom:20px">
            <el-input type="textarea" placeholder="请输入评论内容" v-model="commentContent"></el-input>
            <div style="text-align: right;margin-top: 5px">
              <el-button type="primary" @click="addComment">评 论</el-button>
            </div>
          </div>
          <div>
            <div style="display:flex;grid-gap: 20px;margin-bottom: 20px" v-for="item in commentList " :key="item.id">
              <img :src="item.avatar" alt="" style="width: 50px;height:50px;border-radius: 50%" >
              <div style="flex:1">
                <!--一级评论-->
                <div style="margin-bottom:10px">
                  <div style="color: #666;margin-bottom: 10px">{{ item.userName }}</div>
                  <div style="color:#444;margin-bottom: 10px">{{ item.content}}</div>
                  <div style="color: #888;font-size: 13px">
                    <span style="margin-right: 10px">{{item.time}}</span>
                    <span style="cursor: pointer;margin-right: 10px"><i class="el-icon-s-comment"></i>评论</span>
                    <span style="cursor: pointer"><i class="el-icon-like"></i>点赞</span>
                    <span></span>
                  </div>
                  <!--回复-->
                  <div style="display:flex;grid-gap: 20px;margin-bottom: 20px" v-for="sub in childer" :key="item.id">
                    <img :src="sub.avatar" alt="" style="width: 50px;height:50px;border-radius: 50%" >
                    <div style="flex:1">
                      <div style="margin-bottom:10px">
                        <div style="color: #666;margin-bottom: 10px">{{ sub.userName }}</div>
                        <div style="color:#444;margin-bottom: 10px">{{ sub.content}}</div>
                        <div style="color: #888;font-size: 13px">
                          <span style="margin-right: 10px">{{sub.time}}</span>
                          <span style="cursor: pointer;margin-right: 10px"><i class="el-icon-s-comment"></i>评论</span>
                          <span style="cursor: pointer"><i class="el-icon-like"></i>点赞</span>
                          <span></span>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!--页面右侧栏-->
      <div style="width:260px;">
        <!--博主信息-->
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
        <!--相关推荐-->
        <div class="card" style="margin-bottom: 10px">
          <div style="font-weight: bold; font-size: 20px; padding-bottom: 10px; border-bottom: 1px solid #ddd; margin-bottom: 10px">相关推荐</div>
          <div>
            <div style="margin-bottom: 15px" v-for="item in recommendList" :key="item.id">
              <a :href="'/front/blogDetail?blogId=' + item.id" target="_blank"><div class="recommend-title line2">{{ item.title }}</div></a>
              <div style="color: #888">
                <span>阅读</span> <span>{{ item.readCount }}</span>
                <span style="margin-left: 10px">点赞</span> <span>{{ item.likesCount }}</span>
              </div>
            </div>
          </div>
        </div>
        <!--广告栏-->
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

    <Footer></Footer>
  </div>
</template>

<script>
import Footer from "@/components/Footer";
export default {
  name:"BlogDetail",
  components:{
    Footer
  },
  data(){
    return {
      blogId: this.$route.query.blogId,
      blog: {},
      tagsArr:[],
      recommendList:[],
      commentCount:0,
      commentContent:'',
      commentList:[]
    }
  },
  created(){
    this.load()
    this.loadComment()
  },
  methods:{
    loadComment(){
      this.$request.get('/comment/selectAll', {
        params:{fid: this.blogId, module: '博客'}
      }).then(res=>{
        this.commentList=res.data || []
      })
    },
    addComment(){
      this.$request.post('/comment/add',{content:this.commentContent,fid: this.blogId, module: '博客'}).then(res=>{
        if( res.code === '200'){
          this.$message.success('操作成功')
          this.loadComment()//重新加载数据
        }
      })
    },
    setLikes(){
      this.$request.post('/likes/set',{ fid:this.blogId,module:'博客'}).then(res=> {
        if( res.code === '200'){
          this.$message.success('操作成功')
          this.load()//重新加载数据
        }
      })
    },
    setCollect(){
      this.$request.post('/collect/set',{ fid:this.blogId,module:'博客'}).then(res=> {
        if( res.code === '200'){
          this.$message.success('操作成功')
          this.load()//重新加载数据
        }
      })
    },
    load(){
      this.$request.get('/blog/selectById/'+this.blogId).then(res=>
      {
        this.blog=res.data || {}

        this.tagsArr=JSON.parse(this.blog.tags||'[]')
      })
      this.$request.get('/blog/selectRecommend/'+this.blogId).then(res=>
      {
        this.recommendList=res.data || []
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
.active{
  color:orange !important;
}
.recommend-title{
  margin-bottom: 5px;
}
.recommend-title:hover{
  color:#2A60C9;
}

</style>