package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QiuzuxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QiuzuxinxiView;


/**
 * 求租信息
 *
 * @author
 * @email
 * @date 2023-01-10 10:28:34
 */
public interface QiuzuxinxiService extends IService<QiuzuxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);

   	List<QiuzuxinxiView> selectListView(Wrapper<QiuzuxinxiEntity> wrapper);

   	QiuzuxinxiView selectView(@Param("ew") Wrapper<QiuzuxinxiEntity> wrapper);

   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiuzuxinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<QiuzuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<QiuzuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<QiuzuxinxiEntity> wrapper);



}

