<template>
  <div class="dashboard-page">
    <div class="dashboard-header">
      <div><div class="eyebrow">CAMPUSFLOW OPERATIONS</div><h1>校园运营总览</h1><p>查看场地使用效率和活动报名质量。</p></div>
      <el-date-picker v-model="range" type="daterange" value-format="yyyy-MM-dd" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" @change="loadAnalytics"></el-date-picker>
    </div>
    <el-row :gutter="20" class="metric-row">
      <el-col :span="6"><div class="metric-card"><span>场地总数</span><strong>{{ venues.length }}</strong><small>当前可预约场地</small></div></el-col>
      <el-col :span="6"><div class="metric-card"><span>平均利用率</span><strong>{{ averageRate }}%</strong><small>所选时间范围</small></div></el-col>
      <el-col :span="6"><div class="metric-card"><span>报名转化率</span><strong>{{ averageConversion }}%</strong><small>活动容量使用情况</small></div></el-col>
      <el-col :span="6"><div class="metric-card"><span>缺席率</span><strong>{{ averageNoShow }}%</strong><small>已报名学生出席情况</small></div></el-col>
    </el-row>
    <el-row :gutter="20">
      <el-col :span="14"><el-card class="chart-card" shadow="never"><div slot="header" class="card-title"><span>场地利用率</span><el-button type="text" icon="el-icon-refresh" @click="loadAnalytics">刷新</el-button></div><div ref="venueChart" class="chart"></div><el-empty v-if="!loading && venues.length === 0" description="暂无统计数据"></el-empty></el-card></el-col>
      <el-col :span="10"><el-card class="chart-card" shadow="never"><div slot="header" class="card-title"><span>活动报名与缺席</span></div><div ref="activityChart" class="chart"></div><el-empty v-if="!loading && activities.length === 0" description="暂无活动数据"></el-empty></el-card></el-col>
    </el-row>
  </div>
</template>

<script>
const echarts = require('echarts/lib/echarts')
require('echarts/lib/chart/bar')
require('echarts/lib/component/tooltip')
const dateRange = require('../utils/dashboardDateRange')

export default {
  data () { return { loading: false, venues: [], activities: [], conversionItems: [], noShowItems: [], range: dateRange.defaultRange(), venueChart: null, activityChart: null } },
  computed: {
    averageRate () { return this.average(this.venues, item => item.utilizationRate) },
    averageConversion () { return this.average(this.activities, item => item.conversionRate) },
    averageNoShow () { return this.average(this.activities, item => item.noShowRate) }
  },
  mounted () { this.venueChart = echarts.init(this.$refs.venueChart); this.activityChart = echarts.init(this.$refs.activityChart); this.loadAnalytics(); window.addEventListener('resize', this.resizeCharts) },
  beforeDestroy () { window.removeEventListener('resize', this.resizeCharts); if (this.venueChart) this.venueChart.dispose(); if (this.activityChart) this.activityChart.dispose() },
  methods: {
    average (items, read) { if (!items.length) return '0.0'; return (items.reduce((sum, item) => sum + (Number(read(item)) || 0), 0) / items.length).toFixed(1) },
    loadAnalytics () {
      var params = dateRange.normalizeRange(this.range)
      this.loading = true
      var completed = 0
      var done = () => { completed += 1; if (completed === 3) { this.loading = false; this.renderCharts() } }
      var failed = () => { if (this.$message) this.$message.error('统计数据加载失败'); done() }
      var get = (path, onSuccess) => this.$api.get(this.GLOBAL.httpRequestUrl + path, params, res => { if (res && res.data && res.data.code === 0) { onSuccess(res.data.content || []); done() } else failed() })
      get('/analytics/venue-utilization', items => { this.venues = items })
      get('/analytics/registration-conversion', items => { this.conversionItems = items.map(item => Object.assign({}, item, { __noShow: false })); this.rebuildActivities() })
      get('/analytics/no-show-rate', items => { this.noShowItems = items.map(item => Object.assign({}, item, { __noShow: true })); this.rebuildActivities() })
    },
    rebuildActivities () {
      var byId = {}
      this.conversionItems.concat(this.noShowItems).forEach(item => { var current = byId[item.activityId] || { activityId: item.activityId, activityTitle: item.activityTitle, conversionRate: 0, noShowRate: 0 }; if (item.__noShow) current.noShowRate = item.rate || 0; else current.conversionRate = item.rate || 0; byId[item.activityId] = current })
      this.activities = Object.keys(byId).map(key => byId[key])
    },
    renderCharts () {
      if (this.venueChart) this.venueChart.setOption({ tooltip: { trigger: 'axis' }, grid: { left: 40, right: 20, top: 20, bottom: 60, containLabel: true }, xAxis: { type: 'category', data: this.venues.map(item => item.venueName), axisLabel: { interval: 0, rotate: this.venues.length > 5 ? 30 : 0 } }, yAxis: { type: 'value', max: 100, axisLabel: { formatter: '{value}%' } }, series: [{ name: '利用率', type: 'bar', itemStyle: { color: '#3f8efc' }, data: this.venues.map(item => item.utilizationRate || 0) }] })
      if (this.activityChart) this.activityChart.setOption({ tooltip: { trigger: 'axis' }, legend: { data: ['报名转化率', '缺席率'] }, grid: { left: 40, right: 20, top: 40, bottom: 70, containLabel: true }, xAxis: { type: 'category', data: this.activities.map(item => item.activityTitle), axisLabel: { interval: 0, rotate: 30 } }, yAxis: { type: 'value', max: 100, axisLabel: { formatter: '{value}%' } }, series: [{ name: '报名转化率', type: 'bar', itemStyle: { color: '#20a67a' }, data: this.activities.map(item => item.conversionRate) }, { name: '缺席率', type: 'bar', itemStyle: { color: '#e56b6f' }, data: this.activities.map(item => item.noShowRate) }] })
    },
    resizeCharts () { if (this.venueChart) this.venueChart.resize(); if (this.activityChart) this.activityChart.resize() }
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
.chart-card { margin-bottom: 20px; border-radius: 6px; }
.card-title { display: flex; justify-content: space-between; align-items: center; font-weight: 600; }
.chart { height: 380px; }
@media (max-width: 768px) { .dashboard-header { display: block; } .dashboard-header .el-date-editor { margin-top: 16px; width: 100%; } .el-col { width: 100%; } .metric-card { margin-bottom: 12px; padding: 14px; } .metric-card strong { font-size: 22px; } .dashboard-page { padding: 16px; } }
</style>
