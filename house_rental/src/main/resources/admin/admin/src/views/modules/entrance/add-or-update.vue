<template>
  <div class="addEdit-block">
    <el-form
        class="add-update-preview"
        ref="ruleForm"
        :model="ruleForm"
        :rules="rules"
        label-width="140px"
        :style='{"padding":"30px","boxShadow":"0px 4px 10px 0px rgba(0,0,0,0.3020)","margin":"0 auto","borderColor":"rgba(230, 242, 254, 1)","borderRadius":"6px","borderWidth":"30px 0 0 0","width":"90%","borderStyle":"solid"}'
    >
      <el-form-item label="类型" prop="type" :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'>
        <el-select v-model="ruleForm.type" placeholder="请选择类型" @change="handleTypeChange">
          <el-option label="人脸识别" value="人脸识别"></el-option>
          <el-option label="访客登记" value="访客登记"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="姓名" prop="name" :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'>
        <el-input v-model="ruleForm.name" placeholder="姓名" :disabled="type==='info'"></el-input>
      </el-form-item>

      <el-form-item label="联系方式" prop="phone" :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'>
        <el-input v-model="ruleForm.phone" placeholder="联系方式" :disabled="type==='info'"></el-input>
      </el-form-item>

      <el-form-item label="进出时间" prop="inTime" :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'>
        <el-date-picker
            v-model="ruleForm.inTime"
            type="datetime"
            placeholder="选择时间"
            value-format="yyyy-MM-dd HH:mm:ss"
            :disabled="type==='info'">
        </el-date-picker>
      </el-form-item>

      <el-form-item label="进出方向" prop="inout" :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'>
        <el-select v-model="ruleForm.inout" placeholder="请选择方向">
          <el-option label="进入" value="进入"></el-option>
          <el-option label="出门" value="出门"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item
          label="人脸照片"
          prop="photo"
          :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'
          v-if="ruleForm.type === '人脸识别'"
      >
        <file-upload
            tip="点击上传人脸照片"
            action="file/upload"
            :limit="1"
            :fileUrls="ruleForm.photo ? ruleForm.photo : ''"
            @change="photoUploadChange"
            v-if="type!='info'"
        ></file-upload>
      </el-form-item>

      <el-form-item :style='{"padding":"0","margin":"0"}' class="btn">
        <el-button
            :style='{"border":"0","cursor":"pointer","padding":"0","margin":"0 20px 0 0","outline":"none","color":"#333","borderRadius":"4px","background":"rgba(185, 216, 255, 1)","width":"128px","lineHeight":"40px","fontSize":"14px","height":"40px"}'
            v-if="type!='info'" type="primary" class="btn-success" @click="onSubmit">提交
        </el-button>
        <el-button
            :style='{"border":"0px solid rgba(64, 158, 255, 1)","cursor":"pointer","padding":"0","margin":"0","outline":"none","color":"#fff","borderRadius":"4px","background":"rgba(198, 205, 214, 1)","width":"128px","lineHeight":"40px","fontSize":"14px","height":"40px"}'
            v-if="type!='info'" class="btn-close" @click="back()">取消
        </el-button>
        <el-button
            :style='{"border":"0px solid rgba(64, 158, 255, 1)","cursor":"pointer","padding":"0","margin":"0","outline":"none","color":"#fff","borderRadius":"4px","background":"rgba(198, 205, 214, 1)","width":"128px","lineHeight":"40px","fontSize":"14px","height":"40px"}'
            v-if="type=='info'" class="btn-close" @click="back()">返回
        </el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
export default {
  data() {
    var validatePhone = (rule, value, callback) => {
      if (!value) return callback();
      if (!/^1[3-9]\d{9}$/.test(value)) {
        callback(new Error("请输入正确的手机号码"));
      } else {
        callback();
      }
    };

    return {
      ruleForm: {
        type: '',
        name: '',
        phone: '',
        inTime: '',
        inout: '',
        photo: ''
      },
      rules: {
        type: [{ required: true, message: '类型不能为空', trigger: 'blur' }],
        name: [{ required: true, message: '姓名不能为空', trigger: 'blur' }],
        phone: [{ validator: validatePhone, trigger: 'blur' }],
        inTime: [{ required: true, message: '时间不能为空', trigger: 'blur' }],
        inout: [{ required: true, message: '进出方向不能为空', trigger: 'blur' }],
        photo: [{ required: true, message: '人脸照片不能为空', trigger: 'blur' }]
      }
    }
  },
  props: ["parent"],
  computed: {},
  created() {
  },
  methods: {
    handleTypeChange(val) {
      if(val !== '人脸识别') {
        this.ruleForm.photo = '';
      }
    },
    photoUploadChange(fileUrls) {
      this.ruleForm.photo = fileUrls;
    },
    init(id, type) {
      if (id) {
        this.id = id;
        this.type = type;
      }
      if (this.type === 'info' || this.type === 'else') {
        this.info(id);
      }
    },
    info(id) {
      this.$http({
        url: `entrance/info/${id}`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
          //解决前台上传图片后台不显示的问题
          let reg = new RegExp('../../../upload', 'g')//g代表全部
        } else {
          this.$message.error(data.msg);
        }
      });
    },
    onSubmit() {
      this.$refs.ruleForm.validate(valid => {
        if (valid) {
          // 提交前处理照片路径
          if(this.ruleForm.photo) {
            this.ruleForm.photo = this.ruleForm.photo.replace(this.$base.url, '');
          }
          var objcross = this.$storage.getObj('crossObj');

          //更新跨表属性
          var crossuserid;
          var crossrefid;
          var crossoptnum;
          if (this.type == 'cross') {
            var statusColumnName = this.$storage.get('statusColumnName');
            var statusColumnValue = this.$storage.get('statusColumnValue');
            if (statusColumnName != '') {
              var obj = this.$storage.getObj('crossObj');
              if (statusColumnName && !statusColumnName.startsWith("[")) {
                for (var o in obj) {
                  if (o == statusColumnName) {
                    obj[o] = statusColumnValue;
                  }
                }
                var table = this.$storage.get('crossTable');
                this.$http({
                  url: `${table}/update`,
                  method: "post",
                  data: obj
                }).then(({data}) => {
                });
              } else {
                crossuserid = this.$storage.get('userid');
                crossrefid = obj['id'];
                crossoptnum = this.$storage.get('statusColumnName');
                crossoptnum = crossoptnum.replace(/\[/, "").replace(/\]/, "");
              }
            }
          }
          this.$refs["ruleForm"].validate(valid => {
            if (valid) {
              if (crossrefid && crossuserid) {
                this.ruleForm.crossuserid = crossuserid;
                this.ruleForm.crossrefid = crossrefid;
                let params = {
                  page: 1,
                  limit: 10,
                  crossuserid: this.ruleForm.crossuserid,
                  crossrefid: this.ruleForm.crossrefid,
                }
                this.$http({
                  url: "entrance/page",
                  method: "get",
                  params: params
                }).then(({
                           data
                         }) => {
                  if (data && data.code === 0) {
                    if (data.data.total >= crossoptnum) {
                      this.$message.error(this.$storage.get('tips'));
                      return false;
                    } else {
                      this.$http({
                        url: `entrance/${!this.ruleForm.id ? "save" : "update"}`,
                        method: "post",
                        data: this.ruleForm
                      }).then(({data}) => {
                        if (data && data.code === 0) {
                          this.$message({
                            message: "操作成功",
                            type: "success",
                            duration: 1500,
                            onClose: () => {
                              this.parent.showFlag = true;
                              this.parent.addOrUpdateFlag = false;
                              this.parent.yonghuCrossAddOrUpdateFlag = false;
                              this.parent.search();
                              this.parent.contentStyleChange();
                            }
                          });
                        } else {
                          this.$message.error(data.msg);
                        }
                      });

                    }
                  } else {
                  }
                });
              } else {
                this.$http({
                  url: `entrance/${!this.ruleForm.id ? "save" : "update"}`,
                  method: "post",
                  data: this.ruleForm
                }).then(({data}) => {
                  if (data && data.code === 0) {
                    this.$message({
                      message: "操作成功",
                      type: "success",
                      duration: 1500,
                      onClose: () => {
                        this.parent.showFlag = true;
                        this.parent.addOrUpdateFlag = false;
                        this.parent.yonghuCrossAddOrUpdateFlag = false;
                        this.parent.search();
                        this.parent.contentStyleChange();
                      }
                    });
                  } else {
                    this.$message.error(data.msg);
                  }
                });
              }
            }
          });
        }
      });
    },
    // 获取uuid
    getUUID() {
      return new Date().getTime();
    },
    // 返回
    back() {
      this.parent.showFlag = true;
      this.parent.addOrUpdateFlag = false;
      this.parent.yonghuCrossAddOrUpdateFlag = false;
      this.parent.contentStyleChange();
    },
    touxiangUploadChange(fileUrls) {
      this.ruleForm.touxiang = fileUrls;
    },
  }
}
</script>
