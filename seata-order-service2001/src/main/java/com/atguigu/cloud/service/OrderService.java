package com.atguigu.cloud.service;

import com.atguigu.cloud.entities.Order;

/**
 * author zpy
 * 2026/3/15
 */
public interface OrderService {

    /**
     * 创建订单
     */
    void create(Order order);
}
