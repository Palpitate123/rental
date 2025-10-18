package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.CameraEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.CameraVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.CameraView;


/**
 *
 * camera Service
 * @author 
 * @email 
 * @date 2025-04-03 23:12:16
 */
public interface CameraService extends IService<CameraEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CameraVO> selectListVO(Wrapper<CameraEntity> wrapper);
   	
   	CameraVO selectVO(@Param("ew") Wrapper<CameraEntity> wrapper);
   	
   	List<CameraView> selectListView(Wrapper<CameraEntity> wrapper);
   	
   	CameraView selectView(@Param("ew") Wrapper<CameraEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CameraEntity> wrapper);
   	
}
