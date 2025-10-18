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

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 求租信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-01-10 10:28:34
 */
@TableName("qiuzuxinxi")
public class QiuzuxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public QiuzuxinxiEntity() {
		
	}
	
	public QiuzuxinxiEntity(T t) {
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
	 * 求租名称
	 */
					
	private String qiuzumingcheng;
	
	/**
	 * 求租类型
	 */
					
	private String qiuzuleixing;
	
	/**
	 * 承受租金范围
	 */
					
	private String chengshouzujin;
	
	/**
	 * 求租地址
	 */
					
	private String qiuzudizhi;
	
	/**
	 * 区
	 */
					
	private String qu;
	
	/**
	 * 县
	 */
					
	private String xian;
	
	/**
	 * 需求内容
	 */
					
	private String xuqiuneirong;
	
	/**
	 * 账号
	 */
					
	private String zhanghao;
	
	/**
	 * 姓名
	 */
					
	private String xingming;
	
	/**
	 * 手机号码
	 */
					
	private String shoujihaoma;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 审核回复
	 */
					
	private String shhf;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：求租名称
	 */
	public void setQiuzumingcheng(String qiuzumingcheng) {
		this.qiuzumingcheng = qiuzumingcheng;
	}
	/**
	 * 获取：求租名称
	 */
	public String getQiuzumingcheng() {
		return qiuzumingcheng;
	}
	/**
	 * 设置：求租类型
	 */
	public void setQiuzuleixing(String qiuzuleixing) {
		this.qiuzuleixing = qiuzuleixing;
	}
	/**
	 * 获取：求租类型
	 */
	public String getQiuzuleixing() {
		return qiuzuleixing;
	}
	/**
	 * 设置：承受租金范围
	 */
	public void setChengshouzujin(String chengshouzujin) {
		this.chengshouzujin = chengshouzujin;
	}
	/**
	 * 获取：承受租金范围
	 */
	public String getChengshouzujin() {
		return chengshouzujin;
	}
	/**
	 * 设置：求租地址
	 */
	public void setQiuzudizhi(String qiuzudizhi) {
		this.qiuzudizhi = qiuzudizhi;
	}
	/**
	 * 获取：求租地址
	 */
	public String getQiuzudizhi() {
		return qiuzudizhi;
	}
	/**
	 * 设置：区
	 */
	public void setQu(String qu) {
		this.qu = qu;
	}
	/**
	 * 获取：区
	 */
	public String getQu() {
		return qu;
	}
	/**
	 * 设置：县
	 */
	public void setXian(String xian) {
		this.xian = xian;
	}
	/**
	 * 获取：县
	 */
	public String getXian() {
		return xian;
	}
	/**
	 * 设置：需求内容
	 */
	public void setXuqiuneirong(String xuqiuneirong) {
		this.xuqiuneirong = xuqiuneirong;
	}
	/**
	 * 获取：需求内容
	 */
	public String getXuqiuneirong() {
		return xuqiuneirong;
	}
	/**
	 * 设置：账号
	 */
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
	/**
	 * 设置：姓名
	 */
	public void setXingming(String xingming) {
		this.xingming = xingming;
	}
	/**
	 * 获取：姓名
	 */
	public String getXingming() {
		return xingming;
	}
	/**
	 * 设置：手机号码
	 */
	public void setShoujihaoma(String shoujihaoma) {
		this.shoujihaoma = shoujihaoma;
	}
	/**
	 * 获取：手机号码
	 */
	public String getShoujihaoma() {
		return shoujihaoma;
	}
	/**
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：审核回复
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：审核回复
	 */
	public String getShhf() {
		return shhf;
	}

}
