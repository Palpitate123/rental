package com.dao;

import com.entity.FangyuanxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.FangyuanxinxiView;


/**
 * 房源信息
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface FangyuanxinxiDao extends BaseMapper<FangyuanxinxiEntity> {


	List<FangyuanxinxiView> selectListView(@Param("ew") Wrapper<FangyuanxinxiEntity> wrapper);

	List<FangyuanxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<FangyuanxinxiEntity> wrapper);

	FangyuanxinxiView selectView(@Param("ew") Wrapper<FangyuanxinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FangyuanxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FangyuanxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FangyuanxinxiEntity> wrapper);



}
