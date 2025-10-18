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
                      v-if="type!='info'" label="房屋名称" prop="fangwumingcheng">
          <el-input v-model="ruleForm.fangwumingcheng" placeholder="房屋名称" clearable
                    :readonly="ro.fangwumingcheng"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="房屋名称" prop="fangwumingcheng">
          <el-input v-model="ruleForm.fangwumingcheng" placeholder="房屋名称" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="select"
                      v-if="type!='info'" label="房屋类型" prop="fangwuleixing">
          <el-select :disabled="ro.fangwuleixing" v-model="ruleForm.fangwuleixing" placeholder="请选择房屋类型">
            <el-option
                v-for="(item,index) in fangwuleixingOptions"
                v-bind:key="index"
                :label="item"
                :value="item">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="房屋类型" prop="fangwuleixing">
          <el-input v-model="ruleForm.fangwuleixing"
                    placeholder="房屋类型" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"90%","margin":"0 2% 20px 0","display":"inline-block"}' class="upload"
                      v-if="type!='info' && !ro.fangwutupian" label="房屋图片" prop="fangwutupian">
          <file-upload
              tip="点击上传房屋图片"
              action="file/upload"
              :limit="3"
              :multiple="true"
              :fileUrls="ruleForm.fangwutupian?ruleForm.fangwutupian:''"
              @change="fangwutupianUploadChange"
          ></file-upload>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="upload"
                      v-else-if="ruleForm.fangwutupian" label="房屋图片" prop="fangwutupian">
          <img class="upload-img" style="margin-right:20px;" v-bind:key="index"
               v-for="(item,index) in ruleForm.fangwutupian.split(',')" :src="$base.url+item" width="100" height="100">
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
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="select"
                      v-if="type!='info'" label="状态" prop="zhuangtai">
          <el-select :disabled="ro.zhuangtai" v-model="ruleForm.zhuangtai" placeholder="请选择状态">
            <el-option
                v-for="(item,index) in zhuangtaiOptions"
                v-bind:key="index"
                :label="item"
                :value="item">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="状态" prop="zhuangtai">
          <el-input v-model="ruleForm.zhuangtai"
                    placeholder="状态" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="朝向" prop="chaoxiang">
          <el-input v-model="ruleForm.chaoxiang" placeholder="朝向" clearable :readonly="ro.chaoxiang"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="朝向" prop="chaoxiang">
          <el-input v-model="ruleForm.chaoxiang" placeholder="朝向" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-if="type!='info'" label="面积" prop="mianji">
          <el-input v-model="ruleForm.mianji" placeholder="面积" clearable :readonly="ro.mianji"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="面积" prop="mianji">
          <el-input v-model="ruleForm.mianji" placeholder="面积" readonly></el-input>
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
                      v-if="type!='info'" label="联系手机" prop="lianxishouji">
          <el-input v-model="ruleForm.lianxishouji" placeholder="联系手机" clearable
                    :readonly="ro.lianxishouji"></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else class="input"
                      label="联系手机" prop="lianxishouji">
          <el-input v-model="ruleForm.lianxishouji" placeholder="联系手机" readonly></el-input>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="date"
                      v-if="type!='info'" label="发布日期" prop="faburiqi">
          <el-date-picker
              format="yyyy 年 MM 月 dd 日"
              value-format="yyyy-MM-dd"
              v-model="ruleForm.faburiqi"
              type="date"
              :readonly="ro.faburiqi"
              placeholder="发布日期"
          ></el-date-picker>
        </el-form-item>
        <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="input"
                      v-else-if="ruleForm.faburiqi" label="发布日期" prop="faburiqi">
          <el-input v-model="ruleForm.faburiqi" placeholder="发布日期" readonly></el-input>
        </el-form-item>
      </template>
      <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="textarea"
                    v-if="type!='info'" label="配置" prop="peizhi">
        <el-input
            style="min-width: 200px; max-width: 600px;"
            type="textarea"
            :rows="8"
            placeholder="配置"
            v-model="ruleForm.peizhi">
        </el-input>
      </el-form-item>
      <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' v-else-if="ruleForm.peizhi"
                    label="配置" prop="peizhi">
        <span
            :style='{"fontSize":"14px","lineHeight":"40px","color":"#333","fontWeight":"500","display":"inline-block"}'>{{ ruleForm.peizhi }}</span>
      </el-form-item>
      <el-form-item :style='{"width":"45%","margin":"0 2% 20px 0","display":"inline-block"}' class="select"
                    label="所属小区" prop="plot">
        <el-select :disabled="type==='info'" v-model="ruleForm.plot" placeholder="请选择所属小区">
          <el-option
              v-for="(item,index) in plotOptions"
              v-bind:key="index"
              :label="item.name"
              :value="item.id">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item :style='{"width":"90%","margin":"0 2% 20px 0","display":"inline-block"}' v-if="type!='info'"
                    label="房屋详情" prop="fangwuxiangqing">
        <editor
            style="min-width: 200px; max-width: 600px;"
            v-model="ruleForm.fangwuxiangqing"
            class="editor"
            action="file/upload">
        </editor>
      </el-form-item>
      <el-form-item :style='{"width":"90%","margin":"0 2% 20px 0","display":"inline-block"}'
                    v-else-if="ruleForm.fangwuxiangqing" label="房屋详情" prop="fangwuxiangqing">
        <span
            :style='{"fontSize":"14px","lineHeight":"40px","color":"#333","fontWeight":"500","display":"inline-block"}'
            v-html="ruleForm.fangwuxiangqing"></span>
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
    let self = this
    var validateIdCard = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!checkIdCard(value)) {
        callback(new Error("请输入正确的身份证号码"));
      } else {
        callback();
      }
    };
    var validateUrl = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isURL(value)) {
        callback(new Error("请输入正确的URL地址"));
      } else {
        callback();
      }
    };
    var validateMobile = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isMobile(value)) {
        callback(new Error("请输入正确的手机号码"));
      } else {
        callback();
      }
    };
    var validatePhone = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isPhone(value)) {
        callback(new Error("请输入正确的电话号码"));
      } else {
        callback();
      }
    };
    var validateEmail = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isEmail(value)) {
        callback(new Error("请输入正确的邮箱地址"));
      } else {
        callback();
      }
    };
    var validateNumber = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isNumber(value)) {
        callback(new Error("请输入数字"));
      } else {
        callback();
      }
    };
    var validateIntNumber = (rule, value, callback) => {
      if (!value) {
        callback();
      } else if (!isIntNumer(value)) {
        callback(new Error("请输入整数"));
      } else {
        callback();
      }
    };
    return {
      id: '',
      type: '',


      ro: {
        fangwumingcheng: false,
        fangwuleixing: false,
        fangwutupian: false,
        fangwudizhi: false,
        zhuangtai: false,
        chaoxiang: false,
        mianji: false,
        peizhi: false,
        zujin: false,
        qu: false,
        xian: false,
        fangwuxiangqing: false,
        fangdongzhanghao: false,
        fangdongxingming: false,
        lianxishouji: false,
        faburiqi: false,
        sfsh: false,
        shhf: false,
        clicktime: false,
      },


      ruleForm: {
        fangwumingcheng: '',
        fangwuleixing: '',
        fangwutupian: '',
        fangwudizhi: '',
        zhuangtai: '未租',
        chaoxiang: '',
        mianji: '',
        peizhi: '',
        zujin: '',
        qu: '',
        xian: '',
        fangwuxiangqing: '',
        fangdongzhanghao: '',
        fangdongxingming: '',
        lianxishouji: '',
        faburiqi: '',
        shhf: '',
        clicktime: '',
      },

      fangwuleixingOptions: [],
      plotOptions: [],
      zhuangtaiOptions: [],
      quOptions: [],
      xianOptions: [],

      rules: {
        fangwumingcheng: [
          {required: true, message: '房屋名称不能为空', trigger: 'blur'},
        ],
        fangwuleixing: [
          {required: true, message: '房屋类型不能为空', trigger: 'blur'},
        ],
        fangwutupian: [],
        fangwudizhi: [
          {required: true, message: '房屋地址不能为空', trigger: 'blur'},
        ],
        zhuangtai: [
          {required: true, message: '状态不能为空', trigger: 'blur'},
        ],
        chaoxiang: [],
        mianji: [],
        peizhi: [],
        zujin: [
          {required: true, message: '租金不能为空', trigger: 'blur'},
          {validator: validateIntNumber, trigger: 'blur'},
        ],
        fangwuxiangqing: [],
        fangdongzhanghao: [],
        fangdongxingming: [],
        lianxishouji: [],
        faburiqi: [],
        sfsh: [],
        shhf: [],
        clicktime: [],
      }
    };
  },
  props: ["parent"],
  computed: {},
  created() {
    this.ruleForm.faburiqi = this.getCurDate()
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
          if (o == 'fangwutupian') {
            this.ruleForm.fangwutupian = obj[o];
            this.ro.fangwutupian = true;
            continue;
          }
          if (o == 'fangwudizhi') {
            this.ruleForm.fangwudizhi = obj[o];
            this.ro.fangwudizhi = true;
            continue;
          }
          if (o == 'zhuangtai') {
            this.ruleForm.zhuangtai = obj[o];
            this.ro.zhuangtai = true;
            continue;
          }
          if (o == 'chaoxiang') {
            this.ruleForm.chaoxiang = obj[o];
            this.ro.chaoxiang = true;
            continue;
          }
          if (o == 'mianji') {
            this.ruleForm.mianji = obj[o];
            this.ro.mianji = true;
            continue;
          }
          if (o == 'peizhi') {
            this.ruleForm.peizhi = obj[o];
            this.ro.peizhi = true;
            continue;
          }
          if (o == 'zujin') {
            this.ruleForm.zujin = obj[o];
            this.ro.zujin = true;
            continue;
          }
          if (o == 'qu') {
            this.ruleForm.qu = obj[o];
            this.ro.qu = true;
            continue;
          }
          if (o == 'xian') {
            this.ruleForm.xian = obj[o];
            this.ro.xian = true;
            continue;
          }
          if (o == 'fangwuxiangqing') {
            this.ruleForm.fangwuxiangqing = obj[o];
            this.ro.fangwuxiangqing = true;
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
          if (o == 'faburiqi') {
            this.ruleForm.faburiqi = obj[o];
            this.ro.faburiqi = true;
            continue;
          }
          if (o == 'clicktime') {
            this.ruleForm.clicktime = obj[o];
            this.ro.clicktime = true;
            continue;
          }
        }


        this.ruleForm.zhuangtai = '未租'


      }


      // 获取用户信息
      this.$http({
        url: `${this.$storage.get('sessionTable')}/session`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {

          var json = data.data;
          if (json.fangdongzhanghao != '' && json.fangdongzhanghao && this.$storage.get("role") != "管理员") {
            this.ruleForm.fangdongzhanghao = json.fangdongzhanghao
            this.ro.fangdongzhanghao = true;
          }
          if (json.fangdongxingming != '' && json.fangdongxingming && this.$storage.get("role") != "管理员") {
            this.ruleForm.fangdongxingming = json.fangdongxingming
            this.ro.fangdongxingming = true;
          }
          if (json.lianxishouji != '' && json.lianxishouji && this.$storage.get("role") != "管理员") {
            this.ruleForm.lianxishouji = json.lianxishouji
            this.ro.lianxishouji = true;
          }
        } else {
          this.$message.error(data.msg);
        }
      });

      this.$http({
        url: `option/fangwuleixing/fangwuleixing`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.fangwuleixingOptions = data.data;
        } else {
          this.$message.error(data.msg);
        }
      });
      this.$http({
        url: `plot/list`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.plotOptions = data.data.list;
        } else {
          this.$message.error(data.msg);
        }
      });
      this.zhuangtaiOptions = "已租,未租".split(',')


    },
    // 多级联动参数
    change1(e, conditionColumn) {
      this.ruleForm.xian = '';
      this.xianOptions = [];
      this.$http({
        url: `option/xian/xian?conditionColumn=${conditionColumn}&conditionValue=${e}`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.xianOptions = data.data;
        } else {
          this.$message.error(data.msg);
        }
      });
    },

    info(id) {
      this.$http({
        url: `fangyuanxinxi/info/${id}`,
        method: "get"
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.ruleForm = data.data;
          //解决前台上传图片后台不显示的问题
          let reg = new RegExp('../../../upload', 'g')//g代表全部
          this.ruleForm.fangwuxiangqing = this.ruleForm.fangwuxiangqing.replace(reg, '../../../house_rental/upload');
        } else {
          this.$message.error(data.msg);
        }
      });
    },


    // 提交
    onSubmit() {


      if (this.ruleForm.fangwutupian != null) {
        this.ruleForm.fangwutupian = this.ruleForm.fangwutupian.replace(new RegExp(this.$base.url, "g"), "");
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
              url: "fangyuanxinxi/page",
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
                    url: `fangyuanxinxi/${!this.ruleForm.id ? "save" : "update"}`,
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
                          this.parent.fangyuanxinxiCrossAddOrUpdateFlag = false;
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
              url: `fangyuanxinxi/${!this.ruleForm.id ? "save" : "update"}`,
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
                    this.parent.fangyuanxinxiCrossAddOrUpdateFlag = false;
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
      this.parent.fangyuanxinxiCrossAddOrUpdateFlag = false;
      this.parent.contentStyleChange();
    },
    fangwutupianUploadChange(fileUrls) {
      this.ruleForm.fangwutupian = fileUrls;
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
