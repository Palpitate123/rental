package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.PlotEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.PlotVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.PlotView;


/**
 *
 * plot Service
 * @author 
 * @email 
 * @date 2025-04-01 18:22:11
 */
public interface PlotService extends IService<PlotEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PlotVO> selectListVO(Wrapper<PlotEntity> wrapper);
   	
   	PlotVO selectVO(@Param("ew") Wrapper<PlotEntity> wrapper);
   	
   	List<PlotView> selectListView(Wrapper<PlotEntity> wrapper);
   	
   	PlotView selectView(@Param("ew") Wrapper<PlotEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PlotEntity> wrapper);
   	
}
