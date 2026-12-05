<template>
  <div class="admin-dashboard">
    <div class="top-summary">
      <div v-for="(item, index) in summaryStats" :key="index" class="summary-box">
        <div class="summary-title">{{ item.label }}</div>
        <div class="summary-value">{{ item.value }}</div>
      </div>
    </div>

    <div class="chart-area">
      <select v-if="user.usercategory !== 'Manager'" v-model="currentMetrics" @change="updateChart" >
        <option value="likes">点赞数</option>
        <option value="favorites">收藏数</option>
        <option value="ratings">评分</option>
        <option value="views">浏览量</option>
      </select>
      <div class="main-chart" ref="mainChart">
        <div class="chart-inner"></div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts';
import request from "@/utils/request";


export default {
  name: 'AdminDashboardView',

  data() {
    return {
      user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
      summaryStats: [
        {label: 'MOOC 总人数', value: 15000},
        {label: '总课程数', value: 120},
        {label: '教师数量', value: 300},
        {label: '总访问量', value: 987654},
        {label: '评分均值', value: 4.3},
      ],
      currentMetrics:"likes",
      chartDataMap: {},
      chartInstance: null,
      chartOptionsByUserType: {
        Manager:
        //  {
        //   backgroundColor: '#0a0a1a', // 深蓝接近黑色，压抑底色
        //   title: {
        //     text: '课程分类权重图',
        //     left: 'center',
        //     textStyle: {
        //       color: '#ccc',
        //       fontWeight: 'lighter',
        //       fontSize: 24,
        //       fontStyle: 'italic'
        //     }
        //   },
        //   tooltip: {
        //     trigger: 'item',
        //     triggerOn: 'mousemove',
        //     formatter: function(params) {
        //       const tags = params.data.tags ? params.data.tags.join(', ') : '无标签';
        //       return `${params.name}<br/>课程数量: ${params.value}<br/>标签: ${tags}`;
        //     }
        //   },
          // series: [{
          //   type: 'tree',
          //   data:  [
          //     {
          //       name: '计算机科学',
          //       value: 80,
          //       tags: ['基础', '理论'],
          //       children: [
          //         {
          //           name: '人工智能',
          //           value: 40,
          //           tags: ['机器学习', '深度学习'],
          //           children: [
          //             { name: '机器学习', value: 25, tags: ['监督学习', '无监督学习'] },
          //             { name: '深度学习', value: 15, tags: ['神经网络', '卷积网络'] }
          //           ]
          //         },
          //         {
          //           name: '算法与数据结构',
          //           value: 20,
          //           tags: ['排序', '图论'],
          //           children: [
          //             { name: '排序算法', value: 10, tags: ['快速排序', '归并排序'] },
          //             { name: '图算法', value: 10, tags: ['最短路径', '最大流'] }
          //           ]
          //         },
          //         {
          //           name: '计算机系统',
          //           value: 20,
          //           tags: ['操作系统', '网络'],
          //           children: [
          //             { name: '操作系统', value: 10, tags: ['进程', '内存管理'] },
          //             { name: '计算机网络', value: 10, tags: ['TCP/IP', 'HTTP'] }
          //           ]
          //         }
          //       ]
          //     },
          //     {
          //       name: '数学',
          //       value: 50,
          //       tags: ['基础', '抽象'],
          //       children: [
          //         {
          //           name: '离散数学',
          //           value: 30,
          //           tags: ['组合数学', '图论'],
          //           children: [
          //             { name: '组合数学', value: 15, tags: ['排列', '组合'] },
          //             { name: '图论', value: 15, tags: ['连通性', '图染色'] }
          //           ]
          //         },
          //         {
          //           name: '概率论',
          //           value: 20,
          //           tags: ['统计', '随机过程'],
          //           children: [
          //             { name: '概率基础', value: 10, tags: ['条件概率', '全概率'] },
          //             { name: '统计学', value: 10, tags: ['估计', '假设检验'] }
          //           ]
          //         }
          //       ]
          //     },
          //     {
          //       name: '心理学',
          //       value: 30,
          //       tags: ['认知', '行为'],
          //       children: [
          //         {
          //           name: '认知心理学',
          //           value: 20,
          //           tags: ['记忆', '感知'],
          //           children: [
          //             { name: '记忆', value: 10, tags: ['短时记忆', '长时记忆'] },
          //             { name: '感知', value: 10, tags: ['视觉', '听觉'] }
          //           ]
          //         },
          //         {
          //           name: '行为心理学',
          //           value: 10,
          //           tags: ['条件反射', '学习'],
          //         }
          //       ]
          //     }
          //   ], // 这里传入后端处理好的树形数据
          //   top: '10%',
          //   left: '5%',
          //   bottom: '20%',
          //   right: '20%',
          //   symbolSize: function(node) {
          //     // 让节点大小带有一定动态感，同时映射课程数量
          //     return 10 + Math.log(node.value + 1) * 8;
          //   },
          //   initialTreeDepth: 2,
          //   roam: true,
          //   label: {
          //     position: 'left',
          //     verticalAlign: 'middle',
          //     align: 'right',
          //     fontSize: 14,
          //     color: '#aaa',
          //     fontStyle: 'italic'
          //   },
          //   leaves: {
          //     label: {
          //       position: 'right',
          //       verticalAlign: 'middle',
          //       align: 'left',
          //       color: '#eee',
          //       fontWeight: 'bold'
          //     }
          //   },
          //   edgeShape: 'cubicBezier',
          //   edgeForkPosition: '50%',
          //   expandAndCollapse: true,
          //   animationDuration: 750,
          //   lineStyle: {
          //     color: 'rgba(100, 100, 150, 0.4)',
          //     width: 2
          //   },
          //   emphasis: {
          //     focus: 'descendant',
          //     label: {
          //       color: '#fff',
          //       fontWeight: 'bold'
          //     }
          //   },
          //   itemStyle: {
          //     color: function(node) {
          //       // 节点颜色根据课程数量映射，带点冷暖过渡
          //       const maxVal = 100; // 估计最大值，根据实际调整
          //       const val = Math.min(node.value, maxVal);
          //       const t = val / maxVal;
          //       // 颜色渐变：从深紫色(#3e1f47)到苍蓝(#4a89dc)
          //       return `rgba(${62 + t * (74 - 62)}, ${31 + t * (137 - 31)}, ${71 + t * (220 - 71)}, 0.8)`;
          //     }
          //   }
          // }],
    {
      backgroundColor: 'rgba(189,189,212,0.61)', // 深邃暗夜蓝，压抑而神秘
          title: {
      text: '课程分类权重力图（已发布课程）',
          left: 'center',
          textStyle: {
        color: '#bbb',
            fontWeight: 'lighter',
            fontSize: 26,
            fontStyle: 'italic',
            shadowColor: 'rgba(255,255,255,0.15)',
            shadowBlur: 10,
      }
    },
      tooltip: {
        formatter: function(params) {
          const tags = params.data.tags ? params.data.tags.join(', ') : '无标签';
          return `<strong>${params.name}</strong><br/>课程数量: ${params.value}<br/>标签: ${tags}`;
        }
      },
      legend: {
        data: ['一级', '二级'],
            bottom: 10,
            textStyle: { color: '#888' }
      },
      series: [
        {
          name: '课程分类力图',
          type: 'graph',
          layout: 'force',
          roam: true,
          focusNodeAdjacency: true, // 鼠标悬浮高亮相邻边和节点
          force: {
            repulsion: 450,
            edgeLength: 120,
            gravity: 0.2,
            layoutAnimation: true,
          },
          categories: [
            { name: '一级', itemStyle: { color: '#8e44ad' } },  // 紫色调
            { name: '二级', itemStyle: { color: '#2980b9' } }   // 深蓝调
          ],
          data: [
            {
              name: '计算机科学',
              value: 80,
              symbolSize: 80,
              tags: ['基础', '理论'],
              category: 0,
              itemStyle: { color: 'rgba(142,68,173,0.85)' },
              label: { fontWeight: 'bold', fontSize: 18, color: '#ddd' }
            },
            {
              name: '人工智能',
              value: 40,
              symbolSize: 40,
              tags: ['机器学习', '深度学习'],
              category: 1,
              itemStyle: { color: 'rgba(41,128,185,0.85)' },
              label: { fontWeight: 'bold', fontSize: 14, color: '#eee' }
            },
            {
              name: '机器学习',
              value: 25,
              symbolSize: 25,
              tags: ['监督学习', '无监督学习'],
              category: 1,
              itemStyle: { color: 'rgba(41,128,185,0.7)' },
              label: { fontSize: 12, color: '#bbb' }
            },
            {
              name: '深度学习',
              value: 15,
              symbolSize: 15,
              tags: ['神经网络', '卷积网络'],
              category: 1,
              itemStyle: { color: 'rgba(41,128,185,0.7)' },
              label: { fontSize: 12, color: '#bbb' }
            },
            {
              name: '算法与数据结构',
              value: 20,
              symbolSize: 20,
              tags: ['排序', '图论'],
              category: 1,
              itemStyle: { color: 'rgba(41,128,185,0.75)' },
              label: { fontSize: 13, color: '#ccc' }
            },
            {
              name: '排序算法',
              value: 10,
              symbolSize: 10,
              tags: ['快速排序', '归并排序'],
              category: 1,
              itemStyle: { color: 'rgba(41,128,185,0.6)' },
              label: { fontSize: 11, color: '#999' }
            },
            {
              name: '图算法',
              value: 10,
              symbolSize: 10,
              tags: ['最短路径', '最大流'],
              category: 1,
              itemStyle: { color: 'rgba(41,128,185,0.6)' },
              label: { fontSize: 11, color: '#999' }
            }
          ],
          links: [
            { source: '计算机科学', target: '人工智能' },
            { source: '人工智能', target: '机器学习' },
            { source: '人工智能', target: '深度学习' },
            { source: '计算机科学', target: '算法与数据结构' },
            { source: '算法与数据结构', target: '排序算法' },
            { source: '算法与数据结构', target: '图算法' }
          ],
          label: {
            show: true,
            formatter: '{b}',
            position: 'right',
            fontStyle: 'italic',
            fontWeight: 'lighter',
            color: '#ccc',
            shadowColor: 'rgba(0,0,0,0.6)',
            shadowBlur: 3,
            textBorderColor: 'rgba(0,0,0,0.3)',
            textBorderWidth: 2
          },
          lineStyle: {
            color: 'rgba(255,255,255,0.1)',
            width: 1,
            curveness: 0.3
          },
          emphasis: {
            focus: 'adjacency',
            lineStyle: { width: 3, color: 'rgba(255,255,255,0.5)' },
            itemStyle: { color: '#f39c12' },
            label: { color: '#fff', fontWeight: 'bold' }
          }
        }
      ]
    },

        Teacher: { /* 教师用的 ECharts 配置 */
          title: {
            text: '课程互动指标排名',
            left: 'center',
            textStyle: {
              fontSize: 20,
              fontWeight: 'bold'
            }
          },
          tooltip: {},
          legend: {
            data: [],
            top: '10%'
          },
          toolbox: {
            feature: {
              saveAsImage: {}
            }
          },
          dataset: {
            source: []
          },
          xAxis: {type: 'category', axisLabel: {
              rotate: 12
            }},
          yAxis: {},
          series: []

        },
        Learner: { /* 学生用的 ECharts 配置 */

          title: {
            text: '课程互动指标排名',
            left: 'center',
            textStyle: {
              fontSize: 20,
              fontWeight: 'bold'
            }
          },
          tooltip: {},
          legend: {
            data: [],
            top: '10%'
          },
          toolbox: {
            feature: {
              saveAsImage: {}
            }
          },
          dataset: {
            source: []
          },
          xAxis: {type: 'category'},
          yAxis: {},
          series: []
        }
      }
    }
  },

  mounted() {
    this.load()
    this.initChart();

  },
  methods: {
    load(){
      this.user = JSON.parse(localStorage.getItem("user"))

      request.get(`metrics/rankings/${this.user.id}/${this.user.usercategory}`).then(res=>{
        console.log("ranking:",res.data);
        if(res.code === '0'){
          this.chartDataMap = res.data
          if(this.user.usercategory !== 'Manager'){
            this.updateChart();
          }
          else{
            request.get(`metrics/stats/course_category`).then(res=>{
                console.log("course_category_metrics",res.data)
              // 基础配置模板
              const baseOptions = {
                backgroundColor: 'rgba(7,7,29,0.88)',
                title: {
                  text: '课程分类权重力图（已发布课程）',
                  left: 'center',
                  textStyle: {
                    color: '#bebfb8',
                    fontWeight: 'bolder',
                    fontSize: 26,
                    shadowColor: 'rgba(255,255,255,0.15)',
                    shadowBlur: 10,
                  }
                },
                tooltip: {

                  formatter: function(params) {

                    const tags = params.data.tags ? params.data.tags.join(', ') : '无标签';
                    return `<strong>${params.name}</strong></br>课程数量: ${params.value}`;
                  }
                },
                legend: {
                  data: ['一级', '二级'],
                  bottom: 10,
                  textStyle: { color: '#888' }
                },
                series: [
                  {
                    name: '课程分类力图',
                    type: 'graph',
                    layout: 'force',
                    roam: true,
                    draggable: true,
                    focusNodeAdjacency: true,
                    force: {
                      repulsion: 450,
                      edgeLength: 120,
                      gravity: 0.2,
                      layoutAnimation: true,
                    },
                    categories: [
                      { name: '一级', itemStyle: { color: '#8e44ad' } },
                      { name: '二级', itemStyle: { color: '#2980b9' } }
                    ],
                    label: {
                      show: true,
                      formatter: '{b}',
                      position: 'right',

                      fontWeight: 'lighter',
                      color: '#ccc',
                      shadowColor: 'rgba(0,0,0,0.6)',
                      shadowBlur: 3,
                      textBorderColor: 'rgba(0,0,0,0.3)',
                      textBorderWidth: 2
                    },
                    lineStyle: {
                      color: 'rgba(255,255,255,0.1)',
                      width: 1,
                      curveness: 0.3
                    },
                    emphasis: {
                      focus: 'adjacency',
                      lineStyle: { width: 14, color: 'rgba(205,186,186,0.5)' },
                      itemStyle: { color: '#f39c12' },
                      label: { color: '#fff', fontWeight: 'bold' }
                    }
                  }
                ]
              }


              baseOptions.series[0].data = res.data.nodes.map(node => ({
                id: node.name,                // id 保持唯一标识
                name: node.name,
                category: node.category,
                value: node.value,
                symbolSize: (node.symbolSize+1)*17,
                // 你可以自定义itemStyle，比如按类别颜色区分
                itemStyle: node.category === 0
                    ? { color: 'rgb(142,68,173)' }
                    : { color: 'rgba(41,128,185,0.85)' },
                label: {
                  show: true,
                  fontWeight: node.category === 0 ? 'bold' : 'normal',
                  fontSize: node.category === 0 ? 18 : 14,
                  color: '#ddd'
                },
                tags: node.tags || [] // 如果有tags字段
              }));

              // 注意：links的source和target必须对应data中的id或name
              baseOptions.series[0].links = res.data.links.map(link => ({
                source: link.source,
                target: link.target,
                lineStyle: {
                  color: 'rgba(186,214,209,0.76)',
                  width: 4,
                  curveness: 0
                }
              }));

              // 然后调用echarts实例更新图表
              this.chartInstance.setOption(baseOptions,true);
            })
          }
        }

      })



      request.get(`metrics/stats/admin/${this.user.id}/${this.user.usercategory}`).then(res1=>{
        console.log("stats",res1);
        if(res1.code === '0'){
          let stats = [];

          if (this.user.usercategory === 'Manager') {
            stats = [
              { label: '平台总课程数', value: res1.data.totalCourses || 0 },
              { label: '平台总注册用户数（管理员除外）', value: res1.data.totalUsers || 0 }
            ];
          } else if (this.user.usercategory === 'Teacher') {
            stats = [
              { label: '我发布的课程数量', value: res1.data.publishedCourses || 0 },
              { label: '课程总点赞数', value: res1.data.totalLikes || 0 },
              { label: '课程总收藏数', value: res1.data.totalFavorites || 0 },
              { label: '课程评分总人数', value: res1.data.totalRatings || 0 },
              { label: '课程收到的评分均值', value: res1.data.avgRatings || 0 },
              { label: '课程总浏览量', value: res1.data.totalViews || 0 },
            ];
          } else if (this.user.usercategory === 'Learner') {
            stats = [
              { label: '我点赞的课程数', value: res1.data.totalLikes || 0 },
              { label: '我收藏的课程数', value: res1.data.totalFavorites || 0 },
              { label: '我浏览的课程数', value: res1.data.totalViews || 0 },
              { label: '我评分的课程数', value: res1.data.totalRatings || 0 },
            ];
          }

          this.summaryStats = stats;
        }

      })
    },
    initChart() {
      const chartDom = this.$refs.mainChart.querySelector('.chart-inner');
      this.chartInstance = echarts.init(chartDom);
      console.log(this.user.usercategory)
      this.chartInstance.setOption(this.chartOptionsByUserType[this.user.usercategory]);
    },
    updateChart() {
      console.log("chartDataMap",this.chartDataMap)
      console.log("metric",this.currentMetrics)
      if(this.user.usercategory !== 'Manager'){
        const metric = this.currentMetrics;
        const source = this.chartDataMap[metric];

        // clone 配置（深拷贝）
        const option = JSON.parse(JSON.stringify(this.chartOptionsByUserType[this.user.usercategory]));

        if (!source || source.length === 0) {
          console.warn("空数据，无法渲染图表");
          return;
        }

        option.dataset = {
          source: source
        };

        // 从数据中提取 legend 名称
        option.legend = {
          data: [metric]
        };

        option.textStyle = {
          fontFamily: 'Helvetica Neue, PingFang SC, sans-serif',
          fontSize: 14,
          color: '#666'
        };
        option.series = [{
          type: 'bar',

          itemStyle: {
            borderRadius: [8, 8, 0, 0],
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: 'rgba(135, 206, 250, 0.9)' }, // 天蓝色上渐变
              { offset: 1, color: 'rgba(173,230,196,0.5)' }  // 淡蓝底
            ]),
            shadowColor: 'rgba(0, 0, 0, 0.1)',
            shadowBlur: 6
          },
          barWidth: '50%', // 宽度适中
          emphasis: {
            itemStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(255, 182, 193, 0.9)' }, // 柔粉
                { offset: 1, color: 'rgba(237,221,168,0.68)' }  // 淡粉白
              ])
            }
          }
        }];

        option.xAxis = {
          type: 'category',
          axisLine: { show: false },
          axisTick: { show: false },
          axisLabel: {
            color: '#340909',
            rotate: 11,

          }
        };
        option.animationDuration = 1800;
        option.animationEasing = 'cubicOut';
        option.yAxis = {
          splitLine: {
            lineStyle: {

              type: 'dashed'
            }
          },
          axisLine: { show: false },
          axisTick: { show: false },
          axisLabel: {
            color: '#470202',

          }
        };

        if (!option.title) {
          option.title = {};
        }
        if (this.user.usercategory=== 'Learner') {
          option.title.text = '您点赞的课程的全局指标排名';
        }
        if (this.user.usercategory=== 'Teacher') {
          option.title.text = '您创建的课程的全局指标排名';
        }

        this.chartInstance.setOption(option, true);  // true 表示重置整个图表

      }
      else{

      }
    }
  }
};
</script>

<style scoped>
.admin-dashboard {
  display: flex;
  flex-direction: column;
  gap: 20px;
  padding: 20px;
  box-sizing: border-box;
  background: rgba(240, 248, 255, 0.6);
  backdrop-filter: blur(12px);
  border-radius: 16px;
}

.top-summary {
  display: flex;
  justify-content: space-around;
  flex-wrap: wrap;
  background: rgba(255, 255, 255, 0.6);
  padding: 16px;
  border-radius: 12px;
}

.summary-box {
  flex: 1 1 22%;
  margin: 10px;
  background: white;
  border-radius: 12px;
  text-align: center;
  padding: 16px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.summary-title {
  font-size: 16px;
  color: #333;
  margin-bottom: 6px;
}

.summary-value {
  font-size: 24px;
  font-weight: bold;
  color: #2a8b6e;
}

.chart-area {
  height: 400px;
  background: rgba(255, 255, 255, 0.6);
  border-radius: 12px;
  padding: 16px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.main-chart {
  height: 100%;
  width: 100%;
}

.chart-inner {
  height: 100%;
  width: 100%;
}
</style>
