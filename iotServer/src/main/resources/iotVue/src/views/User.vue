<template>
  <Table :util="{
    httpUrl: '/user', //与CityController有关
    id: '主键',
    username: '用户名',
    password: '密码',
    user: '昵称',
    status: '身份//option',
    state: '审核状态//option',
    mobile: '手机',
    photo: '头像//file',
  }"></Table>
</template>

<script>
export default {

}
</script>

<style scoped>

</style>