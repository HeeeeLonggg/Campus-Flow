<template>
  <div class="mainDiv venue-page">
    <el-row>
      <span class="title-text"><i class="fa fa-building-o fa-fw"></i> 场地管理</span>
      <el-divider></el-divider>
    </el-row>
    <el-form :inline="true" :model="filters" class="toolbar">
      <el-form-item><el-input v-model="filters.name" placeholder="场地名称" clearable></el-input></el-form-item>
      <el-form-item><el-input v-model="filters.location" placeholder="位置关键词" clearable></el-input></el-form-item>
      <el-form-item>
        <el-select v-model="filters.status" placeholder="状态" clearable>
          <el-option label="可预约" :value="1"></el-option>
          <el-option label="已停用" :value="0"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" @click="loadVenues">查询</el-button>
        <el-button icon="el-icon-plus" @click="openCreate">新增场地</el-button>
      </el-form-item>
    </el-form>
    <el-table :data="venues" v-loading="loading" stripe>
      <el-table-column prop="name" label="名称" min-width="160"></el-table-column>
      <el-table-column prop="location" label="位置" min-width="180"></el-table-column>
      <el-table-column prop="capacity" label="容量" width="90"></el-table-column>
      <el-table-column prop="facilities" label="设施" min-width="200"></el-table-column>
      <el-table-column label="状态" width="110">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status === 1 ? 'success' : 'info'">{{ scope.row.status === 1 ? '可预约' : '已停用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template slot-scope="scope">
          <el-button type="text" @click="toggleStatus(scope.row)">{{ scope.row.status === 1 ? '停用' : '启用' }}</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-dialog title="新增场地" :visible.sync="dialogVisible" width="420px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="名称"><el-input v-model="form.name"></el-input></el-form-item>
        <el-form-item label="位置"><el-input v-model="form.location"></el-input></el-form-item>
        <el-form-item label="容量"><el-input-number v-model="form.capacity" :min="1"></el-input-number></el-form-item>
        <el-form-item label="设施"><el-input v-model="form.facilities" placeholder="例如：投影、空调"></el-input></el-form-item>
        <el-form-item label="开放时间">
          <el-time-picker v-model="form.openTime" value-format="HH:mm:ss" placeholder="开始"></el-time-picker>
          <el-time-picker v-model="form.closeTime" value-format="HH:mm:ss" placeholder="结束"></el-time-picker>
        </el-form-item>
      </el-form>
      <span slot="footer"><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" @click="saveVenue">保存</el-button></span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  data () {
    return {
      loading: false,
      venues: [],
      filters: { name: '', location: '', status: null },
      dialogVisible: false,
      form: { name: '', location: '', capacity: 20, facilities: '', openTime: '', closeTime: '' }
    }
  },
  mounted () { this.loadVenues() },
  methods: {
    loadVenues () {
      this.loading = true
      this.$api.get(this.GLOBAL.httpRequestUrl + '/venue/list', this.filters, res => {
        this.loading = false
        if (res && res.data && res.data.code === 0) this.venues = res.data.content || []
      })
    },
    openCreate () {
      this.form = { name: '', location: '', capacity: 20, facilities: '', openTime: '', closeTime: '' }
      this.dialogVisible = true
    },
    saveVenue () {
      this.$api.post(this.GLOBAL.httpRequestUrl + '/venue/save', this.form, res => {
        if (res && res.data && res.data.code === 0) {
          this.$message.success('场地已保存')
          this.dialogVisible = false
          this.loadVenues()
        } else this.$message.error((res && res.data && res.data.message) || '保存失败')
      })
    },
    toggleStatus (venue) {
      const nextStatus = venue.status === 1 ? 0 : 1
      this.$api.put(this.GLOBAL.httpRequestUrl + '/venue/' + venue.id + '/status', { status: nextStatus }, res => {
        if (res && res.data && res.data.code === 0) this.loadVenues()
        else this.$message.error('状态更新失败')
      })
    }
  }
}
</script>

<style scoped>
.venue-page { padding: 20px; }
.toolbar { margin-bottom: 16px; }
.toolbar .el-input { width: 170px; }
.toolbar .el-select { width: 130px; }
</style>
