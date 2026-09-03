function pad(value) {
  return value < 10 ? '0' + value : String(value)
}

function formatDate(date) {
  return date.getFullYear() + '-' + pad(date.getMonth() + 1) + '-' + pad(date.getDate()) + ' 00:00:00'
}

function defaultRange(now) {
  var end = now instanceof Date ? new Date(now.getTime()) : new Date()
  var start = new Date(end.getTime() - 30 * 24 * 60 * 60 * 1000)
  return [formatDate(start).substring(0, 10), formatDate(end).substring(0, 10)]
}

function normalizeRange(range) {
  if (!Array.isArray(range) || range.length !== 2 || !range[0] || !range[1]) {
    return normalizeRange(defaultRange())
  }
  var start = new Date(range[0] + (range[0].length === 10 ? ' 00:00:00' : ''))
  var end = new Date(range[1] + (range[1].length === 10 ? ' 00:00:00' : ''))
  if (isNaN(start.getTime()) || isNaN(end.getTime()) || start >= end) {
    return normalizeRange(defaultRange())
  }
  end.setDate(end.getDate() + 1)
  return { startTime: formatDate(start), endTime: formatDate(end) }
}

module.exports = { defaultRange: defaultRange, normalizeRange: normalizeRange }
