package payment.service.impl;



import com.atguigu.cloud.TPay;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import payment.mapper.TPayMapper;
import payment.service.TPayService;

import java.util.List;

/**
 * author zpy
 * 2026/1/23
 */
@Service
public class TPayServiceImpl implements TPayService {

    @Autowired
    private TPayMapper tPayMapper;

    @Override
    public Integer insert(TPay tPay) {
        return tPayMapper.insert(tPay);
    }

    @Override
    public Integer update(TPay tPay) {
        return tPayMapper.update(tPay);
    }

    @Override
    public Integer delete(Integer id) {
        return tPayMapper.delete(id);
    }

    @Override
    public TPay selectById(Integer id) {
//        System.out.println("<UNK>id<UNK>"+id);
        return tPayMapper.getById(id);
    }


    @Override
    public List<TPay> selectAll() {
        return tPayMapper.selectAll();
    }
}
