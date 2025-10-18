package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.QiuzuhuifuDao;
import com.entity.QiuzuhuifuEntity;
import com.service.QiuzuhuifuService;
import com.entity.view.QiuzuhuifuView;

@Service("qiuzuhuifuService")
public class QiuzuhuifuServiceImpl extends ServiceImpl<QiuzuhuifuDao, QiuzuhuifuEntity> implements QiuzuhuifuService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QiuzuhuifuEntity> page = this.selectPage(
                new Query<QiuzuhuifuEntity>(params).getPage(),
                new EntityWrapper<QiuzuhuifuEntity>()
        );
        return new PageUtils(page);
    }

    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QiuzuhuifuEntity> wrapper) {
		  Page<QiuzuhuifuView> page =new Query<QiuzuhuifuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}



	@Override
	public List<QiuzuhuifuView> selectListView(Wrapper<QiuzuhuifuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QiuzuhuifuView selectView(Wrapper<QiuzuhuifuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
