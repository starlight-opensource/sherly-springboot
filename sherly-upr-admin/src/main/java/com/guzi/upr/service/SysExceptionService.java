package com.guzi.upr.service;

import com.guzi.upr.manager.SysExceptionManager;
import com.guzi.upr.model.admin.SysException;
import com.guzi.upr.model.dto.*;
import com.guzi.upr.model.exception.BizException;
import com.guzi.upr.model.vo.SysExceptionModuleSelectVO;
import com.guzi.upr.model.vo.SysExceptionSelectAllVO;
import com.guzi.upr.model.vo.SysExceptionSelectVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static com.guzi.upr.model.exception.enums.AdminErrorEnum.*;

/**
 * @author linlong
 * @date 2022/8/4
 */
@Service
public class SysExceptionService {
    @Autowired
    private SysExceptionManager sysExceptionManager;

    /**
     *跟据模块名和异常编号查询所有模块和异常
     * @param dto:
     * @return SysExceptionSelectAllVO
     */
    public SysExceptionSelectAllVO listAll(SysExceptionSelectDTO dto){
        List<SysException> modules = sysExceptionManager.listModule(dto);
        List<SysException> exceptions = sysExceptionManager.listException(dto);
        List<SysExceptionModuleSelectVO> moduleVO= modules.stream().map(item->{
            SysExceptionModuleSelectVO vo=new SysExceptionModuleSelectVO();
            BeanUtils.copyProperties(item,vo);
            return vo;
        }).collect(Collectors.toList());

        List<SysExceptionSelectVO> exceptionVo=exceptions.stream().map(item->{
            SysExceptionSelectVO vo=new SysExceptionSelectVO();
            BeanUtils.copyProperties(item,vo);
            return vo;
        }).collect(Collectors.toList());
        SysExceptionSelectAllVO selectAllVO=new SysExceptionSelectAllVO();
        selectAllVO.setExceptionVO(exceptionVo);
        selectAllVO.setModuleVO(moduleVO);
        return selectAllVO;
    }

    /**
     *跟据id查询指定模块所有的异常
     * @param id:
     * @return List<SysExceptionSelectVO>
     */
    public List<SysExceptionSelectVO> listExceptionById(Long id){
        SysException exception=sysExceptionManager.getById(id);
        if (exception==null || exception.getExceptionCode()!=null){
            throw new BizException(MODULE_MISS);
        }
        List<SysException> exceptions = sysExceptionManager.listExceptionById(id);
        return exceptions.stream().map(item->{
            SysExceptionSelectVO vo=new SysExceptionSelectVO();
            BeanUtils.copyProperties(item,vo);
            return vo;
        }).collect(Collectors.toList());
    }

    /**
     *新增模块信息
     * @param dto:
     * @return void
     */
    public void saveModule(SysExceptionModuleInsertDTO dto){
        SysException sysException = sysExceptionManager.getByModuleName(dto.getModuleName());
        //是否重复
        if(sysException !=null){
            throw new BizException(MODULE_REPEAT);
        }
        SysException exception=new SysException();
        BeanUtils.copyProperties(dto,exception);
        sysExceptionManager.save(exception);
    }

    /**
     *新增异常信息
     * @param dto:
     * @return void
     */
    public void saveException(SysExceptionInsertDTO dto){
        SysException sysException1 = sysExceptionManager.getByModuleName(dto.getModuleName());
        SysException sysException2 = sysExceptionManager.getExceptionByCode(dto.getExceptionCode());
        //是否存在模块
        if(sysException1 ==null){
            throw new BizException(MODULE_MISS);
        }
        //异常编号是否重复
        if(sysException2 != null){
            throw new BizException(EXCEPTION_REPEAT);
        }
        SysException exception=new SysException();
        BeanUtils.copyProperties(dto,exception);
        sysExceptionManager.save(exception);
    }

    /**
     *更新模块信息
     * @param dto:
     * @return void
     */
    public void updateModule(SysExceptionModuleUpdateDTO dto){
        SysException sysException1 = sysExceptionManager.getByModuleName(dto.getModuleName());
        SysException sysException2 = sysExceptionManager.getById(dto.getId());
        //模块名称是否重复
        if(sysException1 !=null){
            throw new BizException(MODULE_REPEAT);
        }
        //该id是否存在且为模块
        if(sysException2 ==null || sysException2.getExceptionCode()!=null){
            throw new BizException(MODULE_MISS);
        }
        SysException exception=new SysException();
        BeanUtils.copyProperties(dto,exception);
        sysExceptionManager.updateById(exception);
    }

    /**
     *更新异常信息
     * @param dto:
     * @return void
     */
    public void updateException(SysExceptionUpdateDTO dto){
        SysException sysException1 = sysExceptionManager.getByModuleName(dto.getModuleName());
        SysException sysException2 = sysExceptionManager.getExceptionByCode(dto.getExceptionCode());
        SysException sysException3 = sysExceptionManager.getById(dto.getId());
        //是否存在模块以及该id是否存在且为异常项
        if(sysException1 ==null || (sysException3 ==null || sysException3.getExceptionCode()==null)){
            throw new BizException(MODULE_MISS);
        }
        //异常编号是否重复
        if(sysException2 != null){
            throw new BizException(EXCEPTION_REPEAT);
        }
        SysException exception=new SysException();
        BeanUtils.copyProperties(dto,exception);
        sysExceptionManager.updateById(exception);
    }

    /**
     * 删除模块信息
     * @param id:
     * @return void
     */
    public void removeModule(Long id){
        SysException sysException = sysExceptionManager.getById(id);
        //是否存在且为模块
        if(sysException==null || sysException.getExceptionCode()!=null){
            throw new BizException(MODULE_MISS);
        }
        sysExceptionManager.removeById(id);
    }
    /**
     * 删除异常信息
     * @param id:
     * @return void
     */
    public void removeException(Long id){
        SysException sysException = sysExceptionManager.getById(id);
        if(sysException==null || sysException.getExceptionCode()==null){
            throw new BizException(EXCEPTION_MISS);
        }
        sysExceptionManager.removeById(id);
    }
}
