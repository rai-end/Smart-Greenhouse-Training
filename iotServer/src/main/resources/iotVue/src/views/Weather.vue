<template>
  <div style="padding: 20px;">
    <div class="city-select-container">
      <label for="citySelect">选择城市：</label>
      <select id="citySelect" v-model="selectedCity" @change="changeCity">
        <option v-for="city in cities" :key="city.id" :value="city.address">
          {{ city.city }}
        </option>
      </select>
    </div>
    <div id="main" style="width: 600px; height: 400px">

    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      cities: [],
      selectedCity: '',
      myChart: null
    }
  },
  async mounted() {
    // 获取城市列表
    await this.getCities();
    // 初始化图表
    this.initChart();
    // 默认加载第一个城市的天气
    if (this.cities.length > 0) {
      // 验证第一个城市的address是否为数字
      if (/^\d+$/.test(this.cities[0].address)) {
        this.selectedCity = this.cities[0].address;
        await this.loadWeatherData();
      } else {
        // 如果第一个城市的address不是数字，查找第一个有效的城市
        const validCity = this.cities.find(city => /^\d+$/.test(city.address));
        if (validCity) {
          this.selectedCity = validCity.address;
          await this.loadWeatherData();
        }
      }
    }
  },
  methods: {
    async getCities() {
      try {
        this.cities = await this.$httpUrl('/city/get');
      } catch (error) {
        console.error('获取城市列表失败:', error);
      }
    },
    initChart() {
      this.myChart = this.$echarts.init(document.getElementById('main'));
    },
    async changeCity() {
      if (this.selectedCity) {
        // 验证selectedCity是否为数字
        if (!/^\d+$/.test(this.selectedCity)) {
          alert('该城市的地址代码无效，无法获取天气数据！');
          // 清空选择，让用户重新选择
          this.selectedCity = '';
          return;
        }
        await this.loadWeatherData();
      }
    },
    async loadWeatherData() {
      try {
        var record = await this.$httpUrl('/weather/today?cityCode=' + this.selectedCity);
        console.log(record);
        
        // 指定图表的配置项和数据
        var option = {
          title: {
            text: '未来一周气温变化'
          },
          tooltip: {
            trigger: 'axis'
          },
          legend: {},
          toolbox: {
            show: true,
            feature: {
              dataZoom: {
                yAxisIndex: 'none'
              },
              dataView: { readOnly: false },
              magicType: { type: ['line', 'bar'] },
              restore: {},
              saveAsImage: {}
            }
          },
          xAxis: [{
            type: 'category',
            boundaryGap: false,
            data: record.statusList
          },{
            type: 'category',
            boundaryGap: false,
            data: record.timeList
          }],
          yAxis: {
            type: 'value',
            axisLabel: {
              formatter: '{value} °C'
            }
          },
          series: [
            {
              name: '高温',
              type: 'line',
              data: record.highList,
              markPoint: {
                data: [
                  { type: 'max', name: 'Max' },
                  { type: 'min', name: 'Min' }
                ]
              },
            },
            {
              name: '低温',
              type: 'line',
              data: record.lowList,
            }
          ]
        };

        // 使用刚指定的配置项和数据显示图表。
        this.myChart.setOption(option);
      } catch (error) {
        console.error('获取天气数据失败:', error);
      }
    }
  }
}
</script>

<style scoped>
/* 城市选择容器样式 */
.city-select-container {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  gap: 10px;
}

/* 标签样式 */
.city-select-container label {
  font-size: 16px;
  font-weight: 500;
  color: #333;
}

/* 下拉框样式 */
.city-select-container select {
  width: 200px;
  height: 36px;
  padding: 0 12px;
  font-size: 14px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background-color: #fff;
  color: #606266;
  outline: none;
  transition: border-color 0.2s, box-shadow 0.2s;
}

/* 下拉框悬停效果 */
.city-select-container select:hover {
  border-color: #c6e2ff;
}

/* 下拉框聚焦效果 */
.city-select-container select:focus {
  border-color: #409eff;
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

/* 下拉选项样式 */
.city-select-container select option {
  padding: 8px 12px;
  font-size: 14px;
  color: #606266;
  background-color: #fff;
}

/* 下拉选项悬停效果 */
.city-select-container select option:hover {
  background-color: #ecf5ff;
  color: #409eff;
}
</style>