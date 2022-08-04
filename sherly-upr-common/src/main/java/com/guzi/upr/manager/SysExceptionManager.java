package com.guzi.upr.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guzi.upr.mapper.admin.ExceptionMapper;
import com.guzi.upr.model.admin.Exception;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author linlong
 * @date 2022/8/4 9:47
 */
@Service
public class ExceptionManager extends ServiceImpl<ExceptionMapper, Exception> {
    public List<Exception> listModule(){

    }
}
