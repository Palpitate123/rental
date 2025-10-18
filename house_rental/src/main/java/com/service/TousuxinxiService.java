package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.TousuxinxiEntity;
import com.entity.view.TousuxinxiView;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 维修信息
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface TousuxinxiService extends IService<TousuxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);


   	List<TousuxinxiView> selectListView(Wrapper<TousuxinxiEntity> wrapper);

   	TousuxinxiView selectView(@Param("ew") Wrapper<TousuxinxiEntity> wrapper);

   	PageUtils queryPage(Map<String, Object> params,Wrapper<TousuxinxiEntity> wrapper);


}

