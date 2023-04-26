package org.oswh.sherly.mapper.department;

import org.oswh.sherly.common.modules.mybatisplus.mapper.SherlyMapper;
import org.oswh.sherly.model.DepartmentDO;
import org.springframework.stereotype.Repository;

/**
 * @author 谷子毅
 * @date 2022/3/30
 */
@Repository
public interface DepartmentMapper extends SherlyMapper<DepartmentDO> {

    /**
     * 根据部门名称查询部门数据
     * @param departmentName
     * @return
     */
    default DepartmentDO getByDepartmentName(String departmentName) {
        return this.selectOne(DepartmentDO::getDepartmentName, departmentName);
    }
}
