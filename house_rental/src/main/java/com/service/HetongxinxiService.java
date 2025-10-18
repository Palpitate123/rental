package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.HetongxinxiEntity;
import com.entity.view.HetongxinxiView;
import com.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 合同信息
 *
 * @author
 * @email
 * @date 2025-04-01 10:28:34
 */
public interface HetongxinxiService extends IService<HetongxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);


   	List<HetongxinxiView> selectListView(Wrapper<HetongxinxiEntity> wrapper);

   	HetongxinxiView selectView(@Param("ew") Wrapper<HetongxinxiEntity> wrapper);

   	PageUtils queryPage(Map<String, Object> params,Wrapper<HetongxinxiEntity> wrapper);


}

