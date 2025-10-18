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


import com.dao.PlotDao;
import com.entity.PlotEntity;
import com.service.PlotService;
import com.entity.vo.PlotVO;
import com.entity.view.PlotView;

@Service("plotService")
public class PlotServiceImpl extends ServiceImpl<PlotDao, PlotEntity> implements PlotService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PlotEntity> page = this.selectPage(
                new Query<PlotEntity>(params).getPage(),
                new EntityWrapper<PlotEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<PlotEntity> wrapper) {
		  Page<PlotView> page =new Query<PlotView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<PlotVO> selectListVO(Wrapper<PlotEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PlotVO selectVO(Wrapper<PlotEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PlotView> selectListView(Wrapper<PlotEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PlotView selectView(Wrapper<PlotEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}

