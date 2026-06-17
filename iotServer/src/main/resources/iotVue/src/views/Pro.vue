<template>
  <div>
    <div class="headline">设备接入流程概览</div>
    <div class="group">
      <div class="cell" v-for="(item,i) in steps">
        <div class="left">0{{ i+1 }}</div>
        <div class="right">
          <div class="title">{{ item[0] }}</div>
          <div class="content">{{ item[1] }}</div>
        </div>
      </div>
    </div>
<!--id起名字是原生标签起名字的方式，vue推荐使用ref给标签起名字-->
    <Table ref="table" :util="{
    httpUrl: '/product', //与ProductController有关
    params: '/pro?uid='+uid,
    product: '产品名称',
    // 访问地址是外键地址?key=外键名
    city: '所属行政区//cid?key=city',
    // user: '所属租户//uid?key=user',
    devip: '硬件ip地址',
    // clientid: 'mqtt设备id', // 应该讲不到  物联网通信协议
    ctime: '创建时间/-1', //  /-1 不允许修改
  }" :default="{ uid }">
      <el-button type="primary" @click="detail()">实例详情</el-button>
    </Table>

  </div>
</template>

<script>
export default {
  data() {return {
    uid: localStorage.getItem('uid'),
    steps: [['创建产品', '产品是设备的容器'],
      ['创建设备', '添加自己需要购买的设备组装产品'],
      ['设备端控制', '从产品进入设备端控制'],
      ['查看上报数据', '传感器数据会实时上传到产品设备端']
    ]
  }},
  methods: {
    async detail() {
      var row = this.$refs.table.row
      if (!row) {
        return alert('请先选择一行数据')
      }
      if (!row.devip) {
        return alert('请先设置物联网设备ip地址')
      }
      alert('请继续')
      // 设法让Java连接设备python
      // 前端连Java，Java连Python
      var record = await this.$httpUrl('/api/javaip?devip='+row.devip)
      if (record.code === 1) {
        localStorage.setItem('pid',row.id)
        localStorage.setItem('product',row.product)
        localStorage.setItem('devip',row.devip)
        localStorage.setItem('city',row.city)
        this.$router.push({
          path:'/detail',
          query:{
            pid:row.id,
            product:row.devip,
            city:row.city
          }
        })
      } else {
        alert(record.msg)
      }

    }
  }
}
</script>


<style scoped>
.headline{
  font-size: 19px;
  font-style: italic;
  line-height: 40px;
  padding: 5px;
}
.group{
  overflow: hidden;
  padding: 5px;
  margin-bottom: 5px;
}
.cell{
  overflow: hidden;
  width: 200px;
  height: 60px;
  float: left;
  margin-right: 20px;
}
.left{
  float: left;
  font-size: 24px;
  line-height: 35px;
  width: 40px;
  color: #409EFF;
  text-align: center;
  font-style: italic;
  padding-right: 5px;
  padding-left: 5px;
}
.right{
  overflow: hidden;
}
.title{
  font-size: 16px;
  font-style: italic;
}
.content{
  margin-top: 3px;
  font-size: 14px;
}
</style>