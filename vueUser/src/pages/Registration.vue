<template>
  <div class="mainDiv registration-page">
    <el-row><span class="title-text"><i class="fa fa-users fa-fw"></i> 活动报名</span><el-divider></el-divider></el-row>
    <el-table :data="activities" v-loading="loading" stripe>
      <el-table-column prop="title" label="活动名称" min-width="240"></el-table-column>
      <el-table-column prop="venueId" label="场地 ID" width="100"></el-table-column>
      <el-table-column prop="capacity" label="人数上限" width="100"></el-table-column>
      <el-table-column prop="status" label="状态" width="120"></el-table-column>
      <el-table-column label="操作" width="130"><template slot-scope="scope"><el-button type="primary" size="mini" @click="register(scope.row)">立即报名</el-button></template></el-table-column>
    </el-table>
  </div>
</template>
<script>
export default {
  data () { return { loading: false, activities: [] } },
  mounted () { this.loadActivities() },
  methods: {
    loadActivities () {
      this.loading = true
      this.$api.get(this.GLOBAL.httpRequestUrl + '/activity/list', { status: 'APPROVED' }, res => { this.loading = false; if (res && res.data && res.data.code === 0) this.activities = res.data.content || [] })
    },
    register (activity) {
      const studentId = Number(sessionStorage.getItem('userId')) || 1
      this.$api.post(this.GLOBAL.httpRequestUrl + '/activity/' + activity.id + '/registrations', { studentId: studentId }, res => {
        const result = res && res.data && res.data.content
        if (res && res.data && res.data.code === 0 && result && result.success) this.$message.success('报名成功，剩余名额：' + result.remainingCapacity)
        else this.$message.error((result && result.message) || '报名失败')
      })
    }
  }
}
</script>
<style scoped>.registration-page { padding: 20px; }</style>
