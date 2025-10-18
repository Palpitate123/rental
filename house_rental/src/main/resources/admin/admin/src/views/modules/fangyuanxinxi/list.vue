<template>
  <div class="main-content">
    <!-- 列表页 -->
    <template v-if="showFlag">
      <el-form class="center-form-pv" :style='{"width":"90%","margin":"0 auto 20px"}' :inline="true"
               :model="searchForm">
        <el-row :style='{"display":"block"}'>
          <div :style='{"margin":"0 30px 0 0","display":"inline-block"}'>
            <label
                :style='{"margin":"0 10px 0 0","color":"#333","textAlign":"center","display":"inline-block","width":"auto","lineHeight":"40px","fontSize":"16px","fontWeight":"500","height":"40px"}'
                class="item-label">房屋名称</label>
            <el-input v-model="searchForm.fangwumingcheng" placeholder="房屋名称" clearable></el-input>
          </div>
          <div :style='{"margin":"0 30px 0 0","display":"inline-block"}'>
            <label
                :style='{"margin":"0 10px 0 0","color":"#333","textAlign":"center","display":"inline-block","width":"auto","lineHeight":"40px","fontSize":"16px","fontWeight":"500","height":"40px"}'
                class="item-label">房屋地址</label>
            <el-input v-model="searchForm.fangwudizhi" placeholder="房屋地址" clearable></el-input>
          </div>
          <div :style='{"margin":"0 30px 0 0","display":"inline-block"}' class="select" label="状态" prop="zhuangtai">
            <label
                :style='{"margin":"0 10px 0 0","color":"#333","textAlign":"center","display":"inline-block","width":"auto","lineHeight":"40px","fontSize":"16px","fontWeight":"500","height":"40px"}'
                class="item-label">状态</label>
            <el-select clearable v-model="searchForm.zhuangtai" placeholder="请选择状态">
              <el-option v-for="(item,index) in zhuangtaiOptions" v-bind:key="index" :label="item"
                         :value="item"></el-option>
            </el-select>
          </div>
          <div :style='{"margin":"0 30px 0 0","display":"inline-block"}'>
            <label
                :style='{"margin":"0 10px 0 0","color":"#333","textAlign":"center","display":"inline-block","width":"auto","lineHeight":"40px","fontSize":"16px","fontWeight":"500","height":"40px"}'
                class="item-label">房东姓名</label>
            <el-input v-model="searchForm.fangdongxingming" placeholder="房东姓名" clearable></el-input>
          </div>
          <el-button
              :style='{"cursor":"pointer","padding":"0 24px","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(236, 242, 249, 1)","width":"auto","fontSize":"14px","height":"40px"}'
              type="success" @click="search()">查询
          </el-button>
        </el-row>

        <el-row :style='{"margin":"20px 0","display":"flex"}'>
          <el-button
              :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 0 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(222, 239, 255, 1)","width":"auto","fontSize":"14px","height":"40px"}'
              v-if="isAuth('fangyuanxinxi','新增')" type="success" @click="addOrUpdateHandler()">新增
          </el-button>
          <el-button
              :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 0 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(222, 239, 255, 1)","width":"auto","fontSize":"14px","height":"40px"}'
              v-if="isAuth('fangyuanxinxi','删除')" :disabled="dataListSelections.length <= 0" type="danger"
              @click="deleteHandler()">删除
          </el-button>
          <el-button
              type="primary"
              @click="showMap">查看地图分布
          </el-button>
          <plot-map
              ref="mapDialog"
              :visible.sync="mapVisible"
              :plot-list="processedPlots"/>
        </el-row>
      </el-form>

      <!-- <div> -->
      <el-table class="tables"
                :stripe='true'
                :style='{"padding":"0","borderColor":"rgba(234, 243, 255, 1)","margin":"0 auto","borderRadius":"10px","borderWidth":"0 6px 6px","background":"#fff","width":"90%","borderStyle":"solid"}'
                v-if="isAuth('fangyuanxinxi','查看')"
                :data="dataList"
                v-loading="dataListLoading"
                @selection-change="selectionChangeHandler">
        <el-table-column :resizable='true' type="selection" align="center" width="50"></el-table-column>
        <el-table-column :resizable='true' :sortable='false' label="索引" type="index" width="50"/>
        <el-table-column :resizable='true' :sortable='false'
                         prop="fangwumingcheng"
                         label="房屋名称">
          <template slot-scope="scope">
            {{ scope.row.fangwumingcheng }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="fangwuleixing"
                         label="房屋类型">
          <template slot-scope="scope">
            {{ scope.row.fangwuleixing }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false' prop="fangwutupian" width="200" label="房屋图片">
          <template slot-scope="scope">
            <div v-if="scope.row.fangwutupian">
              <img v-if="scope.row.fangwutupian.substring(0,4)=='http'" :src="scope.row.fangwutupian.split(',')[0]"
                   width="100" height="100">
              <img v-else :src="$base.url+scope.row.fangwutupian.split(',')[0]" width="100" height="100">
            </div>
            <div v-else>无图片</div>
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="fangwudizhi"
                         label="房屋地址">
          <template slot-scope="scope">
            {{ scope.row.fangwudizhi }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="zhuangtai"
                         label="状态">
          <template slot-scope="scope">
            {{ scope.row.zhuangtai }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="chaoxiang"
                         label="朝向">
          <template slot-scope="scope">
            {{ scope.row.chaoxiang }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="mianji"
                         label="面积">
          <template slot-scope="scope">
            {{ scope.row.mianji }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="zujin"
                         label="租金">
          <template slot-scope="scope">
            {{ scope.row.zujin }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="fangdongxingming"
                         label="房东姓名">
          <template slot-scope="scope">
            {{ scope.row.fangdongxingming }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="lianxishouji"
                         label="联系手机">
          <template slot-scope="scope">
            {{ scope.row.lianxishouji }}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false'
                         prop="faburiqi"
                         label="发布日期">
          <template slot-scope="scope">
            {{ scope.row.faburiqi }}
          </template>
        </el-table-column>
        <el-table-column width="300" label="操作">
          <template slot-scope="scope">
            <el-button
                :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                v-if=" isAuth('fangyuanxinxi','查看')" type="success" size="mini"
                @click="addOrUpdateHandler(scope.row.id,'info')">详情
            </el-button>
            <el-button
                :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                v-if="isAuth('fangyuanxinxi','预约')" type="success" size="mini"
                @click="yuyuexinxiCrossAddOrUpdateHandler(scope.row,'cross','是','zhuangtai','该房屋已出租','已租,未租'.split(',')[0])">
              预约
            </el-button>
            <el-button
                :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                v-if="isAuth('fangyuanxinxi','咨询')" type="success" size="mini"
                @click="zaixianzixunCrossAddOrUpdateHandler(scope.row,'cross','是','','')">咨询
            </el-button>
            <el-button
                :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                v-if="isAuth('fangyuanxinxi','维修')" type="success" size="mini"
                @click="tousuxinxiCrossAddOrUpdateHandler(scope.row,'cross','是','','')">维修
            </el-button>
            <el-button
                :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                v-if="isAuth('fangyuanxinxi','申诉')" type="success" size="mini"
                @click="shensuxinxiCrossAddOrUpdateHandler(scope.row,'cross','是','','')">申诉
            </el-button>
            <el-button
                :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                v-if=" isAuth('fangyuanxinxi','修改')" type="primary" size="mini"
                @click="addOrUpdateHandler(scope.row.id)">修改
            </el-button>
            <el-button
                :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                v-if="isAuth('fangyuanxinxi','删除') " type="danger" size="mini" @click="deleteHandler(scope.row.id)">删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
          @size-change="sizeChangeHandle"
          @current-change="currentChangeHandle"
          :current-page="pageIndex"
          background
          :page-sizes="[10, 20, 30, 50]"
          :page-size="pageSize"
          :layout="layouts.join()"
          :total="totalPage"
          prev-text="<"
          next-text=">"
          :hide-on-single-page="false"
          :style='{"padding":"0","margin":"20px auto 0","whiteSpace":"nowrap","color":"#333","textAlign":"center","width":"90%","fontWeight":"500"}'
      ></el-pagination>
      <!-- </div> -->
    </template>

    <!-- 添加/修改页面  将父组件的search方法传递给子组件-->
    <add-or-update v-if="addOrUpdateFlag" :parent="this" ref="addOrUpdate"></add-or-update>


  </div>
</template>

<script>
import * as echarts from 'echarts'
import PlotMap from './plot-map'
import axios from 'axios'
import AddOrUpdate from "./add-or-update";

export default {
  data() {
    return {
      searchForm: {
        key: ""
      },
      form: {},
      dataList: [],
      pageIndex: 1,
      pageSize: 10,
      totalPage: 0,
      dataListLoading: false,
      dataListSelections: [],
      showFlag: true,
      sfshVisiable: false,
      shForm: {},
      chartVisiable: false,
      chartVisiable1: false,
      chartVisiable2: false,
      chartVisiable3: false,
      chartVisiable4: false,
      chartVisiable5: false,
      addOrUpdateFlag: false,
      mapVisible: false,
      plotList: [],// 原始小区数据
      layouts: ["total", "prev", "pager", "next", "sizes", "jumper"],


    };
  },
  created() {
    this.init();
    this.getDataList();
    this.contentStyleChange()
  },
  computed: {
// 处理小区数据，添加经纬度和出租数量
    processedPlots() {
      console.log(this.plotList)
      return this.plotList.map(plot => ({
        id: plot.id,
        name: plot.name,
        address:plot.address,
        lng: parseFloat(plot.lng), // 经度字段
        lat: parseFloat(plot.lat),  // 纬度字段
        rentCount: plot.rentHouseCount // 出租数量字段
      }))
    }
  },
  mounted() {
  },
  filters: {
    htmlfilter: function (val) {
      return val.replace(/<[^>]*>/g).replace(/undefined/g, '');
    }
  },
  components: {
    AddOrUpdate,
    PlotMap
  },
  methods: {
    async showMap() {
      // 确保数据加载
      await this.loadPlotData()
      this.mapVisible = true
    },

    async loadPlotData() {
      const {data} = await this.$http.get('/fangyuanxinxi/maps')
      if (data.code === 0) {
        this.plotList = data.data
      }
    },
    contentStyleChange() {
      this.contentPageStyleChange()
    },
    // 分页
    contentPageStyleChange() {
      let arr = []

      // if(this.contents.pageTotal) arr.push('total')
      // if(this.contents.pageSizes) arr.push('sizes')
      // if(this.contents.pagePrevNext){
      //   arr.push('prev')
      //   if(this.contents.pagePager) arr.push('pager')
      //   arr.push('next')
      // }
      // if(this.contents.pageJumper) arr.push('jumper')
      // this.layouts = arr.join()
      // this.contents.pageEachNum = 10
    },

    yuyuexinxiCrossAddOrUpdateHandler(row, type, crossOptAudit, statusColumnName, tips, statusColumnValue) {
      if (crossOptAudit == '是' && row.sfsh != '是') {
        this.$message({
          message: "请审核通过后再操作",
          type: "success",
          duration: 1500,
          onClose: () => {
          }
        });
        return
      }
      this.showFlag = false;
      this.addOrUpdateFlag = false;
      this.yuyuexinxiCrossAddOrUpdateFlag = true;
      this.$storage.set('crossObj', row);
      this.$storage.set('crossTable', 'fangyuanxinxi');
      this.$storage.set('statusColumnName', statusColumnName);
      this.$storage.set('statusColumnValue', statusColumnValue);
      this.$storage.set('tips', tips);
      if (statusColumnName != '' && !statusColumnName.startsWith("[")) {
        var obj = this.$storage.getObj('crossObj');
        for (var o in obj) {
          if (o == statusColumnName && obj[o] == statusColumnValue) {
            this.$message({
              message: tips,
              type: "success",
              duration: 1500,
              onClose: () => {
                this.getDataList();
              }
            });
            this.showFlag = true;
            this.yuyuexinxiCrossAddOrUpdateFlag = false;
            return;
          }
        }
      }
      this.$nextTick(() => {
        this.$refs.yuyuexinxiCrossaddOrUpdate.init(row.id, type);
      });
    },
    zaixianzixunCrossAddOrUpdateHandler(row, type, crossOptAudit, statusColumnName, tips, statusColumnValue) {
      if (crossOptAudit == '是' && row.sfsh != '是') {
        this.$message({
          message: "请审核通过后再操作",
          type: "success",
          duration: 1500,
          onClose: () => {
          }
        });
        return
      }
      this.showFlag = false;
      this.addOrUpdateFlag = false;
      this.zaixianzixunCrossAddOrUpdateFlag = true;
      this.$storage.set('crossObj', row);
      this.$storage.set('crossTable', 'fangyuanxinxi');
      this.$storage.set('statusColumnName', statusColumnName);
      this.$storage.set('statusColumnValue', statusColumnValue);
      this.$storage.set('tips', tips);
      if (statusColumnName != '' && !statusColumnName.startsWith("[")) {
        var obj = this.$storage.getObj('crossObj');
        for (var o in obj) {
          if (o == statusColumnName && obj[o] == statusColumnValue) {
            this.$message({
              message: tips,
              type: "success",
              duration: 1500,
              onClose: () => {
                this.getDataList();
              }
            });
            this.showFlag = true;
            this.zaixianzixunCrossAddOrUpdateFlag = false;
            return;
          }
        }
      }
      this.$nextTick(() => {
        this.$refs.zaixianzixunCrossaddOrUpdate.init(row.id, type);
      });
    },
    tousuxinxiCrossAddOrUpdateHandler(row, type, crossOptAudit, statusColumnName, tips, statusColumnValue) {
      if (crossOptAudit == '是' && row.sfsh != '是') {
        this.$message({
          message: "请审核通过后再操作",
          type: "success",
          duration: 1500,
          onClose: () => {
          }
        });
        return
      }
      this.showFlag = false;
      this.addOrUpdateFlag = false;
      this.tousuxinxiCrossAddOrUpdateFlag = true;
      this.$storage.set('crossObj', row);
      this.$storage.set('crossTable', 'fangyuanxinxi');
      this.$storage.set('statusColumnName', statusColumnName);
      this.$storage.set('statusColumnValue', statusColumnValue);
      this.$storage.set('tips', tips);
      if (statusColumnName != '' && !statusColumnName.startsWith("[")) {
        var obj = this.$storage.getObj('crossObj');
        for (var o in obj) {
          if (o == statusColumnName && obj[o] == statusColumnValue) {
            this.$message({
              message: tips,
              type: "success",
              duration: 1500,
              onClose: () => {
                this.getDataList();
              }
            });
            this.showFlag = true;
            this.tousuxinxiCrossAddOrUpdateFlag = false;
            return;
          }
        }
      }
      this.$nextTick(() => {
        this.$refs.tousuxinxiCrossaddOrUpdate.init(row.id, type);
      });
    },
    shensuxinxiCrossAddOrUpdateHandler(row, type, crossOptAudit, statusColumnName, tips, statusColumnValue) {
      if (crossOptAudit == '是' && row.sfsh != '是') {
        this.$message({
          message: "请审核通过后再操作",
          type: "success",
          duration: 1500,
          onClose: () => {
          }
        });
        return
      }
      this.showFlag = false;
      this.addOrUpdateFlag = false;
      this.shensuxinxiCrossAddOrUpdateFlag = true;
      this.$storage.set('crossObj', row);
      this.$storage.set('crossTable', 'fangyuanxinxi');
      this.$storage.set('statusColumnName', statusColumnName);
      this.$storage.set('statusColumnValue', statusColumnValue);
      this.$storage.set('tips', tips);
      if (statusColumnName != '' && !statusColumnName.startsWith("[")) {
        var obj = this.$storage.getObj('crossObj');
        for (var o in obj) {
          if (o == statusColumnName && obj[o] == statusColumnValue) {
            this.$message({
              message: tips,
              type: "success",
              duration: 1500,
              onClose: () => {
                this.getDataList();
              }
            });
            this.showFlag = true;
            this.shensuxinxiCrossAddOrUpdateFlag = false;
            return;
          }
        }
      }
      this.$nextTick(() => {
        this.$refs.shensuxinxiCrossaddOrUpdate.init(row.id, type);
      });
    },


//统计接口
    chartDialog1() {
      this.chartVisiable1 = !this.chartVisiable1;
      this.$nextTick(() => {

        var fangwuleixingChart1 = echarts.init(document.getElementById("fangwuleixingChart1"), 'azul');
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
                text: '类型统计',
                left: 'center'
              },
              legend: {
                orient: 'vertical',
                left: 'left'
              },
              tooltip: {
                trigger: 'item',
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
            fangwuleixingChart1.setOption(option);
            //根据窗口的大小变动图表
            window.onresize = function () {
              fangwuleixingChart1.resize();
            };
          }
        });
      })
    },

//统计接口
    chartDialog2() {
      this.chartVisiable2 = !this.chartVisiable2;
      this.$nextTick(() => {
        //  zujin
        // faburiqi faburiqi

        var zujinChart2 = echarts.init(document.getElementById("zujinChart2"), 'azul');
        this.$http({
          url: `fangyuanxinxi/value/faburiqi/zujin`,
          method: "get",
        }).then(({data}) => {
          if (data && data.code === 0) {
            let res = data.data;
            let xAxis = [];
            let yAxis = [];
            let pArray = []
            for (let i = 0; i < res.length; i++) {
              xAxis.push(res[i].faburiqi);
              yAxis.push(parseFloat((res[i].total)));
              pArray.push({
                value: parseFloat((res[i].total)),
                name: res[i].faburiqi
              })
            }
            var option = {};
            option = {
              title: {
                text: '租金统计',
                left: 'center'
              },
              tooltip: {
                trigger: 'item',
                formatter: '{b} : {c}'
              },
              xAxis: {
                type: 'category',
                data: xAxis
              },
              yAxis: {
                type: 'value'
              },
              series: [{
                data: yAxis,
                type: 'bar'
              }]
            };
            // 使用刚指定的配置项和数据显示图表。
            zujinChart2.setOption(option);
            //根据窗口的大小变动图表
            window.onresize = function () {
              zujinChart2.resize();
            };
          }
        });
      })
    },


    init() {
      this.sfshOptions = "是,否,待审核".split(',');
      this.zhuangtaiOptions = "已租,未租".split(',')
    },
    search() {
      this.pageIndex = 1;
      this.getDataList();
    },

    // 获取数据列表
    getDataList() {
      this.dataListLoading = true;
      let params = {
        page: this.pageIndex,
        limit: this.pageSize,
        sort: 'id',
        order: 'desc',
      }
      if (this.searchForm.fangwumingcheng != '' && this.searchForm.fangwumingcheng != undefined) {
        params['fangwumingcheng'] = '%' + this.searchForm.fangwumingcheng + '%'
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.fangwudizhi != '' && this.searchForm.fangwudizhi != undefined) {
        params['fangwudizhi'] = '%' + this.searchForm.fangwudizhi + '%'
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.zhuangtai != '' && this.searchForm.zhuangtai != undefined) {
        params['zhuangtai'] = this.searchForm.zhuangtai
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.fangdongxingming != '' && this.searchForm.fangdongxingming != undefined) {
        params['fangdongxingming'] = '%' + this.searchForm.fangdongxingming + '%'
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      if (this.searchForm.sfsh != '' && this.searchForm.sfsh != undefined) {
        params['sfsh'] = this.searchForm.sfsh
      }
      this.$http({
        url: "fangyuanxinxi/page",
        method: "get",
        params: params
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.dataList = data.data.list;
          this.totalPage = data.data.total;
        } else {
          this.dataList = [];
          this.totalPage = 0;
        }
        this.dataListLoading = false;
      });
    },
    // 每页数
    sizeChangeHandle(val) {
      this.pageSize = val;
      this.pageIndex = 1;
      this.getDataList();
    },
    // 当前页
    currentChangeHandle(val) {
      this.pageIndex = val;
      this.getDataList();
    },
    // 多选
    selectionChangeHandler(val) {
      this.dataListSelections = val;
    },
    // 添加/修改
    addOrUpdateHandler(id, type) {
      this.showFlag = false;
      this.addOrUpdateFlag = true;
      this.crossAddOrUpdateFlag = false;
      if (type != 'info') {
        type = 'else';
      }
      this.$nextTick(() => {
        this.$refs.addOrUpdate.init(id, type);
      });
    },
    // 审核窗口
    shDialog(row) {
      this.sfshVisiable = !this.sfshVisiable;
      if (row) {
        this.shForm = {
          fangwumingcheng: row.fangwumingcheng,
          fangwuleixing: row.fangwuleixing,
          fangwutupian: row.fangwutupian,
          fangwudizhi: row.fangwudizhi,
          zhuangtai: row.zhuangtai,
          chaoxiang: row.chaoxiang,
          mianji: row.mianji,
          peizhi: row.peizhi,
          zujin: row.zujin,
          qu: row.qu,
          xian: row.xian,
          fangwuxiangqing: row.fangwuxiangqing,
          fangdongzhanghao: row.fangdongzhanghao,
          fangdongxingming: row.fangdongxingming,
          lianxishouji: row.lianxishouji,
          faburiqi: row.faburiqi,
          sfsh: row.sfsh,
          shhf: row.shhf,
          id: row.id
        }
      }
    },
    // 审核
    shHandler() {
      this.$confirm(`确定操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: "fangyuanxinxi/update",
          method: "post",
          data: this.shForm
        }).then(({data}) => {
          if (data && data.code === 0) {
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.getDataList();
                this.shDialog()
              }
            });
          } else {
            this.$message.error(data.msg);
          }
        });
      });
    },
    // 下载
    download(file) {
      window.open(`${file}`)
    },
    // 删除
    deleteHandler(id) {
      var ids = id
          ? [Number(id)]
          : this.dataListSelections.map(item => {
            return Number(item.id);
          });
      this.$confirm(`确定进行[${id ? "删除" : "批量删除"}]操作?`, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.$http({
          url: "fangyuanxinxi/delete",
          method: "post",
          data: ids
        }).then(({data}) => {
          if (data && data.code === 0) {
            this.$message({
              message: "操作成功",
              type: "success",
              duration: 1500,
              onClose: () => {
                this.search();
              }
            });
          } else {
            this.$message.error(data.msg);
          }
        });
      });
    },


  }

};
</script>
<style lang="scss" scoped>

.center-form-pv {
  .el-date-editor.el-input {
    width: auto;
  }
}

.el-input {
  width: auto;
}

// form
.center-form-pv .el-input /deep/ .el-input__inner {
  border: 0;
  border-radius: 4px;
  padding: 0 12px;

  outline: none;
  color: #000;
  background: rgba(230, 242, 254, 1);
  width: 170px;
  font-size: 14px;
  height: 40px;
}

.center-form-pv .el-select /deep/ .el-input__inner {
  border: 0;
  border-radius: 4px;
  padding: 0 10px;

  outline: none;
  color: #000;
  background: rgba(230, 242, 254, 1);
  width: 170px;
  font-size: 14px;
  height: 40px;
}

.center-form-pv .el-date-editor /deep/ .el-input__inner {
  border: 0;
  border-radius: 4px;
  padding: 0 10px 0 30px;

  outline: none;
  color: #000;
  background: rgba(230, 242, 254, 1);
  width: 170px;
  font-size: 14px;
  height: 40px;
}

// table
.el-table /deep/ .el-table__header-wrapper thead {
  color: #333;
  font-weight: 500;
  width: 100%;
}

.el-table /deep/ .el-table__header-wrapper thead tr {
  background: #fff;
}

.el-table /deep/ .el-table__header-wrapper thead tr th {
  padding: 12px 0;
  background: linear-gradient(122deg, #E6F2FE 0%, #EAF3FF 100%);
  border-color: #fff;
  border-width: 0 1px 1px 0;
  border-style: solid;
  text-align: center;
}

.el-table /deep/ .el-table__header-wrapper thead tr th .cell {
  padding: 0 10px;
  word-wrap: normal;
  word-break: break-all;
  white-space: normal;
  font-weight: bold;
  display: inline-block;
  vertical-align: middle;
  width: 100%;
  line-height: 24px;
  position: relative;
  text-overflow: ellipsis;
}


.el-table /deep/ .el-table__body-wrapper tbody {
  width: 100%;
}

.el-table /deep/ .el-table__body-wrapper tbody tr {
  background: #fff;
}

.el-table /deep/ .el-table__body-wrapper tbody tr td {
  padding: 12px 0;
  color: #999;
  background: #fff;
  border-color: #eee;
  border-width: 0 1px 1px 0;
  border-style: solid;
  text-align: center;
}

.el-table /deep/ .el-table__body-wrapper tbody tr.el-table__row--striped td {
  background: #FAFAFA;
}

.el-table /deep/ .el-table__body-wrapper tbody tr:hover td {
  padding: 12px 0;
  color: #333;
  border-color: #eee;
  border-width: 0 1px 1px 0;
  border-style: solid;
  text-align: center;
}

.el-table /deep/ .el-table__body-wrapper tbody tr td {
  padding: 12px 0;
  color: #999;
  background: #fff;
  border-color: #eee;
  border-width: 0 1px 1px 0;
  border-style: solid;
  text-align: center;
}

.el-table /deep/ .el-table__body-wrapper tbody tr td .cell {
  padding: 0 10px;
  overflow: hidden;
  word-break: break-all;
  white-space: normal;
  line-height: 24px;
  text-overflow: ellipsis;
}

// pagination
.main-content .el-pagination /deep/ .el-pagination__total {
  margin: 0 10px 0 0;
  color: #666;
  font-weight: 400;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  height: 28px;
}

.main-content .el-pagination /deep/ .btn-prev {
  border: none;
  border-radius: 2px;
  padding: 0;
  margin: 0 5px;
  color: #666;
  background: #f4f4f5;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  min-width: 35px;
  height: 28px;
}

.main-content .el-pagination /deep/ .btn-next {
  border: none;
  border-radius: 2px;
  padding: 0;
  margin: 0 5px;
  color: #666;
  background: #f4f4f5;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  min-width: 35px;
  height: 28px;
}

.main-content .el-pagination /deep/ .btn-prev:disabled {
  border: none;
  cursor: not-allowed;
  border-radius: 2px;
  padding: 0;
  margin: 0 5px;
  color: #C0C4CC;
  background: #f4f4f5;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  height: 28px;
}

.main-content .el-pagination /deep/ .btn-next:disabled {
  border: none;
  cursor: not-allowed;
  border-radius: 2px;
  padding: 0;
  margin: 0 5px;
  color: #C0C4CC;
  background: #f4f4f5;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pager {
  padding: 0;
  margin: 0;
  display: inline-block;
  vertical-align: top;
}

.main-content .el-pagination /deep/ .el-pager .number {
  cursor: pointer;
  padding: 0 4px;
  margin: 0 5px;
  color: #666;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  border-radius: 2px;
  background: #f4f4f5;
  text-align: center;
  min-width: 30px;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pager .number:hover {
  cursor: pointer;
  padding: 0 4px;
  margin: 0 5px;
  color: #333;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  border-radius: 2px;
  background: #f4f4f5;
  text-align: center;
  min-width: 30px;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pager .number.active {
  cursor: default;
  padding: 0 4px;
  margin: 0 5px;
  color: #333;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  border-radius: 2px;
  background: rgba(230, 242, 254, 1);
  text-align: center;
  min-width: 30px;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pagination__sizes {
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pagination__sizes .el-input {
  margin: 0 5px;
  width: 100px;
  position: relative;
}

.main-content .el-pagination /deep/ .el-pagination__sizes .el-input .el-input__inner {
  border: 1px solid #DCDFE6;
  cursor: pointer;
  padding: 0 25px 0 8px;
  color: #606266;
  display: inline-block;
  font-size: 13px;
  line-height: 28px;
  border-radius: 3px;
  outline: 0;
  background: #FFF;
  width: 100%;
  text-align: center;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pagination__sizes .el-input span.el-input__suffix {
  top: 0;
  position: absolute;
  right: 0;
  height: 100%;
}

.main-content .el-pagination /deep/ .el-pagination__sizes .el-input .el-input__suffix .el-select__caret {
  cursor: pointer;
  color: #C0C4CC;
  width: 25px;
  font-size: 14px;
  line-height: 28px;
  text-align: center;
}

.main-content .el-pagination /deep/ .el-pagination__jump {
  margin: 0 0 0 24px;
  color: #606266;
  display: inline-block;
  vertical-align: top;
  font-size: 13px;
  line-height: 28px;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pagination__jump .el-input {
  border-radius: 3px;
  padding: 0 2px;
  margin: 0 2px;
  display: inline-block;
  width: 50px;
  font-size: 14px;
  line-height: 18px;
  position: relative;
  text-align: center;
  height: 28px;
}

.main-content .el-pagination /deep/ .el-pagination__jump .el-input .el-input__inner {
  border: 1px solid #DCDFE6;
  cursor: pointer;
  padding: 0 3px;
  color: #606266;
  display: inline-block;
  font-size: 14px;
  line-height: 28px;
  border-radius: 3px;
  outline: 0;
  background: #FFF;
  width: 100%;
  text-align: center;
  height: 28px;
}
</style>
