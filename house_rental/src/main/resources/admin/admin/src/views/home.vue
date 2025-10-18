<template>
  <div class="content">
    <div class="text"
         :style='{"margin":"50px auto","fontSize":"24px","color":"rgb(51, 51, 51)","textAlign":"center","fontWeight":"bold"}'>
      欢迎使用 {{ this.$project.projectName }}
    </div>
    <div class="cardView" v-if="role !== '用户'">
      <div class="cards"
           :style='{"margin":"0 0 20px 0","alignItems":"center","justifyContent":"center","display":"flex"}'>
        <div
            :style='{"boxShadow":"0 1px 6px rgba(0,0,0,.3)","margin":"0 10px","borderRadius":"15px 15px 15px 15px","display":"flex"}'>
          <div :style='{"width":"40px","borderRadius":"15px 0 0 15px","background":"#deecfb","height":"80px"}'></div>
          <div
              :style='{"padding":"0px 10px","alignItems":"center","flexDirection":"column","justifyContent":"center","display":"flex"}'>
            <div
                :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"20px","color":"#333","fontWeight":"bold","height":"24px"}'>
              {{ nums.data }}
            </div>
            <div :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"16px","color":"#666","height":"24px"}'>
              房屋总数
            </div>
          </div>
          <div :style='{"width":"40px","borderRadius":"0 15px 15px 0","background":"#deecfb","height":"80px"}'></div>
        </div>
        <div
            :style='{"boxShadow":"0 1px 6px rgba(0,0,0,.3)","margin":"0 10px","borderRadius":"15px 15px 15px 15px","display":"flex"}'>
          <div :style='{"width":"40px","borderRadius":"15px 0 0 15px","background":"#deecfb","height":"80px"}'></div>
          <div
              :style='{"padding":"0px 10px","alignItems":"center","flexDirection":"column","justifyContent":"center","display":"flex"}'>
            <div
                :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"20px","color":"#333","fontWeight":"bold","height":"24px"}'>
              {{ nums.plot }}
            </div>
            <div :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"16px","color":"#666","height":"24px"}'>
              小区总数
            </div>
          </div>
          <div :style='{"width":"40px","borderRadius":"0 15px 15px 0","background":"#deecfb","height":"80px"}'></div>
        </div>
        <div
            :style='{"boxShadow":"0 1px 6px rgba(0,0,0,.3)","margin":"0 10px","borderRadius":"15px 15px 15px 15px","display":"flex"}'>
          <div :style='{"width":"40px","borderRadius":"15px 0 0 15px","background":"#deecfb","height":"80px"}'></div>
          <div
              :style='{"padding":"0px 10px","alignItems":"center","flexDirection":"column","justifyContent":"center","display":"flex"}'>
            <div
                :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"20px","color":"#333","fontWeight":"bold","height":"24px"}'>
              {{ nums.hetong }}
            </div>
            <div :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"16px","color":"#666","height":"24px"}'>
              出租总数
            </div>
          </div>
          <div :style='{"width":"40px","borderRadius":"0 15px 15px 0","background":"#deecfb","height":"80px"}'></div>
        </div>
        <div
            :style='{"boxShadow":"0 1px 6px rgba(0,0,0,.3)","margin":"0 10px","borderRadius":"15px 15px 15px 15px","display":"flex"}'>
          <div :style='{"width":"40px","borderRadius":"15px 0 0 15px","background":"#deecfb","height":"80px"}'></div>
          <div
              :style='{"padding":"0px 10px","alignItems":"center","flexDirection":"column","justifyContent":"center","display":"flex"}'>
            <div
                :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"20px","color":"#333","fontWeight":"bold","height":"24px"}'>
              {{ nums.yonghu }}
            </div>
            <div :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"16px","color":"#666","height":"24px"}'>
              租户总数
            </div>
          </div>
          <div :style='{"width":"40px","borderRadius":"0 15px 15px 0","background":"#deecfb","height":"80px"}'></div>
        </div>
        <div
            :style='{"boxShadow":"0 1px 6px rgba(0,0,0,.3)","margin":"0 10px","borderRadius":"15px 15px 15px 15px","display":"flex"}'>
          <div :style='{"width":"40px","borderRadius":"15px 0 0 15px","background":"#deecfb","height":"80px"}'></div>
          <div
              :style='{"padding":"0px 10px","alignItems":"center","flexDirection":"column","justifyContent":"center","display":"flex"}'>
            <div
                :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"20px","color":"#333","fontWeight":"bold","height":"24px"}'>
              {{ nums.zujin }}
            </div>
            <div :style='{"margin":"5px 0","lineHeight":"24px","fontSize":"16px","color":"#666","height":"24px"}'>
              累计租金
            </div>
          </div>
          <div :style='{"width":"40px","borderRadius":"0 15px 15px 0","background":"#deecfb","height":"80px"}'></div>
        </div>
      </div>
      <div style="display: flex;align-items: center;width: 100%;margin-bottom: 10px;">
        <el-card style="width: 50%;margin: 0 10px;">
          <div id="fangyuanxinxiChart1" style="width:100%;height:200px;"></div>
        </el-card>
        <el-card style="width: 50%;margin: 0 10px;">
          <div id="chargePieChart" style="width:100%;height:200px;"></div>
        </el-card>
      </div>
      <el-card style="width: 100%;margin: 0 10px;">
        <div id="fangyuanxinxiChart2" style="width:100%;height:400px;"></div>
      </el-card>
    </div>
  </div>
</template>
<script>
//3
import router from '@/router/router-static'
import * as echarts from 'echarts'

export default {
  data() {
    return {
      nums: {},
      role:"",
      qiuzuxinxiCount: 0,
    };
  },
  mounted() {
    this.role = this.$storage.get("role");
    this.init();
    this.getfangyuanxinxiCount();
    this.fangyuanxinxiChat1(); // 房屋类型分布
    this.chargePieChart(); //收费类型分布

  },
  methods: {
    init() {
      if (this.$storage.get('Token')) {
        this.$http({
          url: `${this.$storage.get('sessionTable')}/session`,
          method: "get"
        }).then(({data}) => {
          if (data && data.code != 0) {
            router.push({name: 'login'})
          }
        });
      } else {
        router.push({name: 'login'})
      }
    },
    getfangyuanxinxiCount() {
      this.$http({
        url: `fangyuanxinxi/count`,
        method: "get"
      }).then(({
                 data
               }) => {
        if (data && data.code == 0) {
          this.nums = data
        }
      })
    },

    fangyuanxinxiChat1() {
      this.$nextTick(() => {

        var fangyuanxinxiChart1 = echarts.init(document.getElementById("fangyuanxinxiChart1"), 'azul');
        this.$http({
          url: "fangyuanxinxi/group/fangwuleixing",
          method: "get",
        }).then(({data}) => {
          if (data && data.code === 0) {
            let res = data.data;
            let xAxis = [];
            let yAxis = [];
            let pArray = []
            for (let i = 0; i < res.length; i++) {
              xAxis.push(res[i].fangwuleixing);
              yAxis.push(parseFloat((res[i].total)));
              pArray.push({
                value: parseFloat((res[i].total)),
                name: res[i].fangwuleixing
              })
            }
            var option = {};
            option = {
              title: {
                text: '房屋类型分布',
                left: 'center'
              },
              tooltip: {
                trigger: 'item',
                backgroundColor: 'rgba(50,50,50,0.95)', // 深灰色背景
                textStyle: {
                  color: '#fff',                        // 白色文字
                  fontSize: 14
                },
                formatter: '{b} : {c} ({d}%)'
              },
              series: [
                {
                  type: 'pie',
                  radius: '55%',
                  center: ['50%', '60%'],
                  data: pArray,
                  emphasis: {
                    itemStyle: {
                      shadowBlur: 10,
                      shadowOffsetX: 0,
                      shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                  }
                }
              ]
            };
            // 使用刚指定的配置项和数据显示图表。
            fangyuanxinxiChart1.setOption(option);
            //根据窗口的大小变动图表
            window.onresize = function () {
              fangyuanxinxiChart1.resize();
            };
          }
        });
      })
    },


    chargePieChart() {
      this.$nextTick(() => {

        var fangyuanxinxiChart1 = echarts.init(document.getElementById("chargePieChart"), 'fresh-cut');
        this.$http({
          url: "charge/groups",
          method: "get",
        }).then(({data}) => {
          if (data && data.code === 0) {
            let res = data.data;
            this.fangyuanxinxiChat2(data.months);
            var option = {};
            option = {
              title: {
                text: '收费分布',
                left: 'center'
              },
              tooltip: {
                trigger: 'item',
                backgroundColor: 'rgba(50,50,50,0.95)', // 深灰色背景
                textStyle: {
                  color: '#fff',                        // 白色文字
                  fontSize: 14
                },
                formatter: '{b} : {c} ({d}%)'
              },
              series: [
                {
                  type: 'pie',
                  radius: '55%',
                  center: ['50%', '60%'],
                  data: res,
                  emphasis: {
                    itemStyle: {
                      shadowBlur: 10,
                      shadowOffsetX: 0,
                      shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                  }
                }
              ]
            };
            // 使用刚指定的配置项和数据显示图表。
            fangyuanxinxiChart1.setOption(option);
            //根据窗口的大小变动图表
            window.onresize = function () {
              fangyuanxinxiChart1.resize();
            };
          }
        });
      })
    },

    fangyuanxinxiChat2(object) {
      var fangyuanxinxiChart2 = echarts.init(document.getElementById("fangyuanxinxiChart2"), 'azul');
      this.$nextTick(() => {
        var option = {};
        option = {
          title: {
            text: '近6个月收费情况分析',
            left: 'center'
          },
          tooltip: {
            trigger: 'axis',
            backgroundColor: 'rgba(50,50,50,0.95)', // 深灰色背景
            borderColor: '#666',
            borderWidth: 1,
            textStyle: {
              color: '#fff',                        // 白色文字
              fontSize: 14
            },
            axisPointer: {
              type: 'shadow',                       // 阴影指示器
              shadowStyle: {
                color: 'rgba(150,150,150,0.2)'      // 浅灰色阴影
              }
            }
          },
          toolbox: {
            feature: {
              dataView: { show: true, readOnly: false },
              magicType: { show: true, type: ['line', 'bar'] },
              restore: { show: true },
              saveAsImage: { show: true }
            }
          },
          legend: {
            data: object.types,
            top: 60,        // 距离顶部60px（标题高度约40px）
            type: 'scroll', // 类型过多时可滚动
            itemGap: 20     // 图例项间距
          },
          xAxis: {
            type: 'category',
            data: object.months,
            axisPointer: {
              type: 'shadow'
            }
          },
          yAxis: [{
            type: 'value',
            name: '金额',
            axisLabel: {
              formatter: '{value} 元'
            }
          }],
          series: object.series
        };
        // 使用刚指定的配置项和数据显示图表。
        fangyuanxinxiChart2.setOption(option);
        //根据窗口的大小变动图表
        window.onresize = function () {
          fangyuanxinxiChart2.resize();
        };
      })
    },


  }
};
</script>
<style lang="scss" scoped>
.cardView {
  display: flex;
  flex-wrap: wrap;
  width: 100%;

  .cards {
    display: flex;
    align-items: center;
    width: 100%;
    margin-bottom: 10px;
    justify-content: center;

    .card {
      width: calc(25% - 20px);
      margin: 0 10px;

      /deep/ .el-card__body {
        padding: 0;
      }
    }
  }
}
</style>
