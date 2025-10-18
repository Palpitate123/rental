package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;

/**
 * charge
 * 数据库通用操作实体类（普通增删改查）
 * @author
 * @email
 * @date 2025-04-03 23:12:04
 */
@TableName("charge")
public class ChargeEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;

	public ChargeEntity() {

	}

	public ChargeEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	/**
	 * 收取时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	private Date createTime;
	/**
	 * 备注
	 */
	private String description;
	/**
	 * 合同ID
	 */
	private Integer hetongId;

	private BigDecimal price;

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	/**
	 *
	 */
	@TableId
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
