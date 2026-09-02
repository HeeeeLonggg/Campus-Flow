<template>
  <div class="dashboard-page">
    <div class="dashboard-header">
      <div><div class="eyebrow">CAMPUSFLOW OPERATIONS</div><h1>校园运营总览</h1><p>查看场地使用效率，快速发现可优化的时段。</p></div>
      <el-date-picker v-model="range" type="daterange" value-format="yyyy-MM-dd HH:mm:ss" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" @change="loadAnalytics"></el-date-picker>
    </div>
    <el-row :gutter="20" class="metric-row">
      <el-col :span="8"><div class="metric-card"><span>场地总数</span><strong>{{ venues.length }}</strong><small>当前可预约场地</small></div></el-col>
      <el-col :span="8"><div class="metric-card"><span>平均利用率</span><strong>{{ averageRate }}%</strong><small>所选时间范围</small></div></el-col>
      <el-col :span="8"><div class="metric-card"><span>已预约时长</span><strong>{{ reservedHours }}h</strong><small>所有场地合计</small></div></el-col>
    </el-row>
    <el-card class="chart-card" shadow="never">
      <div slot="header" class="card-title"><span>场地利用率</span><el-button type="text" icon="el-icon-refresh" @click="loadAnalytics">刷新</el-button></div>
      <div ref="venueChart" class="venue-chart"></div>
      <el-empty v-if="!loading && venues.length === 0" description="暂无统计数据"></el-empty>
    </el-card>
  </div>
</template>

<script>
const echarts = require('echarts/lib/echarts')
require('echarts/lib/chart/bar')
require('echarts/lib/component/tooltip')

export default {
  data () {
    const end = new Date()
    const start = new Date(end.getTime() - 30 * 24 * 60 * 60 * 1000)
    return { loading: false, venues: [], range: [this.formatDate(start), this.formatDate(end)], chart: null }
  },
  computed: {
    averageRate () { if (!this.venues.length) return 0; return (this.venues.reduce((sum, item) => sum + (item.utilizationRate || 0), 0) / this.venues.length).toFixed(1) },
    reservedHours () { return (this.venues.reduce((sum, item) => sum + (item.reservedMinutes || 0), 0) / 60).toFixed(1) }
  },
  mounted () { this.chart = echarts.init(this.$refs.venueChart); this.loadAnalytics(); window.addEventListener('resize', this.resizeChart) },
  beforeDestroy () { window.removeEventListener('resize', this.resizeChart); if (this.chart) this.chart.dispose() },
  methods: {
    formatDate (date) { const pad = value => value < 10 ? '0' + value : value; return date.getFullYear() + '-' + pad(date.getMonth() + 1) + '-' + pad(date.getDate()) + ' 00:00:00' },
    loadAnalytics () {
      this.loading = true
      const params = { startTime: this.range[0], endTime: this.range[1] }
      this.$api.get(this.GLOBAL.httpRequestUrl + '/analytics/venue-utilization', params, res => { this.loading = false; if (res && res.data && res.data.code === 0) { this.venues = res.data.content || []; this.renderChart() } })
    },
    renderChart () {
      if (!this.chart) return
      this.chart.setOption({ tooltip: { trigger: 'axis', formatter: params => params[0].name + '<br/>利用率：' + params[0].value + '%' }, grid: { left: 40, right: 30, top: 20, bottom: 60, containLabel: true }, xAxis: { type: 'category', data: this.venues.map(item => item.venueName), axisLabel: { interval: 0, rotate: this.venues.length > 5 ? 30 : 0 } }, yAxis: { type: 'value', max: 100, axisLabel: { formatter: '{value}%' } }, series: [{ name: '利用率', type: 'bar', barMaxWidth: 42, itemStyle: { color: '#3f8efc' }, data: this.venues.map(item => item.utilizationRate || 0) }] })
    },
    resizeChart () { if (this.chart) this.chart.resize() }
  }
}
</script>

<style scoped>
.dashboard-page { min-height: 100%; padding: 28px; background: #f5f7fa; }
.dashboard-header { display: flex; justify-content: space-between; align-items: flex-end; margin-bottom: 22px; }
.eyebrow { color: #3f8efc; font-size: 12px; letter-spacing: 1px; }
h1 { margin: 8px 0; color: #1f2937; font-size: 28px; }
.dashboard-header p { margin: 0; color: #8a94a6; }
.metric-row { margin-bottom: 20px; }
.metric-card { padding: 22px; background: #fff; border: 1px solid #e7ebf2; border-radius: 6px; }
.metric-card span, .metric-card small { display: block; color: #8a94a6; }
.metric-card strong { display: block; margin: 8px 0; color: #1f2937; font-size: 30px; }
.chart-card { border-radius: 6px; }
.card-title { display: flex; justify-content: space-between; align-items: center; font-weight: 600; }
.venue-chart { height: 380px; }
@media (max-width: 768px) { .dashboard-header { display: block; } .dashboard-header .el-date-editor { margin-top: 16px; width: 100%; } .metric-card { padding: 14px; } .metric-card strong { font-size: 22px; } .dashboard-page { padding: 16px; } }
</style>
