<template>
  <Table :util="{
    httpUrl: '/industry', //与IndustryController有关
    id: '主键',
    industry: '所属行业//option', // 第一个/是分隔符，第二个/后是地址
    title: '标题',
    content: '介绍内容',
    logo: '宣传图//file',
    ctime: '发布时间/-1', // 时间不允许修改
  }" :headhide="headhide">
    <el-button type="primary" plain v-if="status=='租户'" @click="myfresh()">刷新</el-button>

  </Table>
</template>

<script>
export default {
  data() {return { // 定义自己的变量
    status: localStorage.getItem('status'),
    headhide: '',
  }},
  mounted() { // 当前页面的主函数，==仅作内容比较，===作内容和数据类型比较
    alert(this.status)
    if (this.status === '租户') {
      this.headhide = 123
    }
  },
  methods: { // 定义自己的函数
    myfresh() {
      window.location.reload() //调用原生js实现网页刷新
    }
  }
}
</script>

<style scoped>

</style>