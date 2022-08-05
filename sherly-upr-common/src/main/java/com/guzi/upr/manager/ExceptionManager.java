package com.guzi.upr.manager;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guzi.upr.mapper.admin.ExceptionMapper;
import com.guzi.upr.model.admin.SysException;
import com.guzi.upr.model.dto.*;
import com.guzi.upr.model.vo.ExceptionPageVo;
import com.guzi.upr.model.vo.ModelPageVo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExceptionManager extends ServiceImpl<ExceptionMapper, SysException> {

    /*查询所有模块异常*/
    public List<SysException> getAllSysException(){
//        QueryWrapper<SysException> queryWrapper=new QueryWrapper<>();
//        queryWrapper.select("DISTINCT exceptionType").orderByAsc("exceptionType");
//        return list(queryWrapper);
        return list();
    }

    /*查询所有模块*/
    public List<SysException> getAllSysModel(){
        QueryWrapper<SysException> queryWrapper=new QueryWrapper<>();
      //  queryWrapper.select("DISTINCT id,model_name,model_desception,model_type").orderByAsc("model_type");
        queryWrapper.groupBy("model_type");
        System.out.println(list(queryWrapper).toString());
        return list(queryWrapper);
    }


    /* 模块分页查询*/
    public List<SysException> modelsList(ModelPageDTO modelPageDTO){
        // 设置查询条件
        QueryWrapper<SysException> wrapper = new QueryWrapper<>();
        wrapper.lambda().like(SysException::getModelName,modelPageDTO.getModelName());
        Page<SysException> modelPage=new Page<>(modelPageDTO.getCurrent(),modelPageDTO.getSize());
        Page<SysException> mdpage=page(modelPage,wrapper);
        return mdpage.getRecords();
    }

    /* 模块添加*/
    public boolean addModel(ModelInsertDTO modelInsertDTO){
        SysException sysException=new SysException();
        sysException.setModelName(modelInsertDTO.getModelName());
        sysException.setModelDesception(modelInsertDTO.getModelDesception());
        sysException.setModelType(modelInsertDTO.getModelType());
        return save(sysException);
    }

    /**
     * 删除模块
     * @param id 模块id
     * @return 删除结果
     */
    public boolean deleteModel(Integer id){
//        QueryWrapper<SysException> queryWrapper=new QueryWrapper<>();
//        queryWrapper.lambda().eq(SysException::getId,id);
//        Integer type=getOne(queryWrapper).getModelType();
//        QueryWrapper<SysException> queryWrapper1=new QueryWrapper<>();
//        queryWrapper1.lambda().eq(SysException::getModelType,type);
         List<SysException> sysExceptionList= selectSysExceptionTypeById(id);
        System.out.println(sysExceptionList.toString());
        for (SysException s: sysExceptionList) {
           removeById(s.getId());
        }
        return true;
    }

    /*更新模块*/
    public boolean updateModel(ModelUpdataDTO modelUpdataDTO){
        QueryWrapper<SysException> queryWrapper=new QueryWrapper<>();
        queryWrapper.lambda().eq(SysException::getId,modelUpdataDTO.getId());
        List<SysException> sysExceptionList=selectSysExceptionTypeById(modelUpdataDTO.getId());
        for (SysException s:sysExceptionList) {
            s.setModelName(modelUpdataDTO.getModelName());
            s.setModelType(modelUpdataDTO.getModelType());
            s.setModelDesception(modelUpdataDTO.getModelDesception());
        }
        return updateBatchById(sysExceptionList);
    }

    /**
     * 根据模块id查找相同的模块异常
     * @param id 模块id
     * @return 查询结果
     */
    public List<SysException> selectSysExceptionTypeById(Integer id){
        QueryWrapper<SysException> queryWrapper=new QueryWrapper<>();
        queryWrapper.lambda().eq(SysException::getId,id);
        Integer type=getOne(queryWrapper).getModelType();
        QueryWrapper<SysException> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.lambda().eq(SysException::getModelType,type);
        System.out.println(list(queryWrapper1).toString());
        return list(queryWrapper1);

    }

    /**
     * 根据异常编号删除异常
     * @param code 异常编号
     * @return 删除结果
     */
    public boolean deleceExceptionByExceptionCode(String code){
        QueryWrapper<SysException> queryWrapper=new QueryWrapper<>();
        queryWrapper.lambda().eq(SysException::getExceptionCode,code);
        return remove(queryWrapper);
    }

    /* 添加异常*/
    public boolean addException(ExceptionInsertDTO exceptionInsertDTO){
        SysException sysException=new SysException();
        sysException.setModelName(exceptionInsertDTO.getModelName());
        sysException.setExceptionCode(exceptionInsertDTO.getExceptionCode());
        sysException.setExecptionTip(exceptionInsertDTO.getExecptionTip());
        sysException.setModelType(exceptionInsertDTO.getModelType());
        sysException.setExceptionDesception(exceptionInsertDTO.getExceptionDesception());
        return save(sysException);
    }

    /* 异常分页查询*/
    public List<SysException> ExceptionsList(ExceptionPageDTO exceptionPageDTO){
        // 设置查询条件
        QueryWrapper<SysException> wrapper = new QueryWrapper<>();
        wrapper.lambda().likeRight(SysException::getExceptionCode,exceptionPageDTO.getExceptionCode());
        Page<SysException> exceptionPage=new Page<>(exceptionPageDTO.getCurrent(),exceptionPageDTO.getSize());
        Page<SysException> eppage=page(exceptionPage,wrapper);
        System.out.println(eppage.getRecords());
        return eppage.getRecords();
    }

    /*更新异常表*/
    public boolean updateException(ExceptionUpdateDTO exceptionUpdateDTO){
        QueryWrapper<SysException> wrapper=new QueryWrapper<>();
        wrapper.lambda().eq(SysException::getId,exceptionUpdateDTO.getId());
        SysException sysException=new SysException();
        sysException.setExceptionDesception(exceptionUpdateDTO.getExceptionDesception());
        sysException.setExceptionCode(exceptionUpdateDTO.getExceptionCode());
        sysException.setExecptionTip(exceptionUpdateDTO.getExecptionTip());
        sysException.setModelName(exceptionUpdateDTO.getModelName());
        sysException.setModelType(exceptionUpdateDTO.getModelType());
        return update(sysException,wrapper);
    }

}
