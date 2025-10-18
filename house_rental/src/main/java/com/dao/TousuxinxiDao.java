package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.TousuxinxiEntity;
import com.entity.view.TousuxinxiView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 维修信息
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface TousuxinxiDao extends BaseMapper<TousuxinxiEntity> {


	List<TousuxinxiView> selectListView(@Param("ew") Wrapper<TousuxinxiEntity> wrapper);

	List<TousuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<TousuxinxiEntity> wrapper);

	TousuxinxiView selectView(@Param("ew") Wrapper<TousuxinxiEntity> wrapper);


}
