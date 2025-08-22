import request from '@/utils/request'

// 查询在线用户列表
export function list(query) {
  return request({
    url: '/monitor/online/list',
    method: 'get',
    params: query
  })
}

// 强退用户
export function forceLogout(tokenId) {
  return request({
    url: '/monitor/online/' + tokenId,
    method: 'delete'
  })
}

// 获取在线用户数
export function getOnlineUserCount() {
  return request({
    url: '/monitor/online/list',
    method: 'get',
    params: {
      pageSize: 1,
      pageNum: 1
    }
  }).then(response => {
    return response.total;
  });
}
