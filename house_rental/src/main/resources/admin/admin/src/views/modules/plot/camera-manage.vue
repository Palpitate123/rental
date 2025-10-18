<template>
  <div class="main-content">
    <el-dialog
        title="摄像头管理"
        :visible.sync="dialogVisible"
        width="80%"
        append-to-body
        @closed="handleClose">
      <div class="operation-header">
        <el-button
            type="primary"
            icon="el-icon-plus"
            :style='{"border":"0","cursor":"pointer","padding":"0 24px","margin":"0 10px 0 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(222, 239, 255, 1)","width":"auto","fontSize":"14px","height":"40px"}'
            @click="handleAdd">新增摄像头</el-button>
      </div>

      <el-table
          :data="cameraList"
          :style='{"padding":"0","borderColor":"rgba(234, 243, 255, 1)","margin":"0 auto","borderRadius":"10px","borderWidth":"0 6px 6px","background":"#fff","width":"90%","borderStyle":"solid"}'>
          v-loading="loading">
        <el-table-column prop="number" label="编号" width="150" align="center"></el-table-column>
        <el-table-column prop="title" label="设备名称" width="180"></el-table-column>
        <el-table-column label="状态" width="120" align="center">
          <template slot-scope="scope">
            <el-tag
                :type="scope.row.status === '正常' ? 'success' : 'danger'"
                effect="dark">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="设备照片" width="150" align="center">
          <template slot-scope="scope">
            <div v-if="scope.row.photo" class="img-box">
              <img :src="getImgUrl(scope.row.photo)" alt="摄像头照片">
            </div>
            <span v-else>无照片</span>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" align="center">
          <template slot-scope="scope">
            {{ scope.row.createTime}}
          </template>
        </el-table-column>
        <el-table-column prop="description" label="备注说明"></el-table-column>
        <el-table-column label="操作" width="220" fixed="right" align="center">
          <template slot-scope="scope">
            <el-button
                type="primary"
                size="mini"
                :style="miniButtonStyle"
                @click="handleEdit(scope.row)">编辑</el-button>
            <el-button
                type="danger"
                size="mini"
                :style="miniButtonStyle"
                @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <camera-form-dialog
          ref="formDialog"
          :visible.sync="formVisible"
          :current-data="currentCamera"
          :plot-id="currentPlotId"
          @refresh="loadData"/>
    </el-dialog>
  </div>
</template>

<script>
import CameraFormDialog from './camera-form-dialog'

export default {
  components: { CameraFormDialog },
  data() {
    return {
      dialogVisible: false,
      formVisible: false,
      currentPlotId: null,
      cameraList: [],
      currentCamera: null,
      loading: false,
      buttonStyle: {
        backgroundColor: '#409EFF',
        borderColor: '#409EFF',
        color: '#fff',
        marginBottom: '20px'
      },
      miniButtonStyle: {
        padding: '7px 12px',
        borderRadius: '4px'
      },
      tableStyle: {
        border: '1px solid #EBEEF5',
        borderRadius: '8px',
        boxShadow: '0 2px 12px 0 rgba(0,0,0,.1)'
      }
    }
  },
  methods: {
    init(plotId) {
      this.currentPlotId = plotId
      this.dialogVisible = true
      this.loadData()
    },
    async loadData() {
      const { data } = await this.$http({
        url: 'camera/page',
        method: 'get',
        params: {
          plotId: this.currentPlotId,
          page: 1,
          limit: 100
        }
      })
      if (data.code === 0) {
        this.cameraList = data.data.list
      }
    },
    handleAdd() {
      this.currentCamera = null
      this.formVisible = true
    },
    handleEdit(row) {
      this.currentCamera = { ...row }
      this.formVisible = true
    },
    async handleDelete(id) {
      await this.$confirm('确定删除该摄像头吗？', '提示', { type: 'warning' })
      const { data } = await this.$http.post('/camera/delete', { id })
      if (data.code === 0) {
        this.$message.success('删除成功')
        this.loadData()
      }
    },
    getImgUrl(url) {
      return url.startsWith('http') ? url : this.$base.url + url
    },
    handleClose() {
      this.currentPlotId = null
      this.cameraList = []
    }
  }
}
</script>

<style scoped>
.img-box {
  width: 100px;
  height: 100px;
  margin: 0 auto;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    border-radius: 4px;
  }
}

.operation-header {
  margin-bottom: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
