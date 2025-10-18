package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.EntranceEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
entrance
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author
 * @email
 * @date 2025-04-03 23:12:23
 */
@TableName("entrance")
public class EntranceView extends EntranceEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public EntranceView(){
	}

 	public EntranceView(EntranceEntity entity){
 	try {
			BeanUtils.copyProperties(this, entity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}

