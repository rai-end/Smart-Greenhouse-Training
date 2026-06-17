<template>
  <Table :util="{
    httpUrl: '/device', //与DeviceController有关
    // 写params我们就可以加上二级地址
    params: status==='租户'?('/mydev?uid='+uid):'',
    device: '设备名称',
    idcard: '设备唯一标识/-1',
    category: '设备类型//cid?key=category',
    product: '所属产品//pid?'+(status==='租户'?'uid='+uid:'key=product'),
    ctime: '创建时间/-1', //  /-1 不允许修改
  }"></Table>
</template>

<script>
export default {
  data() {return {
    uid: localStorage.getItem('uid'),
    status: localStorage.getItem('status')
  }}
}
</script>

<style scoped>

</style>