package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.FangwuleixingEntity;
import com.entity.view.FangwuleixingView;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 房屋类型
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface FangwuleixingService extends IService<FangwuleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);


   	List<FangwuleixingView> selectListView(Wrapper<FangwuleixingEntity> wrapper);

   	FangwuleixingView selectView(@Param("ew") Wrapper<FangwuleixingEntity> wrapper);

   	PageUtils queryPage(Map<String, Object> params,Wrapper<FangwuleixingEntity> wrapper);


}

