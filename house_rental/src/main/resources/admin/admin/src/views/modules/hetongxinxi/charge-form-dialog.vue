<template>
  <el-dialog
      :title="currentData ? '编辑收费' : '新增收费'"
      :visible.sync="localVisible"
      width="600px"
      @closed="handleClose"
      append-to-body>
    <el-form
        ref="chargeForm"
        :model="form"
        :rules="rules"
        label-width="100px"
        :style='{"padding":"20px","boxShadow":"0 2px 12px rgba(0,0,0,.1)"}'>

      <el-form-item label="收费类型" prop="type">
        <el-select
            v-model="form.type"
            placeholder="请选择类型"
            :style='{"width":"100%"}'>
          <el-option
              v-for="item in typeOptions"
              :key="item"
              :label="item"
              :value="item">
          </el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="金额" prop="price">
        <el-input
            v-model="form.price"
            :rows="3"
            placeholder="请输入金额">
        </el-input>
      </el-form-item>

      <el-form-item label="收取时间" prop="createTime">
        <el-date-picker
            v-model="form.createTime"
            type="datetime"
            value-format="yyyy-MM-dd HH:mm:ss"
            placeholder="选择日期时间"
            :style='{"width":"100%"}'>
        </el-date-picker>
      </el-form-item>

      <el-form-item label="备注说明" prop="description">
        <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入备注">
        </el-input>
      </el-form-item>

      <el-form-item class="dialog-footer">
        <el-button @click="visible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">提交</el-button>
      </el-form-item>
    </el-form>
  </el-dialog>
</template>

<script>
export default {
  props: {
    visible: Boolean,
    currentData: Object,
    hetongId: Number
  },
  data() {
    return {
      // 添加本地 visible 状态
      localVisible: this.visible,
      form: this.getInitForm(),
      rules: {
        type: [{ required: true, message: '请选择收费类型', trigger: 'change' }],
        price: [{ required: true, message: '请输入金额', trigger: 'blur' }],
        createTime: [{ required: true, message: '请选择收取时间', trigger: 'change' }]
      },
      typeOptions: ['房租', '收入押金', '水费', '电费', '退还押金', '其他']
    }
  },
  watch: {
    // 监听父组件传入的 visible 变化
    visible(val) {
      // 每次打开弹窗时重置表单
      this.form = this.getInitForm()
      if (this.currentData) {
        // 编辑模式：合并当前数据
        this.form = {
          ...this.currentData,
          // 处理时间格式（如果后端返回的是字符串）
          createTime: null
        }
      }
      this.localVisible = val
    },
    // 监听本地 visible 变化同步到父组件
    localVisible(val) {
      this.$emit('update:visible', val)
    }
  },
  created() {
    this.form.hetongId = this.hetongId
    console.log(this.currentData)
    if(this.currentData && this.currentData.id){
      this.form = this.currentData
    }
    console.log(this.hetongId)
  },
  methods: {
    // 初始化表单数据的方法
    getInitForm() {
      return {
        hetongId: this.hetongId, // 确保关联合同ID
        type: '',
        createTime: null, // 默认当前时间
        description: ''
      }
    },
    async submitForm() {
      console.log(this.currentData)
      this.$refs.chargeForm.validate(async valid => {
        if (valid) {
          const url = this.form.id ? `charge/update` : `charge/save`
          const { data } = await this.$http({
            url,
            method: 'post',
            data: this.form
          })

          if (data.code === 0) {
            this.$message.success('操作成功')
            this.localVisible = false // 关闭弹窗
            this.$emit('refresh')
            // 重置表单数据（重要！）
            this.form = this.getInitForm()
          }
        }
      })
    },
    handleClose() {
      // 重置表单
      this.form = {
        hetongId: this.hetongId,
        type: '',
        createTime: '',
        description: ''
      }
      // 重置校验
      this.$nextTick(() => {
        this.$refs.chargeForm.clearValidate()
      })
    }
  }
}
</script>
