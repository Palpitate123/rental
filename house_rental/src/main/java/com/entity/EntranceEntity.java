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
 * entrance
 * 数据库通用操作实体类（普通增删改查）
 * @author
 * @email
 * @date 2025-04-03 23:12:23
 */
@TableName("entrance")
public class EntranceEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;

	public EntranceEntity() {

	}

	public EntranceEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	/**
	 *
	 */
	@TableId
	private Integer id;
	/**
	 * 进出时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	private Date inTime;
	/**
	 * 进入、出门
	 */
	private String inout;
	/**
	 * 进出人姓名
	 */
	private String name;
	/**
	 * 进出人联系方式
	 */
	private String phone;
	/**
	 * 人脸识别、访客登记
	 */
	private String type;

	private String photo;

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	/**
	 * 设置：
	 */
	public void setId(Integer id) {
		this.id = id;
	}
	/**
	 * 获取：
	 */
	public Integer getId() {
		return id;
	}
	/**
	 * 设置：进出时间
	 */
	public void setInTime(Date inTime) {
		this.inTime = inTime;
	}
	/**
	 * 获取：进出时间
	 */
	public Date getInTime() {
		return inTime;
	}
	/**
	 * 设置：进入、出门
	 */
	public void setInout(String inout) {
		this.inout = inout;
	}
	/**
	 * 获取：进入、出门
	 */
	public String getInout() {
		return inout;
	}
	/**
	 * 设置：进出人姓名
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * 获取：进出人姓名
	 */
	public String getName() {
		return name;
	}
	/**
	 * 设置：进出人联系方式
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}
	/**
	 * 获取：进出人联系方式
	 */
	public String getPhone() {
		return phone;
	}
	/**
	 * 设置：人脸识别、访客登记
	 */
	public void setType(String type) {
		this.type = type;
	}
	/**
	 * 获取：人脸识别、访客登记
	 */
	public String getType() {
		return type;
	}
}
