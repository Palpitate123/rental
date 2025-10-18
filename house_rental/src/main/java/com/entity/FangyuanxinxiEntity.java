package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 房源信息
 * 数据库通用操作实体类（普通增删改查）
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
@Data
@TableName("fangyuanxinxi")
public class FangyuanxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public FangyuanxinxiEntity() {

	}

	public FangyuanxinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 房屋名称
	 */

	private String fangwumingcheng;

	/**
	 * 房屋类型
	 */

	private String fangwuleixing;

	/**
	 * 房屋图片
	 */

	private String fangwutupian;

	/**
	 * 房屋地址
	 */

	private String fangwudizhi;

	/**
	 * 状态
	 */

	private String zhuangtai;

	/**
	 * 朝向
	 */

	private String chaoxiang;

	/**
	 * 面积
	 */

	private String mianji;

	/**
	 * 配置
	 */

	private String peizhi;

	/**
	 * 租金
	 */

	private Integer zujin;


	/**
	 * 房屋详情
	 */

	private String fangwuxiangqing;

	/**
	 * 房东账号
	 */

	private String fangdongzhanghao;

	/**
	 * 房东姓名
	 */

	private String fangdongxingming;

	/**
	 * 联系手机
	 */

	private String lianxishouji;

	/**
	 * 发布日期
	 */

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
	private Date faburiqi;




	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;


	private Integer plot;

}
