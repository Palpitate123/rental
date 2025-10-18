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


import com.dao.EntranceDao;
import com.entity.EntranceEntity;
import com.service.EntranceService;
import com.entity.vo.EntranceVO;
import com.entity.view.EntranceView;

@Service("entranceService")
public class EntranceServiceImpl extends ServiceImpl<EntranceDao, EntranceEntity> implements EntranceService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<EntranceEntity> page = this.selectPage(
                new Query<EntranceEntity>(params).getPage(),
                new EntityWrapper<EntranceEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<EntranceEntity> wrapper) {
		  Page<EntranceView> page =new Query<EntranceView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<EntranceVO> selectListVO(Wrapper<EntranceEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public EntranceVO selectVO(Wrapper<EntranceEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<EntranceView> selectListView(Wrapper<EntranceEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public EntranceView selectView(Wrapper<EntranceEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}

