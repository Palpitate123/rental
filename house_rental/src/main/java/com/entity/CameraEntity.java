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
 * camera
 * 数据库通用操作实体类（普通增删改查）
 * @author
 * @email
 * @date 2025-04-03 23:12:16
 */
@TableName("camera")
public class CameraEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;

	public CameraEntity() {

	}

	public CameraEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	/**
	 * 创建时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	private Date createTime;
	/**
	 * 备注
	 */
	private String description;
	/**
	 *
	 */
	@TableId
	private Integer id;
	/**
	 * 摄像头编号
	 */
	private String number;
	/**
	 * 所属小区ID
	 */
	private Integer plotId;
	/**
	 * 名称
	 */
	private String title;

	private String status;
	private String photo;


	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	/**
	 * 设置：创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}
	/**
	 * 获取：创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}
	/**
	 * 设置：备注
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	/**
	 * 获取：备注
	 */
	public String getDescription() {
		return description;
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
	 * 设置：摄像头编号
	 */
	public void setNumber(String number) {
		this.number = number;
	}
	/**
	 * 获取：摄像头编号
	 */
	public String getNumber() {
		return number;
	}
	/**
	 * 设置：所属小区ID
	 */
	public void setPlotId(Integer plotId) {
		this.plotId = plotId;
	}
	/**
	 * 获取：所属小区ID
	 */
	public Integer getPlotId() {
		return plotId;
	}
	/**
	 * 设置：名称
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**
	 * 获取：名称
	 */
	public String getTitle() {
		return title;
	}
}
