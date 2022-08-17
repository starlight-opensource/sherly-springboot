package com.guzi.sherly.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.guzi.sherly.manager.SysExceptionManager;
import com.guzi.sherly.model.PageResult;
import com.guzi.sherly.model.admin.Department;
import com.guzi.sherly.model.admin.SysException;
import com.guzi.sherly.model.dto.*;
import com.guzi.sherly.model.vo.ExceptionVO;
import com.guzi.sherly.model.vo.ModelVO;
import com.guzi.sherly.model.vo.UserPageVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class SysExceptionService {

    @Autowired
    private SysExceptionManager sysExceptionManager;

    /**
     * 查询所有模块
     * @return
     */
    public List<ModelVO> listModelAll() {
        List<SysException> sysExceptions = sysExceptionManager.listModels();
        return sysExceptions.stream().map(e -> {
            ModelVO modelVO = new ModelVO();
            modelVO.setModelId(e.getId());
            modelVO.setModelName(e.getName());
            modelVO.setModelDesception(e.getDesception());
            return modelVO;
        }).collect(Collectors.toList());
    }

    /**
     * 模块分页
     * @param dto
     * @return
     */
    public PageResult listModelPage(ModelPageDTO dto){
        IPage<SysException> page = sysExceptionManager.listModelPage(dto);
        // 对象转换成vo类型
        List<ModelVO> result = page.getRecords().stream().map(e -> {
            ModelVO modelVO = new ModelVO();
            modelVO.setModelId(e.getId());
            modelVO.setModelName(e.getName());
            modelVO.setModelDesception(e.getDesception());
            return modelVO;
        }).collect(Collectors.toList());
        return PageResult.build(result, page.getCurrent(), page.getSize(), page.getTotal());
    }

    /**
     * 异常分页
     * @param dto
     * @return
     */
    public PageResult listExceptionPage(ExceptionPageDTO dto) {
        IPage<SysException> page = sysExceptionManager.listExceptionPage(dto);
        // 对象转换成vo类型
        List<ExceptionVO> result = page.getRecords().stream().map(e -> {
           String modelName = sysExceptionManager.getModelName(e.getParentId());
           ExceptionVO exceptionVO = new ExceptionVO();
           exceptionVO.setExceptionId(e.getId());
           exceptionVO.setExceptionCode(e.getCode());
           exceptionVO.setExceptionTip(e.getName());
           exceptionVO.setModelName(modelName);
           exceptionVO.setExceptionDesception(e.getDesception());
           return exceptionVO;
        }).collect(Collectors.toList());
        return PageResult.build(result, page.getCurrent(), page.getSize(), page.getTotal());
    }

    /**
     * 根据模块id查询对应异常
     * @param modelId
     * @return
     */
    public List<ExceptionVO> listException(Long modelId){
        List<SysException> sysExceptions = sysExceptionManager.getByModelId(modelId);
        // 对象转换成vo类型
        return sysExceptions.stream().map(e -> {
            String modelName = sysExceptionManager.getModelName(e.getParentId());
            ExceptionVO exceptionVO = new ExceptionVO();
            exceptionVO.setExceptionId(e.getId());
            exceptionVO.setExceptionCode(e.getCode());
            exceptionVO.setExceptionTip(e.getName());
            exceptionVO.setModelName(modelName);
            exceptionVO.setExceptionDesception(e.getDesception());
            return exceptionVO;
        }).collect(Collectors.toList());
    }

    /**
     * 添加模块
     * @param dto
     */
    public void saveModel(ModelInsertDTO dto){
        sysExceptionManager.saveModel(dto);
    }

    /**
     * 修改模块
     * @param dto
     */
    public void updateModel(ModelUpdateDTO dto){
        sysExceptionManager.updateModel(dto);
    }

    /**
     * 删除模块及对应的异常
     * @param modelId
     */
    public void removeModel(Long modelId){
        sysExceptionManager.removeModel(modelId);
    }

    /**
     * 删除异常
     * @param sysExceptionId
     */
    public void removeException(Long sysExceptionId){
        sysExceptionManager.removeSysException(sysExceptionId);
    }

    /**
     * 添加异常
     * @param dto
     */
    public void saveException(ExceptionInsertDTO dto){
        sysExceptionManager.saveException(dto);
    }

    /**
     * 修改异常
     * @param dto
     */
    public void updateException(ExceptionUpdateDTO dto){
        sysExceptionManager.updateException(dto);
    }
}
