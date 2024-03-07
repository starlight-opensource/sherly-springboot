package org.oswh.sherly.service;

import org.oswh.sherly.controller.dto.MenuDeleteReqDTO;
import org.oswh.sherly.controller.dto.MenuInsertReqDTO;
import org.oswh.sherly.controller.dto.MenuRespDTO;
import org.oswh.sherly.controller.dto.MenuUpdateReqDTO;

import java.util.List;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
public interface MenuService {

    List<MenuRespDTO> listTree();

    void saveOne(MenuInsertReqDTO dto);

    void removeOne(MenuDeleteReqDTO dto);

    void updateOne(MenuUpdateReqDTO dto);

}
