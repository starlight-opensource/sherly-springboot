package com.guzi.sherly.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.guzi.sherly.manager.SysExceptionManager;
import com.guzi.sherly.model.PageResult;
import com.guzi.sherly.model.admin.SysException;
import com.guzi.sherly.model.contants.CommonConstants;
import com.guzi.sherly.model.dto.*;
import com.guzi.sherly.model.vo.ExceptionVO;
import com.guzi.sherly.model.vo.ModelVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SysExceptionService {

    @Autowired
    private SysExceptionManager sysExceptionManager;

    /**
     * 查询所有模块异常分页
     * @return
     */
    public PageResult listPage(ModelExceptionPageDTO dto) {

        if(dto.getExceptionCode()!=null&&dto.getExceptionCode().length()>6){
            IPage<SysException> page = sysExceptionManager.listAll(dto);
            // 对象转换成vo类型
            List<Object> result1 = page.getRecords().stream().map(e -> {
                String modelName = sysExceptionManager.getModelName(e.getParentId());
                ExceptionVO exceptionVO = new ExceptionVO();
                exceptionVO.setExceptionId(e.getId());
                exceptionVO.setExceptionCode(e.getCode());
                exceptionVO.setExceptionTip(e.getName());
                exceptionVO.setModelName(modelName);
                exceptionVO.setExceptionDesception(e.getDesception());
                return exceptionVO;
            }).collect(Collectors.toList());
            String code = dto.getExceptionCode().substring(0,7);
            dto.setExceptionCode(code);
            IPage<SysException> page1 = sysExceptionManager.listAll(dto);
            // 对象转换成vo类型
            List<Object> result2 = page1.getRecords().stream().filter(e->e.getType().equals(CommonConstants.MODEL_TYPE)).map(e -> {
                            ModelVO modelVO = new ModelVO();
                            modelVO.setModelId(e.getId());
                            modelVO.setModelName(e.getName());
                            modelVO.setModelDesception(e.getDesception());
                            return modelVO;
            }).collect(Collectors.toList());
            result2.add(result1);
            return PageResult.build(result2, page.getCurrent(), page.getSize(), page.getTotal());
        }

        IPage<SysException> page = sysExceptionManager.listAll(dto);
        // 对象转换成vo类型
        List<Object> result = page.getRecords().stream().map(e -> {
            if (e.getType().equals(CommonConstants.MODEL_TYPE)) {
                ModelVO modelVO = new ModelVO();
                modelVO.setModelId(e.getId());
                modelVO.setModelName(e.getName());
                modelVO.setModelDesception(e.getDesception());
                return modelVO;
            }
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
     * 删除模块异常
     */
    public void removeOne(Long modelId){
        sysExceptionManager.removeOne(modelId);
    }

    /**
     * 添加模块异常
     * @param dto1 模块信息,dto2 异常信息
     */
    public void saveOne(ModelInsertDTO dto1, ExceptionInsertDTO dto2) {
        if (dto1 != null) {
            SysException sysException = new SysException();
            sysException.setName(dto1.getModelName());
            sysException.setType(dto1.getModelType());
            sysException.setDesception(dto1.getModelDesception());
            sysExceptionManager.saveOne(sysException);
        }
        if (dto2 != null) {
            SysException sysException = new SysException();
            sysException.setName(dto2.getExceptionName());
            sysException.setType(dto2.getExceptionType());
            sysException.setCode(dto2.getExceptionCode());
            sysException.setParentId(dto2.getParentId());
            sysException.setDesception(dto2.getExceptionDesception());
            sysExceptionManager.saveOne(sysException);
        }
    }

    /**
     * 修改模块异常
     * @param dto1 模块信息,dto2 异常信息
     */
    public void updateOne(ModelUpdateDTO dto1, ExceptionUpdateDTO dto2) {
        if (dto1 != null) {
            SysException sysException = new SysException();
            sysException.setId(dto1.getModelId());
            sysException.setName(dto1.getModelName());
            sysException.setType(dto1.getModelType());
            sysException.setDesception(dto1.getModelDesception());
            sysExceptionManager.updateOne(sysException);
        }
        if (dto2 != null) {
            SysException sysException = new SysException();
            sysException.setId(dto2.getExceptionId());
            sysException.setName(dto2.getExceptionName());
            sysException.setType(dto2.getExceptionType());
            sysException.setCode(dto2.getExceptionCode());
            sysException.setParentId(dto2.getParentId());
            sysException.setDesception(dto2.getExceptionDesception());
            sysExceptionManager.updateOne(sysException);
        }
    }


//    /**
//     * 查询所有模块
//     * @return
//     */
//    public List<ModelVO> listModelAll() {
//        List<SysException> sysExceptions = sysExceptionManager.listModels();
//        return sysExceptions.stream().map(e -> {
//            ModelVO modelVO = new ModelVO();
//            modelVO.setModelId(e.getId());
//            modelVO.setModelName(e.getName());
//            modelVO.setModelDesception(e.getDesception());
//            return modelVO;
//        }).collect(Collectors.toList());
//    }
//
//    /**
//     * 模块分页
//     * @param dto
//     * @return
//     */
//    public PageResult listModelPage(ModelPageDTO dto){
//        IPage<SysException> page = sysExceptionManager.listModelPage(dto);
//        // 对象转换成vo类型
//        List<ModelVO> result = page.getRecords().stream().map(e -> {
//            ModelVO modelVO = new ModelVO();
//            modelVO.setModelId(e.getId());
//            modelVO.setModelName(e.getName());
//            modelVO.setModelDesception(e.getDesception());
//            return modelVO;
//        }).collect(Collectors.toList());
//        return PageResult.build(result, page.getCurrent(), page.getSize(), page.getTotal());
//    }
//
//    /**
//     * 异常分页
//     * @param dto
//     * @return
//     */
//    public PageResult listExceptionPage(ExceptionPageDTO dto) {
//        IPage<SysException> page = sysExceptionManager.listExceptionPage(dto);
//        // 对象转换成vo类型
//        List<ExceptionVO> result = page.getRecords().stream().map(e -> {
//           String modelName = sysExceptionManager.getModelName(e.getParentId());
//           ExceptionVO exceptionVO = new ExceptionVO();
//           exceptionVO.setExceptionId(e.getId());
//           exceptionVO.setExceptionCode(e.getCode());
//           exceptionVO.setExceptionTip(e.getName());
//           exceptionVO.setModelName(modelName);
//           exceptionVO.setExceptionDesception(e.getDesception());
//           return exceptionVO;
//        }).collect(Collectors.toList());
//        return PageResult.build(result, page.getCurrent(), page.getSize(), page.getTotal());
//    }
//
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
//
//    /**
//     * 添加模块
//     * @param dto
//     */
//    public void saveModel(ModelInsertDTO dto){
//        sysExceptionManager.saveModel(dto);
//    }
//
//    /**
//     * 修改模块
//     * @param dto
//     */
//    public void updateModel(ModelUpdateDTO dto){
//        sysExceptionManager.updateModel(dto);
//    }
//
//    /**
//     * 删除模块及对应的异常
//     * @param modelId
//     */
//    public void removeModel(Long modelId){
//        sysExceptionManager.removeModel(modelId);
//    }
//
//    /**
//     * 删除异常
//     * @param sysExceptionId
//     */
//    public void removeException(Long sysExceptionId){
//        sysExceptionManager.removeSysException(sysExceptionId);
//    }
//
//    /**
//     * 添加异常
//     * @param dto
//     */
//    public void saveException(ExceptionInsertDTO dto){
//        sysExceptionManager.saveException(dto);
//    }
//
//    /**
//     * 修改异常
//     * @param dto
//     */
//    public void updateException(ExceptionUpdateDTO dto){
//        sysExceptionManager.updateException(dto);
//    }
}
