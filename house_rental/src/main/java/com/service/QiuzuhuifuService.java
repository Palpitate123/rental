package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.QiuzuhuifuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.entity.view.QiuzuhuifuView;


/**
 * 求租回复
 *
 * @author
 * @email
 * @date 2023-01-10 10:28:34
 */
public interface QiuzuhuifuService extends IService<QiuzuhuifuEntity> {

    PageUtils queryPage(Map<String, Object> params);

   	List<QiuzuhuifuView> selectListView(Wrapper<QiuzuhuifuEntity> wrapper);

   	QiuzuhuifuView selectView(@Param("ew") Wrapper<QiuzuhuifuEntity> wrapper);

   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiuzuhuifuEntity> wrapper);


}

