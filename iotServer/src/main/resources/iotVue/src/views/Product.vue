<template>
  <Table :util="{
    httpUrl: '/product', //与ProductController有关
    id: '主键',
    product: '产品名称',
    // 访问地址是外键地址?key=外键名
    city: '所属行政区//cid?key=city',
    user: '所属租户//uid?key=user',
    devip: '硬件ip地址',
    // clientid: 'mqtt设备id', // 应该讲不到  物联网通信协议
    ctime: '创建时间/-1', //  /-1 不允许修改
  }"></Table>
</template>

<script>
export default {

}
</script>

<style scoped>

</style>