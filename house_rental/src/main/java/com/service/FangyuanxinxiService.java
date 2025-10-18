package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.FangyuanxinxiEntity;
import com.entity.view.FangyuanxinxiView;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 房源信息
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface FangyuanxinxiService extends IService<FangyuanxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);


   	List<FangyuanxinxiView> selectListView(Wrapper<FangyuanxinxiEntity> wrapper);

   	FangyuanxinxiView selectView(@Param("ew") Wrapper<FangyuanxinxiEntity> wrapper);

   	PageUtils queryPage(Map<String, Object> params,Wrapper<FangyuanxinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<FangyuanxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<FangyuanxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<FangyuanxinxiEntity> wrapper);



}

