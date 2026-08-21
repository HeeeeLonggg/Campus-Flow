<template>
  <div class="mainDiv activity-page">
    <el-row><span class="title-text"><i class="fa fa-calendar fa-fw"></i> 活动管理</span><el-divider></el-divider></el-row>
    <el-button type="primary" icon="el-icon-plus" @click="dialogVisible = true">创建活动</el-button>
    <el-table :data="activities" v-loading="loading" stripe style="margin-top:16px">
      <el-table-column prop="title" label="活动名称" min-width="220"></el-table-column>
      <el-table-column prop="venueId" label="场地 ID" width="100"></el-table-column>
      <el-table-column prop="capacity" label="人数上限" width="100"></el-table-column>
      <el-table-column label="状态" width="120"><template slot-scope="scope"><el-tag>{{ scope.row.status }}</el-tag></template></el-table-column>
    </el-table>
    <el-dialog title="创建活动" :visible.sync="dialogVisible" width="460px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="活动名称"><el-input v-model="form.title"></el-input></el-form-item>
        <el-form-item label="场地 ID"><el-input-number v-model="form.venueId" :min="1"></el-input-number></el-form-item>
        <el-form-item label="人数上限"><el-input-number v-model="form.capacity" :min="1"></el-input-number></el-form-item>
        <el-form-item label="活动说明"><el-input type="textarea" v-model="form.description"></el-input></el-form-item>
      </el-form>
      <span slot="footer"><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" @click="createActivity">提交审批</el-button></span>
    </el-dialog>
  </div>
</template>
<script>
export default {
  data () { return { loading: false, dialogVisible: false, activities: [], form: { title: '', venueId: 1, organizerId: 1, capacity: 20, description: '' } } },
  mounted () { this.loadActivities() },
  methods: {
    loadActivities () { this.loading = true; this.$api.get(this.GLOBAL.httpRequestUrl + '/activity/list', {}, res => { this.loading = false; if (res && res.data && res.data.code === 0) this.activities = res.data.content || [] }) },
    createActivity () { this.form.organizerId = Number(sessionStorage.getItem('userId')) || 1; this.$api.post(this.GLOBAL.httpRequestUrl + '/activity', this.form, res => { if (res && res.data && res.data.code === 0) { this.$message.success('已提交审批'); this.dialogVisible = false; this.loadActivities() } else this.$message.error((res && res.data && res.data.message) || '提交失败') }) }
  }
}
</script>
<style scoped>.activity-page { padding: 20px; }</style>
