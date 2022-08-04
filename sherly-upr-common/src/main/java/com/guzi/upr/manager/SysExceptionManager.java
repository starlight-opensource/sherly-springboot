package com.guzi.upr.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guzi.upr.mapper.admin.SysExceptionMapper;
import com.guzi.upr.model.admin.SysException;
import com.guzi.upr.model.dto.SysExceptionSelectDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author linlong
 * @date 2022/8/4 9:47
 */
@Service
public class SysExceptionManager extends ServiceImpl<SysExceptionMapper, SysException> {
    /**
     *跟据模块名称查询所有模块
     * @param dto:
     * @return List<SysException>
     */
    public List<SysException> listModule(SysExceptionSelectDTO dto){
        LambdaQueryWrapper<SysException> wrapper = new LambdaQueryWrapper<>();
        List<String> list=listException(dto).stream().map(item->{
            return item.getModuleName();
        }).collect(Collectors.toList());
        String moduleName= dto.getModuleName();
        wrapper.like(moduleName!=null && !"".equals(moduleName),SysException::getModuleName,moduleName);
        wrapper.in(SysException::getModuleName,list);
        wrapper.isNull(SysException::getExceptionDescription);
        return this.list(wrapper);
    }

    /**
     *跟据异常编号和模块名称查询所有异常
     * @param dto:
     * @return List<SysException>
     */
    public List<SysException> listException(SysExceptionSelectDTO dto){
        LambdaQueryWrapper<SysException> wrapper = new LambdaQueryWrapper<>();
        String moduleName= dto.getModuleName();
        String exceptionCode= dto.getExceptionCode();
        wrapper.like(moduleName!=null && !"".equals(moduleName),SysException::getModuleName,moduleName);
        wrapper.likeRight(exceptionCode!=null && !"".equals(exceptionCode),SysException::getExceptionCode,exceptionCode);
        wrapper.isNotNull(SysException::getExceptionCode);
        return this.list(wrapper);
    }

    /**
     * @param id:
     * @return List<SysException>
     */
    public List<SysException> listExceptionById(Long id){
        LambdaQueryWrapper<SysException> wrapper_name = new LambdaQueryWrapper<>();
        LambdaQueryWrapper<SysException> wrapper_exception = new LambdaQueryWrapper<>();
        wrapper_name.eq(id!=null,SysException::getId,id);
        String moduleName = this.getOne(wrapper_name).getModuleName();
        wrapper_exception.isNotNull(SysException::getExceptionCode);
        wrapper_exception.eq(SysException::getModuleName,moduleName);
        return this.list(wrapper_exception);
    }

    /**
     *跟据名称获取模块
     * @param moduleName:
     * @return SysException
     */
    public SysException getByModuleName(String moduleName){
        LambdaQueryWrapper<SysException> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysException::getModuleName,moduleName);
        wrapper.isNull(SysException::getExceptionCode);
        return this.getOne(wrapper,false);
    }

/**
 * 跟据异常编号获取异常
 * @param exceptionCode:
 * @return SysException
 */
    public SysException getExceptionByCode(String exceptionCode){
        LambdaQueryWrapper<SysException> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysException::getExceptionCode,exceptionCode);
        wrapper.isNotNull(SysException::getExceptionCode);
        return this.getOne(wrapper,false);
    }
}
