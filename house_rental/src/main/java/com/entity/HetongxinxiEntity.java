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
 * 合同信息
 * 数据库通用操作实体类（普通增删改查）
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
@Data
@TableName("hetongxinxi")
public class HetongxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HetongxinxiEntity() {

	}

	public HetongxinxiEntity(T t) {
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
	 * 房屋地址
	 */

	private String fangwudizhi;

	/**
	 * 租金
	 */

	private String zujin;

	/**
	 * 房东账号
	 */

	private Integer fangwuId;

	/**
	 * 房东姓名
	 */

	private String fangdongxingming;

	/**
	 * 联系手机
	 */

	private String lianxishouji;

	/**
	 * 合同附件
	 */

	private String hetongfujian;

	/**
	 * 账号
	 */

	private Integer yonghuId;

	/**
	 * 姓名
	 */

	private String xingming;

	/**
	 * 手机号码
	 */

	private String shoujihaoma;

	/**
	 * 签订日期
	 */

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
	private Date qiandingriqi;

	/**
	 * 签订备注
	 */

	private String qiandingbeizhu;




	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;


	private String isRefund;




}
