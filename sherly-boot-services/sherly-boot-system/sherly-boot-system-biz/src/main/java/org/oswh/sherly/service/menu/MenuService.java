package org.oswh.sherly.service.menu;

import org.oswh.sherly.common.modules.exception.BizException;
import org.oswh.sherly.controller.menu.dto.*;
import org.oswh.sherly.mapper.menu.MenuMapper;
import org.oswh.sherly.mapper.role.RoleMenuMapper;
import org.oswh.sherly.model.MenuDO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.constants.CommonConstants.ROOT_PARENT_ID;
import static org.oswh.sherly.common.modules.exception.enums.AdminErrorEnum.*;
import static org.oswh.sherly.convertor.menu.MenuConvertor.MenuConvertor;

/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@Service
public class MenuService {

    @Resource
    private MenuMapper menuMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    /**
     * 查询菜单树
     * @return
     */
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
    public void saveOne(MenuInsertReqDTO dto) {
        MenuDO menuDO = MenuConvertor.convertToDO(dto);
        menuMapper.insert(menuDO);
    }



    /**
     * 菜单删除
     * @param reqDTO
     */
    public void removeOne(MenuDeleteReqDTO reqDTO) {
        String menuId = reqDTO.getMenuId();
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
     * @param reqDTO
     */
    public void updateOne(MenuUpdateReqDTO reqDTO) {
        if (Objects.equals(reqDTO.getParentId(), reqDTO.getMenuId())) {
            throw new BizException(MENU_PARENT_SELF);
        }
        MenuDO menuDO = MenuConvertor.convertToDO(reqDTO);
        menuMapper.updateById(menuDO);
    }

    /**
     * 菜单详情
     * @param reqDTO
     */
    public MenuDetailRespDTO detail(MenuDetailReqDTO reqDTO) {
        MenuDO menu = menuMapper.selectById(reqDTO.getMenuId());

        return MenuConvertor.convertToDetailRespDTO(menu);
    }
}
