<template>
  <el-dialog
      :title="formTitle"
      :visible.sync="localVisible"
      width="600px"
      append-to-body
      @closed="handleClose">
    <el-form
        ref="form"
        :model="form"
        :rules="rules"
        label-width="100px"
        label-position="right">

      <el-form-item label="设备名称" prop="title">
        <el-input v-model="form.title" placeholder="请输入设备名称"/>
      </el-form-item>

      <el-form-item label="设备状态" prop="status">
        <el-select v-model="form.status" placeholder="请选择状态">
          <el-option
              v-for="item in statusOptions"
              :key="item"
              :label="item"
              :value="item"/>
        </el-select>
      </el-form-item>

      <el-form-item label="设备照片" prop="photo">
        <file-upload
            tip="点击上传设备照片"
            action="file/upload"
            :limit="1"
            :fileUrls="form.photo ? form.photo : ''"
            @change="handlePhotoChange"
        ></file-upload>
      </el-form-item>

      <el-form-item label="设备编号" prop="number">
        <el-input v-model="form.number" disabled>
          <el-button
              slot="append"
              icon="el-icon-refresh"
              @click="generateNumber">生成编号
          </el-button>
        </el-input>
      </el-form-item>


      <el-form-item label="备注说明" prop="description">
        <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息"/>
      </el-form-item>

      <div class="dialog-footer">
        <el-button @click="localVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">提交</el-button>
      </div>
    </el-form>
  </el-dialog>
</template>

<script>
export default {
  props: {
    visible: Boolean,
    currentData: Object,
    plotId: Number
  },
  data() {
    return {
      localVisible: this.visible,
      form: this.initForm(),
      statusOptions: ['正常', '损坏'],
      rules: {
        title: [{ required: true, message: '设备名称不能为空', trigger: 'blur' }],
        status: [{ required: true, message: '请选择设备状态', trigger: 'change' }],
        photo: [{ required: true, message: '请上传设备照片', trigger: 'change' }],
        number: [{ required: true, message: '请生成设备编号', trigger: 'blur' }]
      }
    }
  },
  computed: {
    formTitle() {
      return this.currentData ? '编辑摄像头' : '新增摄像头'
    }
  },
  watch: {
    visible(val) {
      this.localVisible = val
      if (val) {
        this.form = this.currentData ? { ...this.currentData } : this.initForm()
        if (!this.currentData) this.generateNumber()
      }
    },
    localVisible(val) {
      this.$emit('update:visible', val)
    }
  },
  methods: {
    initForm() {
      return {
        id: null,
        plotId: this.plotId,
        title: '',
        status: '',
        photo: '',
        number: '',
        createTime: null,
        description: ''
      }
    },
    generateNumber() {
      const timestamp = Date.now().toString().slice(-9)
      const random = Math.floor(Math.random() * 9000) + 1000
      this.form.number = `CAM-${timestamp}${random}`
    },
    handlePhotoChange(fileUrls) {
      this.form.photo = fileUrls
    },
    async submitForm() {
      this.$refs.form.validate(async valid => {
        if (valid) {
          try {
            console.log(this.$base.url)
            if(this.form.photo) {
              this.form.photo = this.form.photo.replace(this.$base.url, '');
            }
            const url = this.form.id ? '/camera/update' : '/camera/save'
            const { data } = await this.$http({
              url,
              method: 'post',
              data:this.form
            })
            if (data.code === 0) {
              this.$message.success('操作成功')
              this.$emit('refresh')
              this.localVisible = false
            }
          } catch (e) {
            console.error('提交失败:', e)
          }
        }
      })
    },
    handleClose() {
      this.$refs.form.resetFields()
    }
  }
}
</script>

<style scoped>
.dialog-footer {
  text-align: right;
  margin-top: 20px;
}

.el-select {
  width: 100%;
}
</style>
