package com.dao;

import com.entity.FangwuleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.FangwuleixingView;


/**
 * 房屋类型
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface FangwuleixingDao extends BaseMapper<FangwuleixingEntity> {


	List<FangwuleixingView> selectListView(@Param("ew") Wrapper<FangwuleixingEntity> wrapper);

	List<FangwuleixingView> selectListView(Pagination page,@Param("ew") Wrapper<FangwuleixingEntity> wrapper);

	FangwuleixingView selectView(@Param("ew") Wrapper<FangwuleixingEntity> wrapper);


}
