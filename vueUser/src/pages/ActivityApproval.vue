<template>
  <div class="mainDiv activity-page">
    <el-row><span class="title-text"><i class="fa fa-check-square-o fa-fw"></i> 活动审批</span><el-divider></el-divider></el-row>
    <el-table :data="pending" v-loading="loading" stripe>
      <el-table-column prop="title" label="活动名称" min-width="260"></el-table-column>
      <el-table-column prop="venueId" label="场地 ID" width="100"></el-table-column>
      <el-table-column prop="organizerId" label="发起人 ID" width="110"></el-table-column>
      <el-table-column label="操作" width="180"><template slot-scope="scope"><el-button type="success" size="mini" @click="review(scope.row, 'approve')">通过</el-button><el-button type="danger" size="mini" @click="review(scope.row, 'reject')">驳回</el-button></template></el-table-column>
    </el-table>
  </div>
</template>
<script>
export default {
  data () { return { loading: false, pending: [] } },
  mounted () { this.loadPending() },
  methods: {
    loadPending () { this.loading = true; this.$api.get(this.GLOBAL.httpRequestUrl + '/activity/list', { status: 'PENDING' }, res => { this.loading = false; if (res && res.data && res.data.code === 0) this.pending = res.data.content || [] }) },
    review (activity, action) { const operatorId = Number(sessionStorage.getItem('userId')) || 1; this.$api.post(this.GLOBAL.httpRequestUrl + '/activity/' + activity.id + '/' + action, { operatorId: operatorId }, res => { if (res && res.data && res.data.code === 0) { this.$message.success(action === 'approve' ? '审批通过' : '已驳回'); this.loadPending() } else this.$message.error('操作失败') }) }
  }
}
</script>
<style scoped>.activity-page { padding: 20px; }</style>
