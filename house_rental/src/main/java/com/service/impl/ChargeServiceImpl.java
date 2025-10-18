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


import com.dao.ChargeDao;
import com.entity.ChargeEntity;
import com.service.ChargeService;
import com.entity.vo.ChargeVO;
import com.entity.view.ChargeView;

@Service("chargeService")
public class ChargeServiceImpl extends ServiceImpl<ChargeDao, ChargeEntity> implements ChargeService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChargeEntity> page = this.selectPage(
                new Query<ChargeEntity>(params).getPage(),
                new EntityWrapper<ChargeEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChargeEntity> wrapper) {
		  Page<ChargeView> page =new Query<ChargeView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<ChargeVO> selectListVO(Wrapper<ChargeEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChargeVO selectVO(Wrapper<ChargeEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChargeView> selectListView(Wrapper<ChargeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChargeView selectView(Wrapper<ChargeEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}

