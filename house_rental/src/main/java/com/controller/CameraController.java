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

import com.entity.CameraEntity;
import com.entity.view.CameraView;

import com.service.CameraService;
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
@RequestMapping("/camera")
public class CameraController {
    @Autowired
    private CameraService cameraService;



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CameraEntity camera,
		HttpServletRequest request){
    	// if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    	// 	camera.setUserid((Long)request.getSession().getAttribute("userId"));
    	// }

        EntityWrapper<CameraEntity> ew = new EntityWrapper<CameraEntity>();
		PageUtils page = cameraService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, camera), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CameraEntity camera,
		HttpServletRequest request){
    	// if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    	// 	camera.setUserid((Long)request.getSession().getAttribute("userId"));
    	// }

        EntityWrapper<CameraEntity> ew = new EntityWrapper<CameraEntity>();
		PageUtils page = cameraService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, camera), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @IgnoreAuth
    @RequestMapping("/flist")
    public R flist(@RequestParam Map<String, Object> params,CameraEntity camera, HttpServletRequest request){
        EntityWrapper<CameraEntity> ew = new EntityWrapper<CameraEntity>();
    	PageUtils page = cameraService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.allEq(ew, camera), params), params));
        return R.ok().put("data", page);
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CameraEntity camera){
        EntityWrapper< CameraEntity> ew = new EntityWrapper< CameraEntity>();
 		ew.allEq(MPUtil.allEQMapPre( camera, "camera"));
		CameraView cameraView =  cameraService.selectView(ew);
		return R.ok("查询数据成功").put("data", cameraView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CameraEntity camera = cameraService.selectById(id);
        return R.ok().put("data", camera);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CameraEntity camera = cameraService.selectById(id);
        return R.ok().put("data", camera);
    }

	/**
     * 数据详情
     */
	@IgnoreAuth
    @RequestMapping("/list/{id}")
    public R list(@PathVariable("id") String id){
        CameraEntity camera = cameraService.selectById(id);

        return R.ok().put("data", camera);
    }





    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CameraEntity camera, HttpServletRequest request){
    	// camera.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(camera);
    	// camera.setUserid((Long)request.getSession().getAttribute("userId"));
        camera.setCreateTime(new Date());
        cameraService.insert(camera);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CameraEntity camera, HttpServletRequest request){
    	// camera.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(camera);
    	// camera.setUserid((Long)request.getSession().getAttribute("userId"));

        cameraService.insert(camera);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CameraEntity camera, HttpServletRequest request){
        //ValidatorUtils.validateEntity(camera);
        cameraService.updateById(camera);//全部更新
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cameraService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }





}

