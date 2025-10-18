package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.HetongxinxiEntity;
import com.entity.view.HetongxinxiView;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 合同信息
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface HetongxinxiDao extends BaseMapper<HetongxinxiEntity> {


	List<HetongxinxiView> selectListView(@Param("ew") Wrapper<HetongxinxiEntity> wrapper);

	List<HetongxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<HetongxinxiEntity> wrapper);

	HetongxinxiView selectView(@Param("ew") Wrapper<HetongxinxiEntity> wrapper);


}
