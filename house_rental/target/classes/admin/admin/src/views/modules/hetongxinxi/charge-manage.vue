<template>
  <el-dialog
      title="收费管理"
      :visible.sync="visible"
      width="80%"
      append-to-body
      :close-on-click-modal="false">
    <div class="main-content">
      <el-form class="center-form-pv" :style='{"width":"90%","margin":"0 auto 20px"}' :inline="true">
        <el-row :style='{"margin":"20px 0","display":"flex"}'>
          <el-button
              v-if="isAuth('hetongxinxi','新增收费')"
              :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 0 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(222, 239, 255, 1)","width":"auto","fontSize":"14px","height":"40px"}'
              type="success"
              @click="handleAddCharge">新增收费
          </el-button>
        </el-row>
      </el-form>

      <el-table
          :data="chargeList"
          :style='{"padding":"0","borderColor":"rgba(234, 243, 255, 1)","margin":"0 auto","borderRadius":"10px","borderWidth":"0 6px 6px","background":"#fff","width":"90%","borderStyle":"solid"}'>
        <el-table-column prop="type" label="收费类型"></el-table-column>
        <el-table-column prop="create_time" label="收取时间">
          <template slot-scope="scope">
            {{ scope.row.createTime}}
          </template>
        </el-table-column>
        <el-table-column prop="price" label="金额">
          <template slot-scope="scope">
            {{ scope.row.price}}
          </template>
        </el-table-column>
        <el-table-column prop="description" label="备注"></el-table-column>
        <el-table-column width="250" label="操作" v-if="isAuth('hetongxinxi','新增收费')">
          <template slot-scope="scope">
            <el-button
                v-if="isAuth('hetongxinxi','新增收费')"
                :style='{"border":"0","cursor":"pointer","padding":"0 12px","margin":"0 5px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"12px","height":"28px"}'
                type="primary"
                size="mini"
                @click="handleEditCharge(scope.row)">编辑
            </el-button>
            <el-button
                v-if="isAuth('hetongxinxi','新增收费')"
                :style='{"border":"0","cursor":"pointer","padding":"0 12px","margin":"0 5px 5px 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(230, 242, 254, 1)","width":"auto","fontSize":"12px","height":"28px"}'
                type="danger"
                size="mini"
                @click="handleDeleteCharge(scope.row.id)">删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 新增/编辑弹窗 -->
    <charge-form-dialog
        ref="chargeForm"
        :visible.sync="formVisible"
        @update:visible="val => formVisible = val"
        :current-data="currentCharge"
        :hetong-id="currentHetongId"
        @refresh="getChargeList">
    </charge-form-dialog>
  </el-dialog>
</template>

<script>
import ChargeFormDialog from './charge-form-dialog'

export default {
  components: { ChargeFormDialog },
  data() {
    return {
      visible: false,
      currentHetongId: null,
      chargeList: [],
      formVisible: false,
      currentCharge: null
    }
  },
  methods: {
    init(hetongId) {
      this.currentHetongId = hetongId
      this.visible = true
      this.getChargeList()
    },
    // 获取收费列表
    async getChargeList() {
      const { data } = await this.$http({
        url: 'charge/page',
        method: 'get',
        params: {
          hetongId: this.currentHetongId,
          page: 1,
          limit: 100
        }
      })
      if (data.code === 0) {
        this.chargeList = data.data.list
      }
    },
    // 新增收费
    handleAddCharge() {
      this.currentCharge = null
      this.formVisible = true
    },
    // 编辑收费
    handleEditCharge(row) {
      this.currentCharge = { ...row }
      this.formVisible = true
    },
    // 删除收费
    async handleDeleteCharge(id) {
      await this.$confirm('确定删除该收费记录吗？', '提示')
      const { data } = await this.$http({
        url: `charge/delete/${id}`,
        method: 'post'
      })
      if (data.code === 0) {
        this.getChargeList()
      }
    }
  }
}
</script>
