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
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.EntranceEntity;
import com.entity.view.EntranceView;

import com.service.EntranceService;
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
@RequestMapping("/entrance")
public class EntranceController {
    @Autowired
    private EntranceService entranceService;



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,EntranceEntity entrance,
		HttpServletRequest request){
        EntityWrapper<EntranceEntity> ew = new EntityWrapper<EntranceEntity>();
		PageUtils page = entranceService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, entrance), params),
                params));
        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,EntranceEntity entrance,
		HttpServletRequest request){
        EntityWrapper<EntranceEntity> ew = new EntityWrapper<EntranceEntity>();
		PageUtils page = entranceService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, entrance), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @IgnoreAuth
    @RequestMapping("/flist")
    public R flist(@RequestParam Map<String, Object> params,EntranceEntity entrance, HttpServletRequest request){
        EntityWrapper<EntranceEntity> ew = new EntityWrapper<EntranceEntity>();
    	PageUtils page = entranceService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.allEq(ew, entrance), params), params));
        return R.ok().put("data", page);
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(EntranceEntity entrance){
        EntityWrapper< EntranceEntity> ew = new EntityWrapper< EntranceEntity>();
 		ew.allEq(MPUtil.allEQMapPre( entrance, "entrance"));
		EntranceView entranceView =  entranceService.selectView(ew);
		return R.ok("查询数据成功").put("data", entranceView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        EntranceEntity entrance = entranceService.selectById(id);
        return R.ok().put("data", entrance);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        EntranceEntity entrance = entranceService.selectById(id);
        return R.ok().put("data", entrance);
    }

	/**
     * 数据详情
     */
	@IgnoreAuth
    @RequestMapping("/list/{id}")
    public R list(@PathVariable("id") String id){
        EntranceEntity entrance = entranceService.selectById(id);

        return R.ok().put("data", entrance);
    }





    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody EntranceEntity entrance, HttpServletRequest request){
    	// entrance.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(entrance);
    	// entrance.setUserid((Long)request.getSession().getAttribute("userId"));

        entranceService.insert(entrance);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody EntranceEntity entrance, HttpServletRequest request){
    	// entrance.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(entrance);
    	// entrance.setUserid((Long)request.getSession().getAttribute("userId"));

        entranceService.insert(entrance);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody EntranceEntity entrance, HttpServletRequest request){
        //ValidatorUtils.validateEntity(entrance);
        entranceService.updateById(entrance);//全部更新
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        entranceService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }







}

