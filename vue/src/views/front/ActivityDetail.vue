<template>
  <div class="main-content">
    <div class="card" style="margin-bottom: 10px">
      <div style="display: flex; grid-gap: 20px">
        <div style="width: 30%; height: auto; min-height: 250px; border-radius: 5px; overflow: hidden; flex-shrink: 0">
          <img :src="activity.cover" alt="" style="width: 100%; height: 100%;">
        </div>

        <div style="flex: 1; display: flex; flex-direction: column">
          <div style="flex: 1">
            <div style="font-weight: bold; font-size: 24px; margin-bottom: 10px">{{ activity.name }}</div>
            <div style="color: #666; font-size: 13px; line-height: 22px; text-align: justify; margin-bottom: 10px">
              {{ activity.descr }}
            </div>
            <div style="color: #666; margin-bottom: 10px"><i class="el-icon-date"></i> 时间 <span
                style="margin-left: 5px">{{
                activity.start
              }} ~ {{ activity.end }}</span></div>
            <div style="color: #666; margin-bottom: 10px"><i class="el-icon-location"></i> 地址
              <a style="color: #2a60c9; margin-left: 5px" :href="activity.address"
                 v-if="activity.form === '线上'">{{ activity.address }}</a>
              <span style="margin-left: 5px" v-else>{{ activity.address }}</span>
              <el-tag style="margin-left: 5px" type="primary" size="mini">{{ activity.form }}</el-tag>
            </div>
          </div>
          <div style="display: flex; align-items: center">
            <el-button type="primary" size="medium">报 名</el-button>
            <div style="text-align: right; flex: 1">
              <el-button type="danger">点赞 {{ activity.likesCount }}</el-button>
              <el-button type="warning">收藏 {{ activity.collectCount }}</el-button>
              <el-button type="info">阅读量 {{ activity.readCount }}</el-button>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="card" style="margin-bottom: 10px">
      <div
          style="font-weight: bold; font-size: 24px; margin-bottom: 20px; padding-left: 10px; border-left: 5px solid #2a60c9">
        活动详情
      </div>
      <div class="w-e-text">
        <div v-html="activity.content"></div>
      </div>
    </div>

    <div>
      <Comment :fid="activityId" module="活动"/>
    </div>

  </div>
</template>

<script>
import Comment from "@/components/Comment";

export default {
  name: "ActivityDetail",
  components: {Comment},
  data() {
    return {
      activity: {},
      activityId: this.$route.query.activityId
    }
  },
  created() {
    this.load()
  },
  methods: {
    load() {
      this.$request.get('/activity/selectById/' + this.activityId).then(res => {
        this.activity = res.data || {}
      })
    }
  }
}
</script>

<style scoped>

</style>