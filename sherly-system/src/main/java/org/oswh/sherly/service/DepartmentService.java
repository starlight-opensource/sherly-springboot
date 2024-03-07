package org.oswh.sherly.service;


import org.oswh.sherly.controller.dto.DepartmentInsertReqDTO;
import org.oswh.sherly.controller.dto.DepartmentRespDTO;
import org.oswh.sherly.controller.dto.DepartmentUpdateReqDTO;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/30
 */
public interface DepartmentService {

    List<DepartmentRespDTO> listTree();

    void saveOne(DepartmentInsertReqDTO dto);

    void updateOne(DepartmentUpdateReqDTO dto);

    void removeOne(String departmentId);
}
