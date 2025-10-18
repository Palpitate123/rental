package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.entity.FangyuanxinxiEntity;
import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.ChargeEntity;
import com.entity.view.ChargeView;

import com.service.ChargeService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.CommonUtil;


/**
 * 后端接口
 * @author
 * @email
 * @date 2021-04-22 00:34:44
 */
@RestController
@RequestMapping("/charge")
public class ChargeController {
    @Autowired
    private ChargeService chargeService;



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChargeEntity charge,
		HttpServletRequest request){
    	// if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    	// 	charge.setUserid((Long)request.getSession().getAttribute("userId"));
    	// }

        EntityWrapper<ChargeEntity> ew = new EntityWrapper<ChargeEntity>();
		PageUtils page = chargeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, charge), params), params));
        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChargeEntity charge,
		HttpServletRequest request){
    	// if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    	// 	charge.setUserid((Long)request.getSession().getAttribute("userId"));
    	// }

        EntityWrapper<ChargeEntity> ew = new EntityWrapper<ChargeEntity>();
		PageUtils page = chargeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, charge), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @IgnoreAuth
    @RequestMapping("/flist")
    public R flist(@RequestParam Map<String, Object> params,ChargeEntity charge, HttpServletRequest request){
        EntityWrapper<ChargeEntity> ew = new EntityWrapper<ChargeEntity>();
    	PageUtils page = chargeService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.allEq(ew, charge), params), params));
        return R.ok().put("data", page);
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChargeEntity charge){
        EntityWrapper< ChargeEntity> ew = new EntityWrapper< ChargeEntity>();
 		ew.allEq(MPUtil.allEQMapPre( charge, "charge"));
		ChargeView chargeView =  chargeService.selectView(ew);
		return R.ok("查询数据成功").put("data", chargeView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChargeEntity charge = chargeService.selectById(id);
        return R.ok().put("data", charge);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChargeEntity charge = chargeService.selectById(id);
        return R.ok().put("data", charge);
    }

	/**
     * 数据详情
     */
	@IgnoreAuth
    @RequestMapping("/list/{id}")
    public R list(@PathVariable("id") String id){
        ChargeEntity charge = chargeService.selectById(id);

        return R.ok().put("data", charge);
    }





    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChargeEntity charge, HttpServletRequest request){
        chargeService.insert(charge);
        return R.ok();
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChargeEntity charge, HttpServletRequest request){
    	// charge.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(charge);
    	// charge.setUserid((Long)request.getSession().getAttribute("userId"));

        chargeService.insert(charge);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody ChargeEntity charge, HttpServletRequest request){
        //ValidatorUtils.validateEntity(charge);
        chargeService.updateById(charge);//全部更新
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chargeService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 删除
     */
    @PostMapping("/delete/{id}")
    public R deleteById(@PathVariable("id") Long id){
        chargeService.deleteBatchIds(Arrays.asList(id));
        return R.ok();
    }

    /**
     * 分组统计
     */
    @RequestMapping("/groups")
    public R group(HttpServletRequest request) {

        List<ChargeEntity> chargeEntities = chargeService.selectList(null);
        Map<String, BigDecimal> groupMap = new HashMap<String, BigDecimal>();
        for (ChargeEntity chargeEntity : chargeEntities) {
            String key = chargeEntity.getType();
            groupMap.put(key, groupMap.get(key)==null?chargeEntity.getPrice():groupMap.get(key).add(chargeEntity.getPrice()));
        }
        JSONArray  jsonArray = new JSONArray();
        for (Map.Entry<String, BigDecimal> entry : groupMap.entrySet()) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("name", entry.getKey());
            jsonObject.put("value", entry.getValue());
            jsonArray.add(jsonObject);
        }

        //近六个月收费趋势，按月进行分组。
        //获取近6个月数组
        return R.ok().put("data", jsonArray).put("months", getChartData(chargeEntities));
    }


    // 后端数据处理逻辑
    public Map<String, Object> getChartData(List<ChargeEntity> chargeEntities) {
        // 1. 生成最近6个月的月份列表（格式：yy-MM）
        SimpleDateFormat sdf = new SimpleDateFormat("yy-MM");
        Calendar cal = Calendar.getInstance();
        List<String> monthList = new ArrayList<>();

        // 生成过去6个月（含当前月）
        for (int i = 5; i >= 0; i--) {
            Calendar tempCal = (Calendar) cal.clone();
            tempCal.add(Calendar.MONTH, -i);
            monthList.add(sdf.format(tempCal.getTime()));
        }
        Collections.reverse(monthList); // 调整为时间倒序

        // 2. 初始化所有费用类型
        Set<String> allTypes = new HashSet<>();
        for (ChargeEntity charge : chargeEntities) {
            allTypes.add(charge.getType());
        }

        // 3. 按类型和月份聚合数据
        Map<String, Map<String, BigDecimal>> typeMonthMap = new HashMap<>();

        // 初始化月份模板
        Map<String, BigDecimal> monthTemplate = new LinkedHashMap<>();
        for (String month : monthList) {
            monthTemplate.put(month, BigDecimal.ZERO);
        }

        // 初始化各类型的数据结构
        for (String type : allTypes) {
            typeMonthMap.put(type, new LinkedHashMap<>(monthTemplate));
        }

        // 填充实际数据
        for (ChargeEntity charge : chargeEntities) {
            Date createTime = charge.getCreateTime();
            String month = sdf.format(createTime);
            String type = charge.getType();
            BigDecimal price = charge.getPrice() != null ? charge.getPrice() : BigDecimal.ZERO;

            if (typeMonthMap.containsKey(type) && monthList.contains(month)) {
                BigDecimal current = typeMonthMap.get(type).get(month);
                typeMonthMap.get(type).put(month, current.add(price));
            }
        }

        // 4. 构建ECharts所需数据结构
        List<Map<String, Object>> series = new ArrayList<>();
        for (Map.Entry<String, Map<String, BigDecimal>> entry : typeMonthMap.entrySet()) {
            Map<String, Object> seriesItem = new HashMap<>();
            seriesItem.put("name", entry.getKey());
            seriesItem.put("type", "bar");

            List<Double> dataList = new ArrayList<>();
            for (String month : monthList) {
                BigDecimal value = entry.getValue().get(month);
                dataList.add(value.doubleValue());
            }
            seriesItem.put("data", dataList);

            series.add(seriesItem);
        }

        // 构造返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("months", monthList);
        result.put("series", series);
        result.put("types", allTypes);
        return result;
    }



}

