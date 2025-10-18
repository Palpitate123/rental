package com.service.impl;

import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.FangyuanxinxiDao;
import com.entity.FangyuanxinxiEntity;
import com.entity.view.FangyuanxinxiView;
import com.service.FangyuanxinxiService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service("fangyuanxinxiService")
public class FangyuanxinxiServiceImpl extends ServiceImpl<FangyuanxinxiDao, FangyuanxinxiEntity> implements FangyuanxinxiService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FangyuanxinxiEntity> page = this.selectPage(
                new Query<FangyuanxinxiEntity>(params).getPage(),
                new EntityWrapper<FangyuanxinxiEntity>()
        );
        return new PageUtils(page);
    }

    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FangyuanxinxiEntity> wrapper) {
		  Page<FangyuanxinxiView> page =new Query<FangyuanxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}



	@Override
	public List<FangyuanxinxiView> selectListView(Wrapper<FangyuanxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FangyuanxinxiView selectView(Wrapper<FangyuanxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<FangyuanxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<FangyuanxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<FangyuanxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
