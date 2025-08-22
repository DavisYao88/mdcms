import request from '@/utils/request'

// 查询文档列表（可按目录ID查询）
export function listDocument(query) {
  return request({
    url: '/articles/document/list',
    method: 'get',
    params: query
  })
}

// 查询文档详细
export function getDocument(id) {
  return request({
    url: '/articles/document/' + id + '/info', // 修正URL
    method: 'get'
  })
}

// 新增文档
export function addDocument(data) {
  const { content, ...documentData } = data;
  return request({
    url: '/articles/document',
    method: 'post',
    data: documentData,
    params: { content: content || '' }
  })
}

// 修改文档
export function updateDocument(data) {
  const { content, ...documentData } = data;
  return request({
    url: '/articles/document',
    method: 'put',
    data: documentData,
    params: { content: content || '' }
  })
}

// 删除文档
export function deleteDocument(id) {
  return request({
    url: `/articles/document/${id}`,
    method: 'delete'
  })
}

// 获取文档历史版本
export function getHistory(documentId) {
  return request({
    url: `/articles/document/history/${documentId}`,
    method: 'get'
  })
}

// 获取文章总数
export function getArticleCount() {
  return request({
    url: '/articles/document/list',
    method: 'get',
    params: {
      pageSize: 1,
      pageNum: 1
    }
  }).then(response => {
    return response.total;
  });
}
