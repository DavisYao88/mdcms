<template>
  <div class="app-container home">
    <!-- 统计卡片 -->
    <el-row :gutter="20" class="statistic-row">
      <!-- 用户相关统计卡片，仅admin角色可见 -->
      <template v-if="hasRole('admin')">
        <el-col :span="6">
          <statistic-card 
            title="用户总数" 
            :value="userCount" 
            suffix="人"
            description="所有注册用户的数量"
          />
        </el-col>
        <el-col :span="6">
          <statistic-card 
            title="在线用户数" 
            :value="onlineUserCount" 
            suffix="人"
            description="当前在线用户数量"
          />
        </el-col>
      </template>
      
      <!-- 文章相关统计卡片，admin和article_admin角色都可见 -->
      <el-col :span="6">
        <statistic-card 
          title="文章总数" 
          :value="articleCount" 
          suffix="篇"
          description="所有文章的数量"
        />
      </el-col>
      <el-col :span="6">
        <statistic-card 
          title="周累计文章" 
          :value="weeklyArticleCount" 
          suffix="篇"
          description="本周新增文章数量"
        />
      </el-col>
    </el-row>
    
  </div>
</template>

<script setup name="Index">
import { ref, onMounted } from 'vue'
import StatisticCard from '@/components/StatisticCard.vue'
import { getUserCount } from '@/api/system/user'
import { getOnlineUserCount } from '@/api/monitor/online'
import { getArticleCount } from '@/api/articles/document'
import { getWeeklyArticleCount } from '@/api/statistics'
import auth from '@/plugins/auth' // 引入权限验证插件

// 定义数据
const userCount = ref(0)
const onlineUserCount = ref(0)
const articleCount = ref(0)
const weeklyArticleCount = ref(0)

// 角色权限检查方法
const hasRole = (role) => {
  return auth.hasRole(role)
}

// 获取统计数据
const fetchStatistics = async () => {
  try {
    // 仅admin角色获取用户相关统计数据
    if (hasRole('admin')) {
      // 获取用户总数
      userCount.value = await getUserCount()
      
      // 获取在线用户数
      onlineUserCount.value = await getOnlineUserCount()
    }
    
    // 所有角色都获取文章相关统计数据
    // 获取文章总数
    articleCount.value = await getArticleCount()
    
    // 获取周累计文章数
    weeklyArticleCount.value = await getWeeklyArticleCount()
  } catch (error) {
    console.error('获取统计数据失败:', error)
  }
}

// 组件挂载时获取数据
onMounted(() => {
  fetchStatistics()
})
</script>

<style scoped lang="scss">
.statistic-row {
  margin-bottom: 20px;
}

.statistic-card {
  height: 100%;
}
</style>

