import { createRouter, createWebHistory } from 'vue-router'
import Layout from '../views/Layout.vue'
import Dashboard from '../views/Dashboard.vue'
import ModulePage from '../views/ModulePage.vue'

const routes = [
  {
    path: '/',
    component: Layout,
    children: [
      { path: '', component: Dashboard },
      {
        path: 'system-user',
        component: ModulePage,
        meta: { title: '系统用户管理', path: 'system-user', fields: [
          { label: '用户名', prop: 'username' }, { label: '姓名', prop: 'realName' }, { label: '电话', prop: 'phone' }, { label: '角色', prop: 'role' }, { label: '状态', prop: 'status' }
        ] }
      },
      {
        path: 'planting-base', component: ModulePage,
        meta: { title: '种植基地管理', path: 'planting-base', fields: [
          { label: '基地名称', prop: 'baseName' }, { label: '位置', prop: 'location' }, { label: '面积', prop: 'areaSize' }, { label: '负责人', prop: 'managerName' }
        ] }
      },
      {
        path: 'aquilaria-tree', component: ModulePage,
        meta: { title: '莞香树种管理', path: 'aquilaria-tree', fields: [
          { label: '树种编码', prop: 'treeCode' }, { label: '名称', prop: 'treeName' }, { label: '品种', prop: 'variety' }, { label: '生长周期(月)', prop: 'growthCycleMonth' }
        ] }
      },
      {
        path: 'planting-batch', component: ModulePage,
        meta: { title: '种植批次管理', path: 'planting-batch', fields: [
          { label: '批次号', prop: 'batchNo' }, { label: '基地ID', prop: 'baseId' }, { label: '树种ID', prop: 'treeId' }, { label: '种植日期', prop: 'plantingDate' }, { label: '数量', prop: 'quantity' }
        ] }
      },
      {
        path: 'daily-care-record', component: ModulePage,
        meta: { title: '日常管护记录', path: 'daily-care-record', fields: [
          { label: '批次ID', prop: 'batchId' }, { label: '日期', prop: 'careDate' }, { label: '管护类型', prop: 'careType' }, { label: '材料', prop: 'materialUsed' }
        ] }
      },
      {
        path: 'pest-control-record', component: ModulePage,
        meta: { title: '病虫害防治', path: 'pest-control-record', fields: [
          { label: '批次ID', prop: 'batchId' }, { label: '日期', prop: 'recordDate' }, { label: '病虫害', prop: 'pestName' }, { label: '防治方法', prop: 'controlMethod' }
        ] }
      },
      {
        path: 'harvest-record', component: ModulePage,
        meta: { title: '采收记录', path: 'harvest-record', fields: [
          { label: '批次ID', prop: 'batchId' }, { label: '采收日期', prop: 'harvestDate' }, { label: '采收量', prop: 'harvestQuantity' }, { label: '质量等级', prop: 'qualityGrade' }
        ] }
      },
      {
        path: 'processing-record', component: ModulePage,
        meta: { title: '加工处理', path: 'processing-record', fields: [
          { label: '采收ID', prop: 'harvestId' }, { label: '日期', prop: 'processDate' }, { label: '类型', prop: 'processType' }, { label: '投入量', prop: 'inputQuantity' }, { label: '产出量', prop: 'outputQuantity' }
        ] }
      },
      {
        path: 'warehouse-info', component: ModulePage,
        meta: { title: '仓储信息', path: 'warehouse-info', fields: [
          { label: '仓库编码', prop: 'warehouseCode' }, { label: '产品名', prop: 'productName' }, { label: '库存', prop: 'stockQuantity' }, { label: '状态', prop: 'status' }
        ] }
      },
      {
        path: 'sales-record', component: ModulePage,
        meta: { title: '销售记录', path: 'sales-record', fields: [
          { label: '销售单号', prop: 'salesNo' }, { label: '客户', prop: 'customerName' }, { label: '销售日期', prop: 'salesDate' }, { label: '数量', prop: 'salesQuantity' }, { label: '总金额', prop: 'totalAmount' }
        ] }
      }
    ]
  }
]

export default createRouter({
  history: createWebHistory(),
  routes
})
