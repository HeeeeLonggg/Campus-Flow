<template>
  <div class="mainDiv checkin-page">
    <el-row><span class="title-text"><i class="fa fa-qrcode fa-fw"></i> 活动签到</span><el-divider></el-divider></el-row>
    <el-form :inline="true" :model="form">
      <el-form-item><el-input-number v-model="form.activityId" :min="1" placeholder="活动 ID"></el-input-number></el-form-item>
      <el-form-item><el-input-number v-model="form.studentId" :min="1" placeholder="学生 ID"></el-input-number></el-form-item>
      <el-form-item><el-radio-group v-model="form.present"><el-radio :label="true">出席</el-radio><el-radio :label="false">缺席</el-radio></el-radio-group></el-form-item>
      <el-form-item><el-button type="primary" icon="el-icon-check" @click="submitCheckIn">记录签到</el-button></el-form-item>
    </el-form>
    <el-table :data="credits" v-loading="loading" stripe>
      <el-table-column prop="activityId" label="活动 ID" width="120"></el-table-column>
      <el-table-column prop="points" label="信用分" width="110"></el-table-column>
      <el-table-column prop="reason" label="原因" min-width="200"></el-table-column>
      <el-table-column prop="createdAt" label="记录时间" min-width="180"></el-table-column>
    </el-table>
  </div>
</template>
<script>
export default {
  data () { return { loading: false, credits: [], form: { activityId: 1, studentId: 1, present: true } } },
  mounted () { this.loadCredits() },
  methods: {
    submitCheckIn () {
      this.$api.post(this.GLOBAL.httpRequestUrl + '/activity/' + this.form.activityId + '/check-ins', this.form, res => {
        if (res && res.data && res.data.code === 0) { this.$message.success('签到记录已保存'); this.loadCredits() } else this.$message.error('签到记录失败')
      })
    },
    loadCredits () {
      this.loading = true
      this.$api.get(this.GLOBAL.httpRequestUrl + '/activity/' + this.form.activityId + '/check-ins/credit-history', { studentId: this.form.studentId }, res => { this.loading = false; if (res && res.data && res.data.code === 0) this.credits = res.data.content || [] })
    }
  }
}
</script>
<style scoped>.checkin-page { padding: 20px; }</style>
