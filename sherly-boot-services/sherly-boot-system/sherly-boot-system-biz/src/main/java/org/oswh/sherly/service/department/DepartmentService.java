package org.oswh.sherly.service.department;


import org.oswh.sherly.common.modules.exception.BizException;
import org.oswh.sherly.controller.department.dto.DepartmentInsertReqDTO;
import org.oswh.sherly.controller.department.dto.DepartmentRespDTO;
import org.oswh.sherly.controller.department.dto.DepartmentUpdateReqDTO;
import org.oswh.sherly.mapper.department.DepartmentMapper;
import org.oswh.sherly.mapper.user.UserMapper;
import org.oswh.sherly.model.DepartmentDO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.constants.CommonConstants.ROOT_PARENT_ID;
import static org.oswh.sherly.common.modules.exception.enums.AdminErrorEnum.*;

/**
 * @author 谷子毅
 * @date 2022/3/30
 */
@Service
public class DepartmentService {

    @Resource
    private DepartmentMapper departmentMapper;

    @Resource
    private UserMapper userMapper;

    /**
     * 查询部门树
     * @return
     */
    public List<DepartmentRespDTO> listTree() {
        List<DepartmentDO> list = departmentMapper.selectList();

        // 对象转换成vo类型
        List<DepartmentRespDTO> all = list.stream()
                .sorted(Comparator.comparing(DepartmentDO::getSort))
                .map(e -> {
                    DepartmentRespDTO vo = new DepartmentRespDTO();
                    BeanUtils.copyProperties(e, vo);
                    return vo;
                }).collect(Collectors.toList());

        // 拼装子结点并返回
        return all.stream()
                .filter(e -> Objects.equals(e.getParentId(), ROOT_PARENT_ID))
                .peek(e -> e.setChildren(getChildren(e, all)))
                .collect(Collectors.toList());
    }

    /**
     * 递归拼装子结点
     * @param parent
     * @param all
     * @return
     */
    private List<DepartmentRespDTO> getChildren(DepartmentRespDTO parent, List<DepartmentRespDTO> all) {
        return all.stream()
                .filter(e -> Objects.equals(e.getParentId(), parent.getDepartmentId()))
                .peek(e -> e.setChildren(getChildren(e, all)))
                .collect(Collectors.toList());
    }

    /**
     * 部门新增
     * @param dto
     */
    public void saveOne(DepartmentInsertReqDTO dto) {
        // 查重
        DepartmentDO one = departmentMapper.getByDepartmentName(dto.getDepartmentName());
        if (one != null) {
            throw new BizException(DEPARTMENT_REPEAT);
        }

        DepartmentDO departmentDO = new DepartmentDO();
        BeanUtils.copyProperties(dto, departmentDO);
        departmentMapper.insert(departmentDO);

    }

    /**
     * 部门更新
     * @param dto
     */
    public void updateOne(DepartmentUpdateReqDTO dto) {
        if (Objects.equals(dto.getDepartmentId(), 1L)) {
            throw new BizException(UPDATE_DEPT_ERROR);
        }
        // 查重 排除自身
        DepartmentDO one = departmentMapper.getByDepartmentName(dto.getDepartmentName());

        // 如果待修改名称已存在且不为自身
        if (one != null && !Objects.equals(one.getDepartmentId(), dto.getDepartmentId())) {
            throw new BizException(DEPARTMENT_REPEAT);
        }

        DepartmentDO departmentDO = new DepartmentDO();
        BeanUtils.copyProperties(dto, departmentDO);
        departmentMapper.updateById(departmentDO);
    }

    /**
     * 部门删除
     * @param departmentId
     */
    @Transactional(rollbackFor = Exception.class)
    public void removeOne(Long departmentId) {
        if (Objects.equals(departmentId, 1L)) {
            throw new BizException(DELETE_DEPT_ERROR);
        }
        departmentMapper.deleteById(departmentId);
        userMapper.updateDepartmentId(departmentId);
    }
}
