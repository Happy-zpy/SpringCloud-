package com.atguigu.cloud.service.impl;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.atguigu.cloud.service.FlowLimitService;
import org.springframework.stereotype.Service;

/**
 * author zpy
 * 2026/3/14
 */
@Service
public class FlowLimitServiceImpl implements FlowLimitService {

    @SentinelResource(value = "common")
    public void common()
    {
        System.out.println("------FlowLimitService come in");
    }
}
