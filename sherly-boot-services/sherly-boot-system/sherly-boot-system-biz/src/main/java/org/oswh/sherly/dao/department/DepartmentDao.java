package org.oswh.sherly.dao.department;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.oswh.sherly.common.mybatisplus.service.SherlyServiceImpl;
import org.oswh.sherly.mapper.department.DepartmentMapper;
import org.oswh.sherly.model.DepartmentDO;
import org.springframework.stereotype.Service;

/**
 * @author 周孟凡
 * @date 2022/3/30
 */
@Service
public class DepartmentDao extends SherlyServiceImpl<DepartmentMapper, DepartmentDO> {

    /**
     * 根据部门名称查询部门数据
     * @param departmentName
     * @return
     */
    public DepartmentDO getByDepartmentName(String departmentName) {
        LambdaQueryWrapper<DepartmentDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DepartmentDO::getDepartmentName, departmentName);
        return this.getOne(wrapper, false);
    }
}
