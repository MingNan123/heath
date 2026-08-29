package com.itheima.controller;

import com.alibaba.dubbo.config.annotation.Reference;
import com.itheima.constant.MessageConstant;
import com.itheima.entity.Result;
import com.itheima.service.MemberService;
import com.itheima.service.ReportService;
import com.itheima.service.SetmealService;
import com.itheima.utils.DateUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

/**
 * 数据统计分析管理
 */
@RestController
@RequestMapping("/report")
public class ReportController {
    @Reference
    private MemberService memberService;
    @Reference
    private SetmealService setmealService;
    //获取会员数量统计数据
    @RequestMapping("/getMemberReport")
    public Result getMemberReport(){
        try{
            //动态获取过去1年的12个月，并封装到集合中
            List<String> months = new ArrayList<>();
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.MONTH,-12);//add方法用于计算
            for(int i = 0;i<12;i++){
                calendar.add(Calendar.MONTH,1);//add方法用于计算
                months.add(DateUtils.parseDate2String(
                        calendar.getTime(),"yyyy.MM"));
            }
            //根据月份查询对应的会员数量
            List<Integer> memberCount = memberService.
                    findMemberCountByMonths(months);
            Map<String,Object> data = new HashMap<>();//用于封装结果
            data.put("months",months);//月份
            data.put("memberCount",memberCount);//会员数量
            return new Result(true, MessageConstant.
                    GET_MEMBER_NUMBER_REPORT_SUCCESS,data);
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false, MessageConstant.
                    GET_MEMBER_NUMBER_REPORT_FAIL);
        }
    }

    //获取套餐占比统计数据
    @RequestMapping("/getSetmealReport")
    public Result getSetmealReport(){
        try{
            List<String> setmealNames = new ArrayList<>();//封装套餐名称集合
            //套餐名称和预约数量集合
            List<Map> setmealCount = setmealService.getSetmealReport();
            if(setmealCount != null && setmealCount.size() > 0){
                for (Map map : setmealCount) {
                    String name = (String) map.get("name");//套餐名称
                    setmealNames.add(name);
                }
            }
            Map<String,Object> map = new HashMap<>();//封装返回结果
            map.put("setmealNames",setmealNames);
            map.put("setmealCount",setmealCount);
            return new Result(true, MessageConstant.
                    GET_SETMEAL_COUNT_REPORT_SUCCESS,map);
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false, MessageConstant.
                    GET_SETMEAL_COUNT_REPORT_FAIL);
        }
    }

    @Reference //注入服务
    private ReportService reportService;
    //获取运营统计数据
    @RequestMapping("/getBusinessReportData")
    public Result getBusinessReportData(){
        try{
            Map<String,Object> map = reportService.getBusinessReportData();
            return new Result(true, MessageConstant.
                    GET_BUSINESS_REPORT_SUCCESS,map);
        }catch (Exception e){
            e.printStackTrace();
            return new Result(false, MessageConstant.GET_BUSINESS_REPORT_FAIL);
        }
    }
}
