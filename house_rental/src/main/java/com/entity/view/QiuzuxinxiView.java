package com.entity.view;

import com.entity.QiuzuxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 求租信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-01-10 10:28:34
 */
@TableName("qiuzuxinxi")
public class QiuzuxinxiView  extends QiuzuxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public QiuzuxinxiView(){
	}
 
 	public QiuzuxinxiView(QiuzuxinxiEntity qiuzuxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, qiuzuxinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
