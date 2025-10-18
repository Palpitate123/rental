package com.dao;

import com.entity.QiuzuhuifuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.QiuzuhuifuView;


/**
 * 求租回复
 *
 * @author
 * @email
 * @date 2023-01-10 10:28:34
 */
public interface QiuzuhuifuDao extends BaseMapper<QiuzuhuifuEntity> {


	List<QiuzuhuifuView> selectListView(@Param("ew") Wrapper<QiuzuhuifuEntity> wrapper);

	List<QiuzuhuifuView> selectListView(Pagination page,@Param("ew") Wrapper<QiuzuhuifuEntity> wrapper);

	QiuzuhuifuView selectView(@Param("ew") Wrapper<QiuzuhuifuEntity> wrapper);


}
