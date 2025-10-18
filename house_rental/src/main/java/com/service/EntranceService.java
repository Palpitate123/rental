package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.EntranceEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.EntranceVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.EntranceView;


/**
 *
 * entrance Service
 * @author 
 * @email 
 * @date 2025-04-03 23:12:23
 */
public interface EntranceService extends IService<EntranceEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<EntranceVO> selectListVO(Wrapper<EntranceEntity> wrapper);
   	
   	EntranceVO selectVO(@Param("ew") Wrapper<EntranceEntity> wrapper);
   	
   	List<EntranceView> selectListView(Wrapper<EntranceEntity> wrapper);
   	
   	EntranceView selectView(@Param("ew") Wrapper<EntranceEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<EntranceEntity> wrapper);
   	
}
