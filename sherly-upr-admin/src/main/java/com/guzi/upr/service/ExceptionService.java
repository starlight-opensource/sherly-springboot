package com.guzi.upr.service;

import com.guzi.upr.manager.ExceptionManager;
import com.guzi.upr.model.admin.SysException;
import com.guzi.upr.model.dto.*;
import com.guzi.upr.model.vo.ExceptionPageVo;
import com.guzi.upr.model.vo.ModelPageVo;
import com.guzi.upr.model.vo.ModelVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExceptionService {

    @Autowired
    private ExceptionManager exceptionManager;

    /*查询所有模块*/
    public List<ModelVo> getAllModelPageVo(){
        List<SysException> sysExceptionList=exceptionManager.getAllSysModel();
        List<ModelVo> modelVoList=new ArrayList<>();
        for (SysException s:sysExceptionList) {
            ModelVo modelVo=new ModelVo();
            modelVo.setId(s.getId());
            modelVo.setModelName(s.getModelName());
            modelVo.setModelType(s.getModelType());
            modelVo.setModelDesception(s.getModelDesception());
            modelVoList.add(modelVo);
        }
        return modelVoList;
    }

    /**
     * 模糊查询模块并分页
     * @param modelPageDTO 分页条件
     * @return 查询结果
     */
    public List<ModelPageVo> getSysExceptionList(ModelPageDTO modelPageDTO){
        List<SysException> sysExceptionList=exceptionManager.modelsList(modelPageDTO);
        List<ModelPageVo> modelList=new ArrayList<>();
        for (SysException s:sysExceptionList) {
            ModelPageVo modelPageVo=new ModelPageVo();
            modelPageVo.setId(s.getId());
            modelPageVo.setModelName(s.getModelName());
            modelPageVo.setModelDesception(s.getModelDesception());
            modelList.add(modelPageVo);
        }
       return modelList;
    }

    /*添加模块*/
    public boolean saveModel(ModelInsertDTO modelInsertDTO){
       return exceptionManager.addModel(modelInsertDTO);
    }

    /* 根据模块id删除整个模块 */
    public boolean delModel(Integer id){
        return exceptionManager.deleteModel(id);
    }

    /*更新模块*/
    public boolean modifyModel(ModelUpdataDTO modelUpdataDTO){
        return exceptionManager.updateModel(modelUpdataDTO);
    }

    /*根据模块类型查询所属模块的所有异常*/
    public List<ExceptionPageVo> getAllException(Integer tid){
        List<SysException> sysExceptionList=exceptionManager.selectSysExceptionTypeById(tid);
        List<ExceptionPageVo> exceptionPageVoList=new ArrayList<>();
        for (SysException s:sysExceptionList) {
            ExceptionPageVo exceptionPageVo=new ExceptionPageVo();
            exceptionPageVo.setExceptionCode(s.getExceptionCode());
            exceptionPageVo.setExceptionDesception(s.getExceptionDesception());
            exceptionPageVo.setExecptionTip(s.getExecptionTip());
            exceptionPageVo.setModelName(s.getModelName());
            exceptionPageVoList.add(exceptionPageVo);
        }
        return exceptionPageVoList;
    }

    /**
     * 根据异常编号删除异常
     * @param code 异常编号
     * @return 删除结果
     */
    public boolean removeException(String code){
        return exceptionManager.deleceExceptionByExceptionCode(code);
    }

    /*添加异常*/
    public boolean saveException(ExceptionInsertDTO exceptionInsertDTO){
        return exceptionManager.addException(exceptionInsertDTO);
    }
    /**
     * 模糊查询异常并分页
     * @param exceptionPageDTO 分页条件
     * @return 查询结果
     */
    public List<ExceptionPageVo> getSysExceptionListByPage(ExceptionPageDTO exceptionPageDTO){
        List<SysException> sysExceptionList=exceptionManager.ExceptionsList(exceptionPageDTO);
        List<ExceptionPageVo> exceptionPageVoList=new ArrayList<>();
        for (SysException s:sysExceptionList) {
            ExceptionPageVo exceptionPageVo=new ExceptionPageVo();
            exceptionPageVo.setExecptionTip(s.getExecptionTip());
            exceptionPageVo.setExceptionCode(s.getExceptionCode());
            exceptionPageVo.setModelName(s.getModelName());
            exceptionPageVo.setExceptionDesception(s.getExceptionDesception());
            exceptionPageVoList.add(exceptionPageVo);
        }
        return exceptionPageVoList;
    }

    /*更新异常*/
    public boolean modifyException(ExceptionUpdateDTO exceptionUpdateDTO){
        return exceptionManager.updateException(exceptionUpdateDTO);
    }
}
