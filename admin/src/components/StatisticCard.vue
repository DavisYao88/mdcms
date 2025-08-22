<template>
  <el-card class="statistic-card" :body-style="{ padding: '20px' }">
    <div class="statistic-content">
      <div class="statistic-title">{{ title }}</div>
      <div class="statistic-value">
        <span class="value">{{ value }}</span>
        <span class="suffix" v-if="suffix">{{ suffix }}</span>
      </div>
      <div class="statistic-description" v-if="description">
        {{ description }}
      </div>
    </div>
  </el-card>
</template>

<script>
export default {
  name: 'StatisticCard',
  props: {
    title: {
      type: String,
      required: true
    },
    value: {
      type: [String, Number],
      required: true
    },
    suffix: {
      type: String,
      default: ''
    },
    description: {
      type: String,
      default: ''
    }
  }
}
</script>

<style scoped>
.statistic-card {
  height: 100%;
}

.statistic-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.statistic-title {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

.statistic-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 5px;
}

.value {
  color: #333;
}

.suffix {
  font-size: 14px;
  color: #666;
  margin-left: 2px;
}

.statistic-description {
  font-size: 12px;
  color: #999;
}
</style>