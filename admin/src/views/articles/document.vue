<template>
  <div class="app-container">
    <!-- 搜索表单 -->
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
      <el-form-item label="标题" prop="title">
        <el-input v-model="queryParams.title" placeholder="请输入标题" clearable @keyup.enter="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作栏 -->
    <el-row :gutter="10" class="mb8">
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <!-- 文档表格 -->
    <el-table v-loading="loading" :data="documentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="标题" prop="title" />
      <el-table-column label="父标题" prop="parentTitle" >
        <template #default="scope">
          <span>{{ scope.row.parentTitle || '无' }}</span>

        </template>
      </el-table-column>
      <el-table-column label="创建人" prop="createByName" />
      <el-table-column label="创建时间" prop="createTime">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新人" prop="updateByName" />
      <el-table-column label="更新时间" prop="updateTime">
        <template #default="scope">
          <span>{{ parseTime(scope.row.updateTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="160">
        <template #default="scope">
          <el-button link type="info" icon="View" @click="handleHistory(scope.row)">查看历史版本</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />


    <!-- 历史版本弹窗 -->
    <el-dialog title="历史版本" v-model="historyOpen" width="600px" append-to-body>
      <el-table :data="historyList">
        <el-table-column label="标题" prop="title" />
        <el-table-column label="父标题" prop="parentTitle" >
        <template #default="scope">
          <span>{{ scope.row.parentTitle || '无' }}</span>
        </template>
      </el-table-column>
        <el-table-column label="创建时间" prop="createTime">
          <template #default="scope">
            <span>{{ parseTime(scope.row.createTime) }}</span>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="historyOpen = false">关 闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Document">
import { ref, reactive, toRefs, getCurrentInstance } from 'vue'
import { listDocument, updateDocument, getHistory } from '@/api/articles/document'
import { parseTime } from '@/utils/mdcms'

const { proxy } = getCurrentInstance()

const documentList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const historyOpen = ref(false)
const historyList = ref([])

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: '',         // 初始化为''
    catalogName: ''    // 初始化为''
  },
  rules: {
    title: [{ required: true, message: "标题不能为空", trigger: "blur" }],
    catalogId: [{ required: true, message: "分组ID不能为空", trigger: "blur" }],
    content: [{ required: true, message: "内容不能为空", trigger: "blur" }]
  }
})

const { queryParams, form, rules } = toRefs(data)

function getList() {
  loading.value = true
  listDocument(queryParams.value).then(response => {
    console.log(response)
    documentList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

function cancel() {
  open.value = false
  reset()
}

function reset() {
  form.value = {
    id: undefined,
    title: undefined,
    catalogId: undefined,
    content: undefined
  }
  proxy.resetForm('documentRef')
}

function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

function resetQuery() {
  proxy.resetForm('queryRef')
  handleQuery()
}


function submitForm() {
  proxy.$refs["documentRef"].validate(valid => {
    if (valid) {
      updateDocument(form.value).then(response => {
        proxy.$modal.msgSuccess("修改成功")
        open.value = false
        getList()
      })
    }
  })
}

function handleHistory(row) {
  getHistory(row.id).then(response => {
    historyList.value = response.data
    historyOpen.value = true
  })
}

function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length === 1
  multiple.value = !selection.length
}

getList()
</script>
