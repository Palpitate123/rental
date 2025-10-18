package com.entity.vo;

import java.io.Serializable;
import java.util.Date;
/**
 * entrance
 * 数据库通用操作实体辅助类
 * @author
 * @email
 * @date 2025-04-03 23:12:23
 */
public class EntranceVO implements Serializable {
	private static final long serialVersionUID = 1L;
	/**
	 *
	 */
	private Integer id;
	/**
	 * 进出时间
	 */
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
