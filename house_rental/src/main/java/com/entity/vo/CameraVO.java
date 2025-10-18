package com.entity.vo;

import java.io.Serializable;
import java.util.Date;
/**
 * camera
 * 数据库通用操作实体辅助类
 * @author 
 * @email 
 * @date 2025-04-03 23:12:16
 */
public class CameraVO implements Serializable {
	private static final long serialVersionUID = 1L;
	/**
	 * 创建时间
	 */
	private Date createTime;
	/**
	 * 备注
	 */
	private String description;
	/**
	 * 
	 */
	private Integer id;
	/**
	 * 摄像头编号
	 */
	private Integer number;
	/**
	 * 所属小区ID
	 */
	private Integer plotId;
	/**
	 * 名称
	 */
	private String title;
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
	public void setNumber(Integer number) {
		this.number = number;
	}
	/**
	 * 获取：摄像头编号
	 */
	public Integer getNumber() {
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
