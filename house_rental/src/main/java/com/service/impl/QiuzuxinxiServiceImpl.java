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
import com.dao.QiuzuxinxiDao;
import com.entity.QiuzuxinxiEntity;
import com.service.QiuzuxinxiService;
import com.entity.view.QiuzuxinxiView;

@Service("qiuzuxinxiService")
public class QiuzuxinxiServiceImpl extends ServiceImpl<QiuzuxinxiDao, QiuzuxinxiEntity> implements QiuzuxinxiService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<QiuzuxinxiEntity> page = this.selectPage(
                new Query<QiuzuxinxiEntity>(params).getPage(),
                new EntityWrapper<QiuzuxinxiEntity>()
        );
        return new PageUtils(page);
    }

    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<QiuzuxinxiEntity> wrapper) {
		  Page<QiuzuxinxiView> page =new Query<QiuzuxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}


	@Override
	public List<QiuzuxinxiView> selectListView(Wrapper<QiuzuxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public QiuzuxinxiView selectView(Wrapper<QiuzuxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<QiuzuxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<QiuzuxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<QiuzuxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
