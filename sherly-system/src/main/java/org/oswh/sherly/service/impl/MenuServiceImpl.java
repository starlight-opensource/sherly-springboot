package org.oswh.sherly.service.impl;

import org.oswh.sherly.controller.dto.MenuDeleteReqDTO;
import org.oswh.sherly.controller.dto.MenuInsertReqDTO;
import org.oswh.sherly.controller.dto.MenuRespDTO;
import org.oswh.sherly.controller.dto.MenuUpdateReqDTO;
import org.oswh.sherly.core.modules.exception.BizException;
import org.oswh.sherly.mapper.MenuMapper;
import org.oswh.sherly.mapper.RoleMenuMapper;
import org.oswh.sherly.model.MenuDO;
import org.oswh.sherly.service.MenuService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.convertor.MenuConvertor.MenuConvertor;
import static org.oswh.sherly.core.constants.CoreConstants.ROOT_PARENT_ID;
import static org.oswh.sherly.core.modules.exception.enums.AdminErrorEnum.*;

/**
 * @author 谷子毅
 * @date 2024/3/6
 */
@Service
public class MenuServiceImpl implements MenuService {

    @Resource
    private MenuMapper menuMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    /**
     * 查询菜单树
     * @return
     */
    @Override
    public List<MenuRespDTO> listTree() {
        List<MenuDO> list = menuMapper.selectList();

        // 对象转换成vo类型
        List<MenuRespDTO> all = list.stream().map(MenuConvertor::convertToRespDTO)
                .sorted(Comparator.comparing(MenuRespDTO::getSort)).collect(Collectors.toList());

        return all.stream().filter(e -> Objects.equals(e.getParentId(), ROOT_PARENT_ID))
                .peek(e -> e.setChildren(getChildren(e, all)))
                .collect(Collectors.toList());
    }


    /**
     * 递归拼装子结点
     * @param parent
     * @param all
     * @return
     */
    private List<MenuRespDTO> getChildren(MenuRespDTO parent, List<MenuRespDTO> all) {
        return all.stream()
                .filter(e -> Objects.equals(e.getParentId(), parent.getMenuId()))
                .peek(e -> e.setChildren(getChildren(e, all)))
                .collect(Collectors.toList());
    }

    /**
     * 菜单新增
     * @param dto
     */
    @Override
    public void saveOne(MenuInsertReqDTO dto) {
        MenuDO menuDO = MenuConvertor.convertToDO(dto);
        menuMapper.insert(menuDO);
    }

    /**
     * 菜单删除
     * @param dto
     */
    @Override
    public void removeOne(MenuDeleteReqDTO dto) {
        String menuId = dto.getMenuId();
        if (roleMenuMapper.countByMenuId(menuId) > 0) {
            throw new BizException(MENU_BOUND_ROLE);
        }
        if (menuMapper.countChildrenByMenuId(menuId) > 0) {
            throw new BizException(MENU_HAS_CHILDREN);
        }
        menuMapper.deleteById(menuId);
    }

    /**
     * 菜单更新
     * @param dto
     */
    @Override
    public void updateOne(MenuUpdateReqDTO dto) {
        if (Objects.equals(dto.getParentId(), dto.getMenuId())) {
            throw new BizException(MENU_PARENT_SELF);
        }
        MenuDO menuDO = MenuConvertor.convertToDO(dto);
        menuMapper.updateById(menuDO);
    }

}
