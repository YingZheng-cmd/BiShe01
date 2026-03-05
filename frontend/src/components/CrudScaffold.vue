<template>
  <el-card>
    <div style="margin-bottom: 12px; display: flex; justify-content: space-between">
      <span>{{ title }}</span>
      <el-button type="primary" @click="openCreate">新增</el-button>
    </div>
    <el-table :data="records" border>
      <el-table-column prop="id" label="ID" width="70" />
      <el-table-column v-for="f in fields" :key="f.prop" :prop="f.prop" :label="f.label" />
      <el-table-column label="操作" width="180">
        <template #default="scope">
          <el-button size="small" @click="openEdit(scope.row)">编辑</el-button>
          <el-button size="small" type="danger" @click="remove(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination
      style="margin-top: 12px"
      background
      layout="prev, pager, next, total"
      :total="total"
      :page-size="pageSize"
      :current-page="pageNum"
      @current-change="changePage"
    />
  </el-card>

  <el-dialog v-model="showDialog" :title="editingId ? '编辑' : '新增'">
    <el-form label-width="120px">
      <el-form-item v-for="f in fields" :key="f.prop" :label="f.label">
        <el-input v-model="form[f.prop]" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="showDialog = false">取消</el-button>
      <el-button type="primary" @click="submit">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getPage, createOne, updateOne, deleteOne } from '../api/crud'

const props = defineProps({
  title: String,
  path: String,
  fields: Array
})

const records = ref([])
const total = ref(0)
const pageNum = ref(1)
const pageSize = ref(10)
const showDialog = ref(false)
const editingId = ref(null)
const form = ref({})

const loadData = async () => {
  const res = await getPage(props.path, { pageNum: pageNum.value, pageSize: pageSize.value })
  records.value = res.data.data.records || []
  total.value = res.data.data.total || 0
}

const openCreate = () => {
  editingId.value = null
  form.value = {}
  showDialog.value = true
}

const openEdit = (row) => {
  editingId.value = row.id
  form.value = { ...row }
  showDialog.value = true
}

const submit = async () => {
  if (editingId.value) {
    await updateOne(props.path, editingId.value, form.value)
  } else {
    await createOne(props.path, form.value)
  }
  ElMessage.success('操作成功')
  showDialog.value = false
  await loadData()
}

const remove = async (id) => {
  await deleteOne(props.path, id)
  ElMessage.success('删除成功')
  await loadData()
}

const changePage = (p) => {
  pageNum.value = p
  loadData()
}

onMounted(loadData)
</script>
