<template>
  <div class="addEdit-block" style="width: 100%;">
    <el-form
        :style='{"padding":"30px","boxShadow":"0px 4px 10px 0px rgba(0,0,0,0.3020)","margin":"0 auto","borderColor":"rgba(230, 242, 254, 1)","borderRadius":"6px","borderWidth":"30px 0 0 0","width":"90%","borderStyle":"solid"}'
        class="add-update-preview"
        ref="ruleForm"
        :model="ruleForm"
        :rules="rules"
        label-width="140px"
    >
      <template>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="维修编号" prop="tousubianhao">
          <el-input v-model="ruleForm.tousubianhao" placeholder="维修编号" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-else-if="ruleForm.tousubianhao" label="维修编号" prop="tousubianhao">
          <el-input v-model="ruleForm.tousubianhao" placeholder="维修编号" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="房屋名称" prop="fangwumingcheng">
          <el-input v-model="ruleForm.fangwumingcheng" placeholder="房屋名称" clearable
                    :readonly="ro.fangwumingcheng"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="房屋名称" prop="fangwumingcheng">
          <el-input v-model="ruleForm.fangwumingcheng" placeholder="房屋名称" readonly></el-input>
        </el-form-item>

        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="房东姓名" prop="fangdongxingming">
          <el-input v-model="ruleForm.fangdongxingming" placeholder="房东姓名" clearable
                    :readonly="ro.fangdongxingming"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="房东姓名" prop="fangdongxingming">
          <el-input v-model="ruleForm.fangdongxingming" placeholder="房东姓名" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="date"
                      v-if="type!='info'" label="维修时间" prop="tousushijian">
          <el-date-picker
              value-format="yyyy-MM-dd HH:mm:ss"
              v-model="ruleForm.tousushijian"
              type="datetime"
              :readonly="ro.tousushijian"
              placeholder="维修时间"
          ></el-date-picker>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-else-if="ruleForm.tousushijian" label="维修时间" prop="tousushijian">
          <el-input v-model="ruleForm.tousushijian" placeholder="维修时间" readonly></el-input>
        </el-form-item>

        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="姓名" prop="xingming">
          <el-input v-model="ruleForm.xingming" placeholder="姓名" clearable :readonly="ro.xingming"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="姓名" prop="xingming">
          <el-input v-model="ruleForm.xingming" placeholder="姓名" readonly></el-input>
        </el-form-item>
      </template>
      <el-form-item :style='{"width":"90%","margin":"0 2% 20px 0","display":"inline-block"}' v-if="type!='info'"
                    label="维修内容" prop="tousuneirong">
        <editor
            style="min-width: 200px; max-width: 600px;"
            v-model="ruleForm.tousuneirong"
            class="editor"
            action="file/upload">
        </editor>
      </el-form-item>
      <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'
                    v-else-if="ruleForm.tousuneirong" label="维修内容" prop="tousuneirong">
        <span
            :style='{"fontSize":"14px","lineHeight":"40px","color":"#333","fontWeight":"500","display":"inline-block"}'
            v-html="ruleForm.tousuneirong"></span>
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
// 数字，邮件，手机，url，身份证校验
export default {
  data() {

    return {
      id: '',
      type: '',


      ro: {
        tousubianhao: false,
        fangwumingcheng: false,
        fangdongzhanghao: false,
        fangdongxingming: false,
        tousuneirong: false,
        tousushijian: false,
        zhanghao: false,
        xingming: false,
        sfsh: false,
        shhf: false,
      },


      ruleForm: {
        tousubianhao: this.getUUID(),
        fangwumingcheng: '',
        fangdongzhanghao: '',
        fangdongxingming: '',
        tousuneirong: '',
        tousushijian: '',
        zhanghao: '',
        xingming: '',
        shhf: '',
      },


      rules: {
        tousubianhao: [],
        fangwumingcheng: [],
        fangdongzhanghao: [],
        fangdongxingming: [],
        tousuneirong: [],
        tousushijian: [],
        zhanghao: [],
        xingming: [],
        sfsh: [],
        shhf: [],
      }
    };
  },
  props: ["parent"],
  computed: {},
  created() {
    this.ruleForm.tousushijian = this.getCurDateTime()
  },
  methods: {

    // 下载
    download(file) {
      window.open(`${file}`)
    },
    // 初始化
    init(id, type) {
      if (id) {
        this.id = id;
        this.type = type;
      }
      if (this.type == 'info' || this.type == 'else') {
        this.info(id);
      } else if (this.type == 'logistics') {
        this.logistics = false;
        this.info(id);
      } else if (this.type == 'cross') {
        var obj = this.$storage.getObj('crossObj');
        for (var o in obj) {
          if (o == 'tousubianhao') {
            this.ruleForm.tousubianhao = obj[o];
            this.ro.tousubianhao = true;
            continue;
          }
          if (o == 'fangwumingcheng') {
            this.ruleForm.fangwumingcheng = obj[o];
            this.ro.fangwumingcheng = true;
            continue;
          }
          if (o == 'fangdongzhanghao') {
            this.ruleForm.fangdongzhanghao = obj[o];
            this.ro.fangdongzhanghao = true;
            continue;
          }
          if (o == 'fangdongxingming') {
            this.ruleForm.fangdongxingming = obj[o];
            this.ro.fangdongxingming = true;
            continue;
          }
          if (o == 'tousuneirong') {
            this.ruleForm.tousuneirong = obj[o];
            this.ro.tousuneirong = true;
            continue;
          }
          if (o == 'tousushijian') {
            this.ruleForm.tousushijian = obj[o];
            this.ro.tousushijian = true;
            continue;
          }
          if (o == 'zhanghao') {
            this.ruleForm.zhanghao = obj[o];
            this.ro.zhanghao = true;
            continue;
          }
          if (o == 'xingming') {
            this.ruleForm.xingming = obj[o];
            this.ro.xingming = true;
            continue;
          }
        }


      }


      // 获取用户信息
      this.$http({
        url: `${this.$storage.get('sessionTable')}/session`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {

          var json = data.data;
          if (json.zhanghao != '' && json.zhanghao && this.$storage.get("role") != "管理员") {
            this.ruleForm.zhanghao = json.zhanghao
            this.ro.zhanghao = true;
          }
          if (json.xingming != '' && json.xingming && this.$storage.get("role") != "管理员") {
            this.ruleForm.xingming = json.xingming
            this.ro.xingming = true;
          }
        } else {
          this.$message.error(data.msg);
        }
      });


    },
    // 多级联动参数

    info(id) {
      this.$http({
        url: `tousuxinxi/info/${id}`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
          //解决前台上传图片后台不显示的问题
          let reg = new RegExp('../../../upload', 'g')//g代表全部
          this.ruleForm.tousuneirong = this.ruleForm.tousuneirong.replace(reg, '../../../house_rental/upload');
        } else {
          this.$message.error(data.msg);
        }
      });
    },


    // 提交
    onSubmit() {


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
              url: "tousuxinxi/page",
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
                    url: `tousuxinxi/${!this.ruleForm.id ? "save" : "update"}`,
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
                          this.parent.tousuxinxiCrossAddOrUpdateFlag = false;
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
              url: `tousuxinxi/${!this.ruleForm.id ? "save" : "update"}`,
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
                    this.parent.tousuxinxiCrossAddOrUpdateFlag = false;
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
    },
    // 获取uuid
    getUUID() {
      return new Date().getTime();
    },
    // 返回
    back() {
      this.parent.showFlag = true;
      this.parent.addOrUpdateFlag = false;
      this.parent.tousuxinxiCrossAddOrUpdateFlag = false;
      this.parent.contentStyleChange();
    },
  }
};
</script>
<style lang="scss" scoped>
.amap-wrapper {
  width: 100%;
  height: 500px;
}

.search-box {
  position: absolute;
}

.el-date-editor.el-input {
  width: auto;
}

.add-update-preview .el-form-item /deep/ .el-form-item__label {
  padding: 0 20px 0 0;
  color: #666;
  font-weight: 500;
  width: 140px;
  font-size: 14px;
  line-height: 40px;
  text-align: right;
}

.add-update-preview .el-form-item /deep/ .el-form-item__content {
  margin-left: 140px;
}

.add-update-preview .el-input /deep/ .el-input__inner {
  border: 2px solid rgba(198, 205, 214, 1);
  border-radius: 4px;
  padding: 0 12px;
  outline: none;
  color: #333;
  width: 250px;
  font-size: 14px;
  height: 40px;
}

.add-update-preview .el-select /deep/ .el-input__inner {
  border: 2px solid rgba(198, 205, 214, 1);
  border-radius: 4px;
  padding: 0 10px;
  outline: none;
  color: #333;
  width: 200px;
  font-size: 14px;
  height: 40px;
}

.add-update-preview .el-date-editor /deep/ .el-input__inner {
  border: 2px solid rgba(198, 205, 214, 1);
  border-radius: 4px;
  padding: 0 10px 0 30px;
  outline: none;
  color: #333;
  width: 200px;
  font-size: 14px;
  height: 40px;
}

.add-update-preview /deep/ .el-upload--picture-card {
  background: transparent;
  border: 0;
  border-radius: 0;
  width: auto;
  height: auto;
  line-height: initial;
  vertical-align: middle;
}

.add-update-preview /deep/ .upload .upload-img {
  border: 2px dashed rgba(198, 205, 214, 1);
  cursor: pointer;
  border-radius: 6px;
  color: rgba(198, 205, 214, 1);
  width: 150px;
  font-size: 32px;
  line-height: 150px;
  text-align: center;
  height: 150px;
}

.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
  border: 2px dashed rgba(198, 205, 214, 1);
  cursor: pointer;
  border-radius: 6px;
  color: rgba(198, 205, 214, 1);
  width: 150px;
  font-size: 32px;
  line-height: 150px;
  text-align: center;
  height: 150px;
}

.add-update-preview /deep/ .el-upload .el-icon-plus {
  border: 2px dashed rgba(198, 205, 214, 1);
  cursor: pointer;
  border-radius: 6px;
  color: rgba(198, 205, 214, 1);
  width: 150px;
  font-size: 32px;
  line-height: 150px;
  text-align: center;
  height: 150px;
}

.add-update-preview .el-textarea /deep/ .el-textarea__inner {
  border: 2px dashed rgba(198, 205, 214, 1);
  border-radius: 4px;
  padding: 12px;
  outline: none;
  color: #333;
  width: 300px;
  font-size: 14px;
  height: 120px;
}
</style>
