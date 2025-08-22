import request from '@/utils/request'
import { getArticleCount } from '@/api/articles/document'
import { getUserCount } from '@/api/system/user'
import { getOnlineUserCount } from '@/api/monitor/online'

// 获取用户总数
export { getUserCount }

// 获取在线用户数
export { getOnlineUserCount }

// 获取文章总数
export { getArticleCount }

// 获取周累计文章数
export function getWeeklyArticleCount() {
  return request({
    url: '/articles/document/weeklyCount',
    method: 'get'
  }).then(response => {
    return response.data;
  });
}