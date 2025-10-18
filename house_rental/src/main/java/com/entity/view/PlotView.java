package com.entity.view;

import com.baomidou.mybatisplus.annotations.TableName;
import com.entity.PlotEntity;
import org.apache.commons.beanutils.BeanUtils;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;


/**
plot
 * 后端返回视图实体辅助类
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author
 * @email
 * @date 2025-04-01 18:22:11
 */
@TableName("plot")
public class PlotView extends PlotEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public PlotView(){
	}

 	public PlotView(PlotEntity entity){
 	try {
			BeanUtils.copyProperties(this, entity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}

