package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ChargeEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ChargeVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ChargeView;


/**
 *
 * charge Service
 * @author 
 * @email 
 * @date 2025-04-03 23:12:04
 */
public interface ChargeService extends IService<ChargeEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChargeVO> selectListVO(Wrapper<ChargeEntity> wrapper);
   	
   	ChargeVO selectVO(@Param("ew") Wrapper<ChargeEntity> wrapper);
   	
   	List<ChargeView> selectListView(Wrapper<ChargeEntity> wrapper);
   	
   	ChargeView selectView(@Param("ew") Wrapper<ChargeEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChargeEntity> wrapper);
   	
}
