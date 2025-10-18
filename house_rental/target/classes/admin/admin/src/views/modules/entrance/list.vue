<template>
  <div class="main-content">
    <!-- 列表页 -->
    <template v-if="showFlag">
      <el-form class="center-form-pv" :style='{"width":"90%","margin":"0 auto 20px"}' :inline="true" :model="searchForm">
        <el-row :style='{"display":"block"}' >
          <div :style='{"margin":"0 30px 0 0","display":"inline-block"}'>
            <label :style='{"margin":"0 10px 0 0","color":"#333","textAlign":"center","display":"inline-block","width":"auto","lineHeight":"40px","fontSize":"16px","fontWeight":"500","height":"40px"}' class="item-label">姓名</label>
            <el-input v-model="searchForm.name" placeholder="姓名" clearable></el-input>
          </div>
          <div :style='{"margin":"0 30px 0 0","display":"inline-block"}'>
            <label class="item-label">类型</label>
            <el-select v-model="searchForm.type" placeholder="类型" clearable>
              <el-option label="人脸识别" value="人脸识别"></el-option>
              <el-option label="访客登记" value="访客登记"></el-option>
            </el-select>
          </div>
          <el-button :style='{"cursor":"pointer","padding":"0 24px","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(236, 242, 249, 1)","width":"auto","fontSize":"14px","height":"40px"}' type="success" @click="search()">查询</el-button>
        </el-row>
        <el-row :style='{"margin":"20px 0","display":"flex"}'>
          <el-button :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 0 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(222, 239, 255, 1)","width":"auto","fontSize":"14px","height":"40px"}' v-if="isAuth('entrance','新增')" type="success" @click="addOrUpdateHandler()">新增</el-button>
          <el-button :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 0 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(222, 239, 255, 1)","width":"auto","fontSize":"14px","height":"40px"}' v-if="isAuth('entrance','删除')" :disabled="dataListSelections.length <= 0" type="danger" @click="deleteHandler()">删除</el-button>
        </el-row>
      </el-form>

      <el-table class="tables"
                :stripe='true'
                :style='{"padding":"0","borderColor":"rgba(234, 243, 255, 1)","margin":"0 auto","borderRadius":"10px","borderWidth":"0 6px 6px","background":"#fff","width":"90%","borderStyle":"solid"}'
                v-if="isAuth('entrance','查看')"
                :data="dataList"
                v-loading="dataListLoading"
                @selection-change="selectionChangeHandler">
        <el-table-column :resizable='true' type="selection" align="center" width="50"></el-table-column>
        <el-table-column :resizable='true' :sortable='false' label="索引" type="index" width="50" />
        <el-table-column :resizable='true' :sortable='false' prop="type" label="类型"></el-table-column>
        <el-table-column :resizable='true' :sortable='false' prop="name" label="姓名"></el-table-column>
        <el-table-column :resizable='true' :sortable='false' prop="phone" label="联系方式"></el-table-column>
        <el-table-column :resizable='true' :sortable='false' prop="inTime" label="时间">
          <template slot-scope="scope">
            {{ scope.row.inTime}}
          </template>
        </el-table-column>
        <el-table-column :resizable='true' :sortable='false' prop="inout" label="进出方向"></el-table-column>
        <el-table-column :resizable='true' :sortable='false' prop="photo" width="200" label="识别照片">
          <template slot-scope="scope">
            <div v-if="scope.row.photo && scope.row.type === '人脸识别'">
              <img v-if="scope.row.photo.substring(0,4)=='http'" :src="scope.row.photo" width="100" height="100">
              <img v-else :src="$base.url+scope.row.photo" width="100" height="100">
            </div>
            <div v-else>无照片</div>
          </template>
        </el-table-column>
        <el-table-column width="300" label="操作">
          <template slot-scope="scope">
            <el-button :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                       v-if="isAuth('entrance','查看')" type="success" size="mini" @click="addOrUpdateHandler(scope.row.id,'info')">详情</el-button>
            <el-button :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                       v-if="isAuth('entrance','修改')" type="primary" size="mini" @click="addOrUpdateHandler(scope.row.id)">修改</el-button>
            <el-button :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"14px","height":"32px"}'
                       v-if="isAuth('entrance','删除')" type="danger" size="mini" @click="deleteHandler(scope.row.id)">删除</el-button>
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
    </template>

    <add-or-update v-if="addOrUpdateFlag" :parent="this" ref="addOrUpdate"></add-or-update>
  </div>
</template>

<script>
import AddOrUpdate from "./add-or-update";
export default {
  data() {
    return {
      searchForm: { name: null, type: null },
      dataList: [],
      pageIndex: 1,
      pageSize: 10,
      totalPage: 0,
      addOrUpdateFlag:false,
      showFlag:true,
      dataListLoading: false,
      dataListSelections: [],
      layouts: ["total","prev","pager","next","sizes","jumper"],
    };
  },
  created() {
    this.init();
    this.getDataList();
    this.contentStyleChange()
  },
  mounted() {
  },
  filters: {
    htmlfilter: function (val) {
      return val.replace(/<[^>]*>/g).replace(/undefined/g,'');
    }
  },
  components: { AddOrUpdate },
  methods: {
    contentStyleChange() {
      this.contentPageStyleChange()
    },
    // 分页
    contentPageStyleChange(){
      let arr = []
    },
    init () {
    },
    search() {
      this.pageIndex = 1;
      this.getDataList();
    },
    getDataList() {
      this.dataListLoading = true;
      let params = {
        page: this.pageIndex,
        limit: this.pageSize,
        sort: 'id',
        order: 'desc',
        ...this.searchForm
      }
      this.$http({
        url: "entrance/page",
        method: "get",
        params
      }).then(({ data }) => {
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
    addOrUpdateHandler(id,type) {
      this.showFlag = false;
      this.addOrUpdateFlag = true;
      this.crossAddOrUpdateFlag = false;
      if(type!='info'){
        type = 'else';
      }
      this.$nextTick(() => {
        this.$refs.addOrUpdate.init(id,type);
      });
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
          url: "entrance/delete",
          method: "post",
          data: ids
        }).then(({ data }) => {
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
