package com.dao;

import com.entity.PlotEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.PlotVO;
import com.entity.view.PlotView;


/**
 * 用户动态
 * 
 * @author 
 * @email 
 * @date 2025-04-01 18:22:11
 */
public interface PlotDao extends BaseMapper<PlotEntity> {
	
	List<PlotVO> selectListVO(@Param("ew") Wrapper<PlotEntity> wrapper);
	
	PlotVO selectVO(@Param("ew") Wrapper<PlotEntity> wrapper);
	
	List<PlotView> selectListView(@Param("ew") Wrapper<PlotEntity> wrapper);

	List<PlotView> selectListView(Pagination page,@Param("ew") Wrapper<PlotEntity> wrapper);
	
	PlotView selectView(@Param("ew") Wrapper<PlotEntity> wrapper);
	
}

