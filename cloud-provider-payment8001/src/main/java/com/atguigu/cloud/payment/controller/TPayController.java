package com.atguigu.cloud.payment.controller;


import com.atguigu.cloud.TPay;
import com.atguigu.cloud.TPayDto;
import com.atguigu.cloud.payment.service.TPayService;
import com.atguigu.cloud.resp.ResultData;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * author zpy
 * 2026/1/23
 */
@RestController
@RequestMapping("/pay")
public class TPayController {

    @Autowired
    private TPayService tPayService;

    @PostMapping("add")
    public ResultData<String> addPay(@RequestBody TPay tPay) {
        int insert = tPayService.insert(tPay);
        String result = "success" + insert;
        return ResultData.success(result);
    }

    @DeleteMapping("delete/{id}")
    public ResultData<String> delete(@PathVariable("id") Integer id){
        int delete = tPayService.delete(id);
        String result = "success" + delete;
        return ResultData.success(result);
    }

    @PostMapping("update")
    public ResultData<String> update(@RequestBody TPayDto payDto){
        TPay tPay = new TPay();
        BeanUtils.copyProperties(payDto, tPay);
        int update = tPayService.update(tPay);
        String result = "success" + update;
        return ResultData.success(result);
    }

    @GetMapping("get/{id}")
    public ResultData<TPayDto> getById(@PathVariable("id") Integer id){
        //System.out.println("<UNK>id======================================="+id);
//        int i = 1 / 0;
        TPay tPay = tPayService.selectById(id);
        TPayDto tPayDto = new TPayDto();
        BeanUtils.copyProperties(tPay, tPayDto);
        return ResultData.success(tPayDto);
    }

    @GetMapping("/getAll")
    public ResultData<List<TPayDto>> getAll(){
        System.out.println("========================");
        List<TPay> tPayList = tPayService.selectAll();
        List<TPayDto> tPayDtoList = new ArrayList<>();
        for (TPay tPay : tPayList) {
            TPayDto tPayDto = new TPayDto();
            BeanUtils.copyProperties(tPay, tPayDto);
            tPayDtoList.add(tPayDto);
        }
        return ResultData.success(tPayDtoList);
    }

    @Value("${server.port}")
    private String port;

    @GetMapping("/get/info")
    public String getInfoByConsul(@Value("${atguigu.info}") String info){
        return "atguigu。info:" + info + "port:" + port;
    }

}
