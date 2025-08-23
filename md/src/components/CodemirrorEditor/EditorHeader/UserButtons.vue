<script setup lang="ts">
import { useStorage } from '@vueuse/core'
import dayjs from 'dayjs'
import { ref } from 'vue'
import { getDocments, getEditorConfig, getInfo, getSystemConfig, logout, saveEditorConfig, syncDocuments } from '@/api'
import type { EditorConfig, PostHistoryItem, PostListItem } from '@/types'
import { toast } from '@/utils/toast'
import LoginDialog from './LoginDialog.vue'

const loginDialogVisible = ref(false)
const isLogin = useStorage(`isLogin`, false)
const token = useStorage(`token`, ``)
const isOpenConfirmPullContentDialog = ref(false)
const isOpenConfirmPullConfigDialog = ref(false)

let reactiveEditorConfig = reactive<EditorConfig>({
  MD__css_content_config: {},
  MD__sort_mode: ``,
  MD__theme: ``,
  codeBlockTheme: ``,
  color: ``,
  fonts: ``,
  imgHost: ``,
  isCiteStatus: false,
  sCountStatus: false,
  isEditOnLeft: false,
  isMacCodeBlock: false,
  isMobile: false,
  isShowCssEditor: false,
  size: ``,
  openai_max_token: 0,
  openai_model_default: ``,
  openai_temperature: 0,
  openai_type: ``,
  previewWidth: ``,
})

function init() {
  isLogin.value && getInfo().then((res: any) => {
    if (res.code !== 200) {
      isLogin.value = false
      token.value = ``
    }
    else {
      getSystemConfig(`upload.image`)
        .then((res: any) => {
          if (res.code === 200) {
            console.log(`上传图片配置`, res)
            const configs = res.data
            configs.forEach((item: any) => {
              const configKey = item.configKey.split(`.`)[2]
              if (configKey) {
                const storageItem = useStorage(`${configKey}Config`, ``)
                storageItem.value = item.configValue
              }
            })
          }
        })
    }
    console.log(`获取用户信息成功`, res)
  })
}
onMounted(() => {
  init()
})
function handleLoginSuccess() {
  init()
}
function handleLogin() {
  console.log(`login`)
  loginDialogVisible.value = true
}
function handleLogout() {
  console.log(`logout`)
  logout().then((res: any) => {
    console.log(`登出成功`, res)
    if (res.code === 200) {
      isLogin.value = false
      const token = useStorage(`token`, `Bearer ${res.token}`)
      token.value = ``
      toast.success(`登出成功`)
    }
    else {
      console.log(`登出失败`, res)
      toast.error(`登出失败`)
    }
  })
}
function dataToVal(val: ``) {
  return dayjs(val).format(`YYYY-MM-DD HH:mm:ss`)
}

// 根据父子级关系动态处理sort字段
function processSortByParentRelation(documents: PostListItem[]) {
  // 按parentId分组
  const groupedByParent: Record<string, PostListItem[]> = {}
  documents.forEach((doc) => {
    const parentId = doc.parentId || `root`
    if (!groupedByParent[parentId]) {
      groupedByParent[parentId] = []
    }
    groupedByParent[parentId].push(doc)
  })

  // 对每个分组内的文档按sort字段排序，并重新分配sort值
  Object.keys(groupedByParent).forEach((parentId) => {
    const group = groupedByParent[parentId]
    group.sort((a, b) => (a.sort || 0) - (b.sort || 0))

    group.forEach((doc, index) => {
      doc.sort = index + 1
    })
  })

  return documents
}

function handleSyncContent() {
  const contents = useStorage(`MD__posts`, [])
  let data: any[] = []
  contents.value.forEach((item: any) => {
    const history = item.history.map((ele: any, index: 0) => {
      return {
        content: ele.content,
        createTime: dataToVal(ele.datetime),
        documentId: item.id,
        sort: index + 1,
        title: item.title || item.title,
      }
    })
    data.push({
      id: item.id || null,
      title: item.title,
      content: item.content,
      createTime: dataToVal(item.createDatetime),
      updateTime: dataToVal(item.updateDatetime),
      history,
      parentId: item.parentId || null,
      sort: item.sort || 0, // 添加sort字段
    })
  })

  // 处理sort字段，根据父子级关系动态处理
  data = processSortByParentRelation(data)

  console.log(`data`, data)
  syncDocuments(data).then((res: any) => {
    console.log(`同步成功`, res)
    if (res.code !== 200) {
      toast.error(`同步失败: ${res.msg}`)
    }
    else {
      toast.success(`同步成功`)
    }
  })
}
function handleSyncConfig() {
  console.log(`handleSyncConfig`)
  const storageVals = localStorage
  for (const [key, value] of Object.entries(storageVals)) {
    console.log(key, value)
    if (Object.prototype.hasOwnProperty.call(reactiveEditorConfig, key)) {
      const typedKey = key as keyof EditorConfig
      // @ts-expect-error ts(2590)
      reactiveEditorConfig[typedKey] = value
    }
  }
  const editorId = useStorage(`MD__editor_id`, ``)
  saveEditorConfig({
    id: editorId.value ? Number(editorId.value) : null,
    content: JSON.stringify(reactiveEditorConfig),
  })
    .then((res: any) => {
      console.log(`同步成功`, res)
      if (res.code !== 200) {
        toast.error(`配置同步失败: ${res.msg}`)
      }
      else {
        editorId.value = res.data
        toast.success(`配置同步成功`)
      }
    })
}

// 递归排序函数
function sortDocuments(documents: PostListItem[]): PostListItem[] {
  // 构建树形结构
  const map: Record<string, PostListItem> = {}
  const roots: PostListItem[] = []

  // 初始化所有文档
  documents.forEach((doc) => {
    // 对历史记录进行排序
    if (doc.history && Array.isArray(doc.history)) {
      doc.history.sort((a: PostHistoryItem, b: PostHistoryItem) => (a.sort || 0) - (b.sort || 0))
    }
    map[doc.id] = doc
  })

  // 构建父子关系
  documents.forEach((doc) => {
    if (doc.parentId === null) {
      roots.push(doc)
    }
    else {
      const parent = map[doc.parentId]
      if (parent) {
        if (!parent.children) {
          parent.children = []
        }
        parent.children.push(doc)
      }
    }
  })

  // 递归排序函数
  function sortChildren(docs: PostListItem[]) {
    docs.sort((a, b) => (a.sort || 0) - (b.sort || 0))
    docs.forEach((doc) => {
      if (doc.children && doc.children.length > 0) {
        sortChildren(doc.children)
      }
    })
  }

  // 对根节点和子节点进行排序
  roots.sort((a, b) => (a.sort || 0) - (b.sort || 0))
  roots.forEach((root) => {
    if (root.children && root.children.length > 0) {
      sortChildren(root.children)
    }
  })

  return roots
}

// 将树形结构展平为一级数组
function flattenDocuments(documents: PostListItem[]): PostListItem[] {
  const result: PostListItem[] = []

  function traverse(docs: PostListItem[]) {
    docs.forEach((doc) => {
      // 保留原始文档信息
      const flatDoc = { ...doc }
      // 删除children属性，因为我们只需要一级结构
      delete flatDoc.children
      result.push(flatDoc)

      // 递归处理子文档
      if (doc.children && doc.children.length > 0) {
        traverse(doc.children)
      }
    })
  }

  traverse(documents)
  return result
}

function handlePullContent() {
  console.log(`handlePullContent`)
  isOpenConfirmPullContentDialog.value = true
}
function confirmHandlePullContent() {
  console.log(`confirmHandlePullContent`)
  getDocments({ pageSize: 100, pageNum: 1 }).then((res: any) => {
    console.log(`获取文档成功`, res)
    if (res.code === 200) {
      const sortedDocuments = sortDocuments(res.rows)
      const flattenedDocuments = flattenDocuments(sortedDocuments)
      console.log(`排序后的文档:`, sortedDocuments)
      console.log(`展平后的一级文档:`, flattenedDocuments)
      const defaultContent = flattenedDocuments.find((doc: PostListItem) => !doc.collapsed)
      if (defaultContent) {
        const __editor_content = useStorage(`__editor_content`, ``)
        __editor_content.value = defaultContent?.content || flattenedDocuments[0]?.content || ``
        // 这里可以处理排序后的文档
        const contents = useStorage<PostListItem[]>(`MD__posts`, [])
        contents.value = flattenedDocuments.map((doc) => {
          return {
            ...doc,
            createDatetime: dayjs(doc.createTime).format(`YYYY-MM-DD HH:mm:ss`),
            updateDatetime: dayjs(doc.updateTime).format(`YYYY-MM-DD HH:mm:ss`),
            history: doc.history.map((history) => {
              return {
                ...history,
                datetime: dayjs(history.createTime).format(`YYYY-MM-DD HH:mm:ss`),
              }
            }),
          }
        })
        // 直接刷新页面
        window.location.reload()
      }
    }
    else {
      toast.error(`获取文档失败: ${res.msg}`)
    }
  })
}
function confirmHandlePullConfig() {
  console.log(`confirmHandlePullConfig`)
  const editorId = useStorage(`MD__editor_id`, ``)
  getEditorConfig(editorId.value).then(async (res: any) => {
    if (res.code === 200) {
      try {
        reactiveEditorConfig = JSON.parse(res.data.content) as EditorConfig
        isOpenConfirmPullConfigDialog.value = false
        for (const key in reactiveEditorConfig) {
          if (Object.prototype.hasOwnProperty.call(reactiveEditorConfig, key)) {
            const typedKey = key as keyof EditorConfig
            const storageItem = useStorage(key, reactiveEditorConfig[typedKey])
            storageItem.value = reactiveEditorConfig[typedKey]
            console.log(`key`, key, `value`, reactiveEditorConfig[typedKey])
          }
        }
        // 直接刷新页面
        window.location.reload()
      }
      catch (e) {
        console.log(`配置解析失败`, e)
      }
      toast.success(`拉取成功`)
    }
    else {
      toast.error(`拉取失败: ${res.msg}`)
    }
  })
}
function handlePullConfig() {
  console.log(`handlePullConfig`)
  isOpenConfirmPullConfigDialog.value = true
}
</script>

<template>
  <div class="flex items-center justify-between">
    <Menubar>
      <MenubarMenu>
        <MenubarTrigger>
          <div class="sync-button cursor-pointer">
            同步
          </div>
        </MenubarTrigger>
        <MenubarContent align="start">
          <MenubarItem>
            <span class="cursor-pointer" @click="handlePullContent">
              同步文档
            </span>
          </MenubarItem>
          <MenubarItem>
            <span class="cursor-pointer" @click="handlePullConfig">
              同步配置
            </span>
          </MenubarItem>
        </MenubarContent>
      </MenubarMenu>
      <MenubarMenu>
        <MenubarTrigger>
          <div class="sync-button cursor-pointer">
            上传
          </div>
        </MenubarTrigger>
        <MenubarContent align="start">
          <MenubarItem>
            <span class="cursor-pointer" @click="handleSyncContent">
              上传文档
            </span>
          </MenubarItem>
          <MenubarItem>
            <span class="cursor-pointer" @click="handleSyncConfig">
              上传配置
            </span>
          </MenubarItem>
        </MenubarContent>
      </MenubarMenu>
    </Menubar>
    <Button v-if="!isLogin" variant="outline" class="ml-2 mr-2" @click="handleLogin">
      登录
    </Button>
    <Button v-else variant="outline" class="ml-2" @click="handleLogout">
      退出登录
    </Button>
    <LoginDialog :visible="loginDialogVisible" @close="loginDialogVisible = false" @login-success="handleLoginSuccess" />
    <AlertDialog v-model:open="isOpenConfirmPullContentDialog">
      <AlertDialogContent>
        <AlertDialogHeader>
          <AlertDialogTitle>提示</AlertDialogTitle>
          <AlertDialogDescription>
            请确认本地内容已经上传至服务器，是否继续同步？
          </AlertDialogDescription>
        </AlertDialogHeader>
        <AlertDialogFooter>
          <AlertDialogCancel>取消</AlertDialogCancel>
          <AlertDialogAction @click="confirmHandlePullContent">
            确认
          </AlertDialogAction>
        </AlertDialogFooter>
      </AlertDialogContent>
    </AlertDialog>
    <AlertDialog v-model:open="isOpenConfirmPullConfigDialog">
      <AlertDialogContent>
        <AlertDialogHeader>
          <AlertDialogTitle>提示</AlertDialogTitle>
          <AlertDialogDescription>
            请确认本地配置已经上传至服务器，是否继续同步？
          </AlertDialogDescription>
        </AlertDialogHeader>
        <AlertDialogFooter>
          <AlertDialogCancel>取消</AlertDialogCancel>
          <AlertDialogAction @click="confirmHandlePullConfig">
            确认
          </AlertDialogAction>
        </AlertDialogFooter>
      </AlertDialogContent>
    </AlertDialog>
  </div>
</template>

<style lang="less">
.sync-button {
  cursor: pointer;
}
</style>
