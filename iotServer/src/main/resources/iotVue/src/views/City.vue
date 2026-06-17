<template>
  <Table :util="{
    httpUrl: '/city', //与CityController有关
    id: '主键',
    city: '行政区',
    address: '城市编号',
  }"></Table>
</template>

<script>
export default {

}
</script>

<style scoped>

</style>