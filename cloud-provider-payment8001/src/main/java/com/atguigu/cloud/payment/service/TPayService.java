package com.atguigu.cloud.payment.service;

import com.atguigu.cloud.TPay;

import java.util.List;

/**
 * author zpy
 * 2026/1/23
 */
public interface TPayService {

    Integer insert(TPay tPay);

    Integer update(TPay tPay);

    Integer delete(Integer id);

    TPay selectById(Integer id);

    List<TPay> selectAll();
}
