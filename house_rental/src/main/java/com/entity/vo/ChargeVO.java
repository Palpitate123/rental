package com.entity.vo;

import java.io.Serializable;
import java.util.Date;
/**
 * charge
 * 数据库通用操作实体辅助类
 * @author 
 * @email 
 * @date 2025-04-03 23:12:04
 */
public class ChargeVO implements Serializable {
	private static final long serialVersionUID = 1L;
	/**
	 * 收取时间
	 */
	private Date createTime;
	/**
	 * 备注
	 */
	private String description;
	/**
	 * 合同ID
	 */
	private Integer hetongId;
	/**
	 * 
	 */
	private Integer id;
	/**
	 * 房租、收入押金、水费、电费、退还押金
	 */
	private String type;
	/**
	 * 设置：收取时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}
	/**
	 * 获取：收取时间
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
	 * 设置：合同ID
	 */
	public void setHetongId(Integer hetongId) {
		this.hetongId = hetongId;
	}
	/**
	 * 获取：合同ID
	 */
	public Integer getHetongId() {
		return hetongId;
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
	 * 设置：房租、收入押金、水费、电费、退还押金
	 */
	public void setType(String type) {
		this.type = type;
	}
	/**
	 * 获取：房租、收入押金、水费、电费、退还押金
	 */
	public String getType() {
		return type;
	}
}
