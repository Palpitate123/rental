package com.dao;

import com.entity.QiuzuxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.QiuzuxinxiView;


/**
 * 求租信息
 *
 * @author
 * @email
 * @date 2023-01-10 10:28:34
 */
public interface QiuzuxinxiDao extends BaseMapper<QiuzuxinxiEntity> {


	List<QiuzuxinxiView> selectListView(@Param("ew") Wrapper<QiuzuxinxiEntity> wrapper);

	List<QiuzuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<QiuzuxinxiEntity> wrapper);

	QiuzuxinxiView selectView(@Param("ew") Wrapper<QiuzuxinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<QiuzuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<QiuzuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<QiuzuxinxiEntity> wrapper);



}
