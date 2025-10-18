package com.dao;

import com.entity.CameraEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.CameraVO;
import com.entity.view.CameraView;


/**
 * 用户动态
 * 
 * @author 
 * @email 
 * @date 2025-04-03 23:12:16
 */
public interface CameraDao extends BaseMapper<CameraEntity> {
	
	List<CameraVO> selectListVO(@Param("ew") Wrapper<CameraEntity> wrapper);
	
	CameraVO selectVO(@Param("ew") Wrapper<CameraEntity> wrapper);
	
	List<CameraView> selectListView(@Param("ew") Wrapper<CameraEntity> wrapper);

	List<CameraView> selectListView(Pagination page,@Param("ew") Wrapper<CameraEntity> wrapper);
	
	CameraView selectView(@Param("ew") Wrapper<CameraEntity> wrapper);
	
}

