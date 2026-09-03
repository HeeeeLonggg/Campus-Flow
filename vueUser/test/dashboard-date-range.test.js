const assert = require('assert')
const dateRange = require('../src/utils/dashboardDateRange')

assert.deepStrictEqual(dateRange.normalizeRange(['2026-09-01', '2026-09-03']), {
  startTime: '2026-09-01 00:00:00',
  endTime: '2026-09-04 00:00:00'
})
assert.strictEqual(dateRange.defaultRange(new Date(2026, 8, 30))[1], '2026-09-30')
assert.deepStrictEqual(dateRange.normalizeRange(null), dateRange.normalizeRange(undefined))
console.log('dashboard date range tests passed')
