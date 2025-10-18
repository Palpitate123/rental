package com.entity.vo;

import java.io.Serializable;
import java.util.Date;
/**
 * plot
 * 数据库通用操作实体辅助类
 * @author 
 * @email 
 * @date 2025-04-01 18:22:11
 */
public class PlotVO implements Serializable {
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	private String address;
	/**
	 * 
	 */
	private Integer id;
	/**
	 * 
	 */
	private String lnglat;
	/**
	 * 
	 */
	private String name;
	/**
	 * 
	 */
	private String photo;
	/**
	 * 设置：
	 */
	public void setAddress(String address) {
		this.address = address;
	}
	/**
	 * 获取：
	 */
	public String getAddress() {
		return address;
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
	 * 设置：
	 */
	public void setLnglat(String lnglat) {
		this.lnglat = lnglat;
	}
	/**
	 * 获取：
	 */
	public String getLnglat() {
		return lnglat;
	}
	/**
	 * 设置：
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * 获取：
	 */
	public String getName() {
		return name;
	}
	/**
	 * 设置：
	 */
	public void setPhoto(String photo) {
		this.photo = photo;
	}
	/**
	 * 获取：
	 */
	public String getPhoto() {
		return photo;
	}
}
