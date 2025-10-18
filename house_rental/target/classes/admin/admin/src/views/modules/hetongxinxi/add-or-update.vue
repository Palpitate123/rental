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
                      label="房屋名称" prop="fangwuId">
          <el-select v-model="ruleForm.fangwuId" filterable placeholder="请选择房屋" @change="handleFangwuChange">
            <el-option
                v-for="(item,index) in fangwuOptions"
                v-bind:key="item.id"
                :label="item.fangwumingcheng"
                :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      label="租户" prop="yonghuId">
          <el-select v-model="ruleForm.yonghuId" filterable placeholder="请选择租户" @change="handleYonghuChange">
            <el-option
                v-for="(item,index) in yonghuOptions"
                v-bind:key="item.id"
                :label="item.xingming"
                :value="item.id">
            </el-option>
          </el-select>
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
                      v-if="type!='info'" label="房屋类型" prop="fangwuleixing">
          <el-input v-model="ruleForm.fangwuleixing" placeholder="房屋类型" clearable
                    :readonly="ro.fangwuleixing"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="房屋类型" prop="fangwuleixing">
          <el-input v-model="ruleForm.fangwuleixing" placeholder="房屋类型" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="房屋地址" prop="fangwudizhi">
          <el-input v-model="ruleForm.fangwudizhi" placeholder="房屋地址" clearable
                    :readonly="ro.fangwudizhi"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="房屋地址" prop="fangwudizhi">
          <el-input v-model="ruleForm.fangwudizhi" placeholder="房屋地址" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="租金" prop="zujin">
          <el-input v-model="ruleForm.zujin" placeholder="租金" clearable :readonly="ro.zujin"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="租金" prop="zujin">
          <el-input v-model="ruleForm.zujin" placeholder="租金" readonly></el-input>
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
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="房东手机号" prop="lianxishouji">
          <el-input v-model="ruleForm.lianxishouji" placeholder="房东手机号" clearable
                    :readonly="ro.lianxishouji"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="房东手机号" prop="lianxishouji">
          <el-input v-model="ruleForm.lianxishouji" placeholder="房东手机号" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="upload"
                      v-if="type!='info'&& !ro.hetongfujian" label="合同附件" prop="hetongfujian">
          <file-upload
              tip="点击上传合同附件"
              action="file/upload"
              :limit="1"
              :multiple="true"
              :fileUrls="ruleForm.hetongfujian?ruleForm.hetongfujian:''"
              @change="hetongfujianUploadChange"
          ></file-upload>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'
                      v-else-if="ruleForm.hetongfujian" label="合同附件" prop="hetongfujian">
          <el-button
              :style='{"border":"0","cursor":"pointer","padding":"0 15px","margin":"0 20px 0 0","outline":"none","color":"rgba(255, 255, 255, 1)","borderRadius":"4px","background":"rgba(198, 205, 214, 1)","width":"auto","lineHeight":"40px","fontSize":"14px","height":"40px"}'
              type="text" size="small" @click="download($base.url+ruleForm.hetongfujian)">下载
          </el-button>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'
                      v-else-if="!ruleForm.hetongfujian" label="合同附件" prop="hetongfujian">
          <el-button
              :style='{"border":"0","cursor":"pointer","padding":"0 15px","margin":"0 20px 0 0","outline":"none","color":"rgba(255, 255, 255, 1)","borderRadius":"4px","background":"rgba(198, 205, 214, 1)","width":"auto","lineHeight":"40px","fontSize":"14px","height":"40px"}'
              type="text" size="small">无
          </el-button>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="姓名" prop="xingming">
          <el-input v-model="ruleForm.xingming" placeholder="姓名" clearable :readonly="ro.xingming"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="姓名" prop="xingming">
          <el-input v-model="ruleForm.xingming" placeholder="姓名" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="手机号码" prop="shoujihaoma">
          <el-input v-model="ruleForm.shoujihaoma" placeholder="手机号码" clearable
                    :readonly="ro.shoujihaoma"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="手机号码" prop="shoujihaoma">
          <el-input v-model="ruleForm.shoujihaoma" placeholder="手机号码" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="date"
                      v-if="type!='info'" label="签订日期" prop="qiandingriqi">
          <el-date-picker
              format="yyyy 年 MM 月 dd 日"
              value-format="yyyy-MM-dd"
              v-model="ruleForm.qiandingriqi"
              type="date"
              :readonly="ro.qiandingriqi"
              placeholder="签订日期"
          ></el-date-picker>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-else-if="ruleForm.qiandingriqi" label="签订日期" prop="qiandingriqi">
          <el-input v-model="ruleForm.qiandingriqi" placeholder="签订日期" readonly></el-input>
        </el-form-item>
      </template>
      <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="textarea"
                    v-if="type!='info'" label="签订备注" prop="qiandingbeizhu">
        <el-input
            style="min-width: 200px; max-width: 600px;"
            type="textarea"
            :rows="8"
            placeholder="签订备注"
            v-model="ruleForm.qiandingbeizhu">
        </el-input>
      </el-form-item>
      <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}'
                    v-else-if="ruleForm.qiandingbeizhu" label="签订备注" prop="qiandingbeizhu">
        <span
            :style='{"fontSize":"14px","lineHeight":"40px","color":"#333","fontWeight":"500","display":"inline-block"}'>{{ ruleForm.qiandingbeizhu }}</span>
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
import {isNumber, isIntNumer, isEmail, isPhone, isMobile, isURL, checkIdCard} from "@/utils/validate";

export default {
  data() {
    return {
      id: '',
      type: '',
      fangwuOptions:[],
      yonghuOptions:[],

      ro: {
        fangwumingcheng: false,
        fangwuleixing: false,
        fangwudizhi: false,
        zujin: false,
        fangdongzhanghao: false,
        fangdongxingming: false,
        lianxishouji: false,
        hetongfujian: false,
        zhanghao: false,
        xingming: false,
        shoujihaoma: false,
        qiandingriqi: false,
        qiandingbeizhu: false,
        ispay: false,
      },


      ruleForm: {
        fangwumingcheng: '',
        fangwuleixing: '',
        fangwudizhi: '',
        zujin: '',
        fangdongzhanghao: '',
        fangdongxingming: '',
        lianxishouji: '',
        hetongfujian: '',
        zhanghao: '',
        xingming: '',
        shoujihaoma: '',
        qiandingriqi: '',
        qiandingbeizhu: '',
      },


      rules: {
        fangwumingcheng: [],
        fangwuleixing: [],
        fangwudizhi: [],
        zujin: [],
        fangdongzhanghao: [],
        fangdongxingming: [],
        lianxishouji: [],
        hetongfujian: [],
        zhanghao: [],
        xingming: [],
        shoujihaoma: [],
        qiandingriqi: [],
        qiandingbeizhu: [],
        ispay: [],
      }
    };
  },
  props: ["parent"],
  computed: {},
  created() {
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
          if (o == 'fangwumingcheng') {
            this.ruleForm.fangwumingcheng = obj[o];
            this.ro.fangwumingcheng = true;
            continue;
          }
          if (o == 'fangwuleixing') {
            this.ruleForm.fangwuleixing = obj[o];
            this.ro.fangwuleixing = true;
            continue;
          }
          if (o == 'fangwudizhi') {
            this.ruleForm.fangwudizhi = obj[o];
            this.ro.fangwudizhi = true;
            continue;
          }
          if (o == 'zujin') {
            this.ruleForm.zujin = obj[o];
            this.ro.zujin = true;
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
          if (o == 'lianxishouji') {
            this.ruleForm.lianxishouji = obj[o];
            this.ro.lianxishouji = true;
            continue;
          }
          if (o == 'hetongfujian') {
            this.ruleForm.hetongfujian = obj[o];
            this.ro.hetongfujian = true;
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
          if (o == 'shoujihaoma') {
            this.ruleForm.shoujihaoma = obj[o];
            this.ro.shoujihaoma = true;
            continue;
          }
          if (o == 'qiandingriqi') {
            this.ruleForm.qiandingriqi = obj[o];
            this.ro.qiandingriqi = true;
            continue;
          }
          if (o == 'qiandingbeizhu') {
            this.ruleForm.qiandingbeizhu = obj[o];
            this.ro.qiandingbeizhu = true;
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
        } else {
          this.$message.error(data.msg);
        }
      });

      //房屋信息
      this.$http({
        url: `fangyuanxinxi/page?page=1&limit=9999999`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.fangwuOptions = data.data.list;
        }
      });

      //租户信息
      this.$http({
        url: `yonghu/page?page=1&limit=9999999`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.yonghuOptions = data.data.list;
        }
      });


    },
    // 多级联动参数

    info(id) {
      this.$http({
        url: `hetongxinxi/info/${id}`,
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

    handleFangwuChange(id){
      this.$http({
        url: `fangyuanxinxi/info/` + id,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.ruleForm.fangwumingcheng = data.data.fangwumingcheng;
          this.ruleForm.fangwuleixing = data.data.fangwuleixing;
          this.ruleForm.fangwudizhi = data.data.fangwudizhi;
          this.ruleForm.zujin = data.data.zujin;
          this.ruleForm.fangdongxingming = data.data.fangdongxingming;
          this.ruleForm.lianxishouji = data.data.lianxishouji;
          this.ruleForm.fangwuId = id;
        }
      });
    },
    handleYonghuChange(id){
      this.$http({
        url: `yonghu/info/` + id,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.ruleForm.xingming = data.data.xingming;
          this.ruleForm.shoujihaoma = data.data.shoujihaoma;
          this.ruleForm.yonghuId = id;
        }
      });
    },
    // 提交
    onSubmit() {


      if (this.ruleForm.hetongfujian != null) {
        this.ruleForm.hetongfujian = this.ruleForm.hetongfujian.replace(new RegExp(this.$base.url, "g"), "");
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
              url: "hetongxinxi/page",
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
                    url: `hetongxinxi/${!this.ruleForm.id ? "save" : "update"}`,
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
                          this.parent.hetongxinxiCrossAddOrUpdateFlag = false;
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
              url: `hetongxinxi/${!this.ruleForm.id ? "save" : "update"}`,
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
                    this.parent.hetongxinxiCrossAddOrUpdateFlag = false;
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
      this.parent.hetongxinxiCrossAddOrUpdateFlag = false;
      this.parent.contentStyleChange();
    },
    hetongfujianUploadChange(fileUrls) {
      this.ruleForm.hetongfujian = fileUrls;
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
