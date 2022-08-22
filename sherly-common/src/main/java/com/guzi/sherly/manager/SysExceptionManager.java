package com.guzi.sherly.manager;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guzi.sherly.mapper.SysExceptionMapper;
import com.guzi.sherly.model.admin.SysException;
import com.guzi.sherly.model.dto.ModelExceptionPageDTO;
import com.guzi.sherly.util.SherlyLambdaQueryWrapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysExceptionManager extends ServiceImpl<SysExceptionMapper, SysException> {

    /**
     * 模块异常查询并分页
     * @param dto 分页条件
     * @return
     */
    public IPage<SysException> listAll(ModelExceptionPageDTO dto){
        SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper.likeIfExist(SysException::getName,dto.getModelName());
        wrapper.likeRightIfExist(SysException::getCode, dto.getExceptionCode());
        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
    }

    /**
     * 删除模块异常
     * @param modelId 模块异常id
     */
    public void removeOne(Long modelId){
        SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
        wrapper.eq(SysException::getId,modelId);
        this.remove(wrapper);
    }

    /**
     * 模块异常更新
     * @param sysException 更新模块异常信息
     */
    public void updateOne(SysException sysException){
        this.updateById(sysException);
    }

    /**
     * 模块异常新增
     * @param sysException 新增模块异常信息
     */
    public void saveOne(SysException sysException){
        this.save(sysException);
    }

    /**
     * 根据模块id查询对应异常
     * @param modelId
     * @return
     */
    public List<SysException> getByModelId(Long modelId){
        SherlyLambdaQueryWrapper<SysException> wrapper =new SherlyLambdaQueryWrapper<>();
        wrapper.eq(SysException::getParentId,modelId);
        return this.list(wrapper);
    }
//    /**
//     * 获取所有模块
//     * @return 模块集合
//     */
//    public List<SysException> listModels() {
//        SherlyLambdaQueryWrapper<SysException> wrapper =new SherlyLambdaQueryWrapper<>();
//        wrapper.eq(SysException::getType,CommonConstants.MODEL_TYPE);
//        return this.list(wrapper);
//    }
//
//    /**
//     * 模块查询并分页
//     * @param dto 分页条件
//     * @return
//     */
//    public IPage<SysException> listModelPage(ModelPageDTO dto) {
//        SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
//        wrapper.eq(SysException::getType,CommonConstants.MODEL_TYPE);
//        wrapper.likeIfExist(SysException::getName, dto.getModelName());
//        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
//    }
//
//    /**
//     * 异常查询并分页
//     * @param dto 分页条件
//     * @return
//     */
//    public IPage<SysException> listExceptionPage(ExceptionPageDTO dto) {
//        SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
//        wrapper.eq(SysException::getType, CommonConstants.EXCEPTION_TYPE);
//        wrapper.likeRightIfExist(SysException::getCode, dto.getExceptionCode());
//        return this.page(new Page<>(dto.getCurrent(), dto.getSize()), wrapper);
//    }
//

//
//    /**
//     * 模块新增
//     * @param dto 新增模块信息
//     */
//    public void saveModel(ModelInsertDTO dto){
//        SysException sysException=new SysException();
//        sysException.setName(dto.getModelName());
//        sysException.setType(dto.getModelType());
//        sysException.setDesception(dto.getModelDesception());
//        this.save(sysException);
//    }
//
//    /**
//     * 模块更新
//     * @param dto 更新模块信息
//     */
//    public void updateModel(ModelUpdateDTO dto){
//        SysException sysException=new SysException();
//        sysException.setId(dto.getModelId());
//        sysException.setName(dto.getModelName());
//        sysException.setType(dto.getModelType());
//        sysException.setDesception(dto.getModelDesception());
//        this.updateById(sysException);
//    }
//
//    /**
//     * 删除模块及对应的异常
//     * @param modelId 模块id
//     */
//    public void removeModel(Long modelId){
//        SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
//        wrapper.eq(SysException::getId,modelId).or().eq(SysException::getParentId,modelId);
//        this.remove(wrapper);
//    }
//
//    /**
//     * 删除异常
//     * @param sysExceptionId 异常id
//     */
//    public void removeSysException(Long sysExceptionId){
//        SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
//        wrapper.eq(SysException::getId,sysExceptionId);
//        this.remove(wrapper);
//    }
//
//    /**
//     * 异常新增
//     * @param dto 新增异常信息
//     */
//    public void saveException(ExceptionInsertDTO dto){
//        SysException sysException = new SysException();
//        sysException.setName(dto.getExceptionName());
//        sysException.setType(dto.getExceptionType());
//        sysException.setCode(dto.getExceptionCode());
//        sysException.setParentId(dto.getParentId());
//        sysException.setDesception(dto.getExceptionDesception());
//        this.save(sysException);
//    }
//
//    /**
//     * 异常更新
//     * @param dto 更新异常信息
//     */
//    public void updateException(ExceptionUpdateDTO dto){
//        SysException sysException = new SysException();
//        sysException.setId(dto.getExceptionId());
//        sysException.setName(dto.getExceptionName());
//        sysException.setType(dto.getExceptionType());
//        sysException.setCode(dto.getExceptionCode());
//        sysException.setParentId(dto.getParentId());
//        sysException.setDesception(dto.getExceptionDesception());
//        this.updateById(sysException);
//    }
//
//    /**
//     * 根据父类id查询模块名
//     * @param parentId
//     * @return
//     */
    public String getModelName(Integer parentId){
       SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
       wrapper.eq(SysException::getId, parentId);
       return this.getOne(wrapper).getName();

    }
//
//    public void removeException(Long exceptionId){
//        SherlyLambdaQueryWrapper<SysException> wrapper = new SherlyLambdaQueryWrapper<>();
//        wrapper.eq(SysException::getId, exceptionId);
//        this.remove(wrapper);
//    }
}
