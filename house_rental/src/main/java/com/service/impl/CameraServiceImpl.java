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


import com.dao.CameraDao;
import com.entity.CameraEntity;
import com.service.CameraService;
import com.entity.vo.CameraVO;
import com.entity.view.CameraView;

@Service("cameraService")
public class CameraServiceImpl extends ServiceImpl<CameraDao, CameraEntity> implements CameraService {
	

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CameraEntity> page = this.selectPage(
                new Query<CameraEntity>(params).getPage(),
                new EntityWrapper<CameraEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CameraEntity> wrapper) {
		  Page<CameraView> page =new Query<CameraView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<CameraVO> selectListVO(Wrapper<CameraEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CameraVO selectVO(Wrapper<CameraEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CameraView> selectListView(Wrapper<CameraEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CameraView selectView(Wrapper<CameraEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

}

