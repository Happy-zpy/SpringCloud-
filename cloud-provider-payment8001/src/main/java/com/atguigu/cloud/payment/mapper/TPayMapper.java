package com.atguigu.cloud.payment.mapper;


import com.atguigu.cloud.TPay;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * author zpy
 * 2026/1/23
 */
@Mapper
public interface TPayMapper {

    Integer insert(TPay tPay);

    Integer update(TPay tPay);

    Integer delete(Integer id);

    TPay getById(Integer id);

    List<TPay> selectAll();

}
