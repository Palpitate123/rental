package com.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.PlotEntity;
import com.entity.view.PlotView;

import com.service.PlotService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.CommonUtil;


/**
 * 社区论坛
 * 后端接口
 * @author
 * @email
 * @date 2021-04-22 00:34:44
 */
@RestController
@RequestMapping("/plot")
public class PlotController {
    @Autowired
    private PlotService plotService;



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PlotEntity plot,
		HttpServletRequest request){
    	// if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    	// 	plot.setUserid((Long)request.getSession().getAttribute("userId"));
    	// }

        EntityWrapper<PlotEntity> ew = new EntityWrapper<PlotEntity>();
		PageUtils page = plotService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, plot), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PlotEntity plot,
		HttpServletRequest request){
    	// if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    	// 	plot.setUserid((Long)request.getSession().getAttribute("userId"));
    	// }

        EntityWrapper<PlotEntity> ew = new EntityWrapper<PlotEntity>();
		PageUtils page = plotService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, plot), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @IgnoreAuth
    @RequestMapping("/flist")
    public R flist(@RequestParam Map<String, Object> params,PlotEntity plot, HttpServletRequest request){
        EntityWrapper<PlotEntity> ew = new EntityWrapper<PlotEntity>();
    	PageUtils page = plotService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.allEq(ew, plot), params), params));
        return R.ok().put("data", page);
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PlotEntity plot){
        EntityWrapper< PlotEntity> ew = new EntityWrapper< PlotEntity>();
 		ew.allEq(MPUtil.allEQMapPre( plot, "plot"));
		PlotView plotView =  plotService.selectView(ew);
		return R.ok("查询数据成功").put("data", plotView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PlotEntity plot = plotService.selectById(id);
        return R.ok().put("data", plot);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PlotEntity plot = plotService.selectById(id);
        return R.ok().put("data", plot);
    }

	/**
     * 数据详情
     */
	@IgnoreAuth
    @RequestMapping("/list/{id}")
    public R list(@PathVariable("id") String id){
        PlotEntity plot = plotService.selectById(id);

        return R.ok().put("data", plot);
    }





    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PlotEntity plot, HttpServletRequest request){
    	// plot.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(plot);
    	// plot.setUserid((Long)request.getSession().getAttribute("userId"));

        plotService.insert(plot);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody PlotEntity plot, HttpServletRequest request){
        plotService.insert(plot);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody PlotEntity plot, HttpServletRequest request){
        //ValidatorUtils.validateEntity(plot);
        plotService.updateById(plot);//全部更新
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        plotService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }





}

