package com.dao;

import com.entity.ChargeEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChargeVO;
import com.entity.view.ChargeView;


/**
 * 用户动态
 * 
 * @author 
 * @email 
 * @date 2025-04-03 23:12:04
 */
public interface ChargeDao extends BaseMapper<ChargeEntity> {
	
	List<ChargeVO> selectListVO(@Param("ew") Wrapper<ChargeEntity> wrapper);
	
	ChargeVO selectVO(@Param("ew") Wrapper<ChargeEntity> wrapper);
	
	List<ChargeView> selectListView(@Param("ew") Wrapper<ChargeEntity> wrapper);

	List<ChargeView> selectListView(Pagination page,@Param("ew") Wrapper<ChargeEntity> wrapper);
	
	ChargeView selectView(@Param("ew") Wrapper<ChargeEntity> wrapper);
	
}

