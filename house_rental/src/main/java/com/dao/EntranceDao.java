package com.dao;

import com.entity.EntranceEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.EntranceVO;
import com.entity.view.EntranceView;


/**
 * 用户动态
 * 
 * @author 
 * @email 
 * @date 2025-04-03 23:12:23
 */
public interface EntranceDao extends BaseMapper<EntranceEntity> {
	
	List<EntranceVO> selectListVO(@Param("ew") Wrapper<EntranceEntity> wrapper);
	
	EntranceVO selectVO(@Param("ew") Wrapper<EntranceEntity> wrapper);
	
	List<EntranceView> selectListView(@Param("ew") Wrapper<EntranceEntity> wrapper);

	List<EntranceView> selectListView(Pagination page,@Param("ew") Wrapper<EntranceEntity> wrapper);
	
	EntranceView selectView(@Param("ew") Wrapper<EntranceEntity> wrapper);
	
}

