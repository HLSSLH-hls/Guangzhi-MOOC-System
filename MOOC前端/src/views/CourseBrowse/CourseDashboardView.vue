<template>
  <div class="dashboard">
    <div class="left-pane">
      <div ref="mainChart" class="chart-box">
        <div class="chart-inner"></div>
      </div>
    </div>
    <div class="right-pane">
      <div
          v-for="(chart, index) in sideCharts"
          :key="index"
          class="chart-box small"
          @click="swapWithMain(index)"
          :ref="'sideChart' + index"
          ref-in-for
      >
        <div class="chart-inner"></div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts';
import request from "@/utils/request";

export default {
  data() {
    return {

      courseInfo:localStorage.getItem("courseInfo")?JSON.parse(localStorage.getItem("courseInfo"))[this.$route.params.courseId]:{},
      chartInstances: {
        main: null,
        side0: null,
        side1: null,
      },
      chartOptions: [
        {
          title: { text: '课程评分分布图',
            left: 'center',
            top: '10',
            textStyle: {
              fontSize: 20,
              fontWeight: 'bold',
              color: '#316d39'
            }},
          xAxis: { type: 'category', data: ['1分', '2分', '3分','4分','5分'] },
          yAxis: { type: 'value' },
          series: [{ type: 'bar', data: [4,1,2,6,3] ,color:'rgba(230,162,16,0.56)'}],

        },
        {
          title: { text: '图表 B' },
          xAxis: { type: 'category', data: ['Jan', 'Feb', 'Mar'] },
          yAxis: { type: 'value' },
          series: [{ type: 'line', data: [5, 15, 25] }],
        },
        {
          title: { text: '图表 C' },
          series: [
            {
              type: 'pie',
              radius: '50%',
              data: [
                { value: 40, name: 'A' },
                { value: 30, name: 'B' },
                { value: 30, name: 'C' },
              ],
            },
          ],
        },


      ],
      mainChartIndex: 0,
      sideChartIndices: [1, 2],
    };
  },
  computed: {
    sideCharts() {
      return this.sideChartIndices.map(index => this.chartOptions[index]);
    },
  },
  mounted() {
    this.load()
    this.$nextTick(() => {
      this.initCharts();
    });
  },
  methods: {
    load(){

      request.get(`metrics/stats/course/${this.courseInfo.courseVersionId}`).then(res => {
        if (res.code === '0') {
          const [statsByDay, typeDistr, ratingDistr] = res.data;

          // 处理课件创建时间折线图
          // const dates = statsByDay.map(item => item.create_date);
          // const counts = statsByDay.map(item => item.courseware_count);
          function fillDates(data) {
            if (!data.length) return [];

            // 把日期字符串转成时间戳，方便加减一天
            const dayMs = 24 * 60 * 60 * 1000;
            const startDate = new Date(data[0].create_date);
            const endDate = new Date(data[data.length - 1].create_date);

            const result = [];
            let currentDate = new Date(startDate);

            // 用 Map 方便快速查找
            const dataMap = new Map(data.map(item => [item.create_date, item.courseware_count]));

            while (currentDate <= endDate) {
              const dateStr = currentDate.toISOString().slice(0, 10);
              const count = dataMap.has(dateStr) ? dataMap.get(dateStr) : 0;
              result.push([dateStr, count]);
              currentDate = new Date(currentDate.getTime() + dayMs);
            }

            return result;
          }

          const seriesData = fillDates(statsByDay);
          // 修改后，加一段 tooltip 配置：
          this.chartOptions[1] = {
            title: {
              text: '课件创建时间折线图',
              left: 'center',
              top: 10,
              textStyle: { fontSize: 20, fontWeight: 'bold', color: '#316d39' }
            },
            tooltip: {
              trigger: 'axis',
              formatter: params => {
                // params 是个数组，取第一个序列的值

                const p = params[0];
                // console.log("params:",p)
                return `${p.data[0]}<br/>课件数：${p.data[1]}`;
              }
            },
            xAxis: {
              type: 'time',
              name: '日期'
            },
            yAxis: {
              type: 'value',
              name: '课件数量'
            },
            series: [{
              name: '课件数',
              type: 'line',
              data: seriesData,
              smooth: true,
              color: '#5470C6'
            }]

          };
          // 处理课件类型分布饼图
          const coursewareTypeMap = {
            VIDEO: "视频",
            AUDIO: "音频",
            PPT: "PPT演示",
            PDF: "PDF",
            Assignment: "作业",
            RichText: "富文本",
            Quiz: "测验",
            OTHER_FILE: "其它类型文件"
          };

          const pieData = typeDistr.map(item => ({
            name: coursewareTypeMap[item.type] || item.type,
            value: item.count
          }));

          this.chartOptions[2] = {
            title: { text: '课件类型分布图', left: 'center', top: 10, textStyle: { fontSize: 20, fontWeight: 'bold', color: '#316d39' } },
            tooltip: { trigger: 'item' },
            legend: { orient: 'vertical', left: 'left' },
            series: [
              {
                name: '课件类型',
                type: 'pie',
                radius: '50%',
                data: pieData,
                emphasis: {
                  itemStyle: { shadowBlur: 10, shadowOffsetX: 0, shadowColor: 'rgba(0, 0, 0, 0.5)' }
                }
              }
            ]
          };

          // 处理评分分布柱状图
          const ratings = ['1分', '2分', '3分', '4分', '5分'];
          const ratingCounts = [0, 0, 0, 0, 0];
          ratingDistr.forEach(item => {
            // item.rating是数字1-5，放到对应索引
            ratingCounts[item.rating - 1] = item.count;
          });

          this.chartOptions[0] = {
            title: { text: '课程评分分布图', left: 'center', top: 10, textStyle: { fontSize: 20, fontWeight: 'bold', color: '#316d39' } },
            xAxis: { type: 'category', data: ratings },
            yAxis: { type: 'value' ,name:"评分人数"},
            series: [{ type: 'bar', data: ratingCounts, color: 'rgba(230,162,16,0.56)' }]
          };

          // 更新所有图表
          this.chartInstances.main.setOption(this.chartOptions[this.mainChartIndex], true);
          this.sideChartIndices.forEach((idx, i) => {
            this.chartInstances['side' + i].setOption(this.chartOptions[idx], true);
          });
        }
      })


    },
    initCharts() {
      // 主图
      const mainContainer = this.$refs.mainChart.querySelector('.chart-inner');
      this.chartInstances.main = echarts.init(mainContainer);
      this.chartInstances.main.setOption(this.chartOptions[this.mainChartIndex]);

      // 小图
      this.sideChartIndices.forEach((idx, i) => {
        const refArr = this.$refs['sideChart' + i];
        if (refArr && refArr[0]) {
          const container = refArr[0].querySelector('.chart-inner');
          this.chartInstances['side' + i] = echarts.init(container);
          this.chartInstances['side' + i].setOption(this.chartOptions[idx]);
        }
      });
    },
    swapWithMain(sideIndex) {
      const temp = this.mainChartIndex;
      this.mainChartIndex = this.sideChartIndices[sideIndex];
      this.sideChartIndices.splice(sideIndex, 1, temp);

      this.chartInstances.main.setOption(this.chartOptions[this.mainChartIndex], true);
      this.chartInstances['side' + sideIndex].setOption(this.chartOptions[temp], true);
    },
  },
};
</script>

<style scoped>
.dashboard {
  display: flex;
  height: 100%;
  padding: 20px;
  box-sizing: border-box;
  background: rgba(206, 221, 212, 0.76);
  backdrop-filter: blur(12px);
  gap: 20px;
  border-radius: 16px;
}

.left-pane {
  flex: 2;
  margin-right: 20px;
}

.right-pane {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}



.chart-box {

  width:100%;
  height: 100%;
  background: rgba(235, 234, 246, 0.46);
  backdrop-filter: blur(10px);
  border-radius: 16px;
  box-sizing: border-box;
  padding: 20px;
  box-shadow: 0 4px 24px rgba(0, 0, 0, 0.1);
  transition: transform 0.2s ease;
}

.chart-box:hover {
  transform: scale(1.02);
}

.chart-box.small {
  height: calc(50% - 10px); /* 分上下两个小图，中间间隙 20px */
}

.chart-inner {
  width: 100%;
  height: 100%;
}
</style>
