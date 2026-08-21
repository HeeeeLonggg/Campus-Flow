<template>
  <div class="mainDiv reservation-page">
    <el-row><span class="title-text"><i class="fa fa-clock-o fa-fw"></i> 场地预约</span><el-divider></el-divider></el-row>
    <el-form :model="form" label-width="90px" class="reservation-form">
      <el-form-item label="场地 ID"><el-input-number v-model="form.venueId" :min="1"></el-input-number></el-form-item>
      <el-form-item label="活动 ID"><el-input-number v-model="form.activityId" :min="1"></el-input-number></el-form-item>
      <el-form-item label="开始时间"><el-date-picker v-model="form.startTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择开始时间"></el-date-picker></el-form-item>
      <el-form-item label="结束时间"><el-date-picker v-model="form.endTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择结束时间"></el-date-picker></el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-check" @click="validateSlot">检查时段</el-button>
        <el-button type="success" icon="el-icon-tickets" :disabled="!available" @click="createReservation">提交预约</el-button>
      </el-form-item>
    </el-form>
    <el-alert v-if="validationMessage" :title="validationMessage" :type="available ? 'success' : 'warning'" show-icon :closable="false"></el-alert>
    <el-table :data="reservations" v-loading="loading" stripe style="margin-top:20px">
      <el-table-column prop="venueId" label="场地 ID" width="100"></el-table-column>
      <el-table-column prop="activityId" label="活动 ID" width="100"></el-table-column>
      <el-table-column prop="startTime" label="开始时间" min-width="180"></el-table-column>
      <el-table-column prop="endTime" label="结束时间" min-width="180"></el-table-column>
      <el-table-column prop="status" label="状态" width="120"></el-table-column>
    </el-table>
  </div>
</template>
<script>
export default {
  data () { return { loading: false, available: false, validationMessage: '', reservations: [], form: { venueId: 1, activityId: 1, organizerId: 1, startTime: '', endTime: '' } } },
  mounted () { this.loadReservations() },
  methods: {
    validateSlot () {
      this.$api.post(this.GLOBAL.httpRequestUrl + '/reservation/validate', this.form, res => {
        const result = res && res.data && res.data.content
        this.available = !!(result && result.available)
        this.validationMessage = result ? result.message : '无法完成时段检查'
      })
    },
    createReservation () {
      this.form.organizerId = Number(sessionStorage.getItem('userId')) || 1
      this.$api.post(this.GLOBAL.httpRequestUrl + '/reservation', this.form, res => {
        if (res && res.data && res.data.code === 0) { this.$message.success('预约已提交'); this.available = false; this.validationMessage = ''; this.loadReservations() }
        else this.$message.error((res && res.data && res.data.message) || '预约失败')
      })
    },
    loadReservations () {
      this.loading = true
      this.$api.get(this.GLOBAL.httpRequestUrl + '/reservation/list', {}, res => { this.loading = false; if (res && res.data && res.data.code === 0) this.reservations = res.data.content || [] })
    }
  }
}
</script>
<style scoped>.reservation-page { padding: 20px; }.reservation-form { max-width: 520px; }</style>
