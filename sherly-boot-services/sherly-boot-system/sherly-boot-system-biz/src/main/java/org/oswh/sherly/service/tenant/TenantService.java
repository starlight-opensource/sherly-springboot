package org.oswh.sherly.service.tenant;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.SneakyThrows;
import org.oswh.sherly.common.constants.SqlParam;
import org.oswh.sherly.common.constants.SqlStatement;
import org.oswh.sherly.common.exception.BizException;
import org.oswh.sherly.common.model.PageResult;
import org.oswh.sherly.common.security.util.SecurityUtil;
import org.oswh.sherly.common.util.ExecSqlUtil;
import org.oswh.sherly.common.util.GlobalPropertiesUtil;
import org.oswh.sherly.controller.tenant.dto.*;
import org.oswh.sherly.controller.tenant.eo.TenantEO;
import org.oswh.sherly.dao.tenant.TenantDao;
import org.oswh.sherly.mapper.department.DepartmentMapper;
import org.oswh.sherly.mapper.menu.MenuMapper;
import org.oswh.sherly.mapper.role.RoleMapper;
import org.oswh.sherly.mapper.role.RoleMenuMapper;
import org.oswh.sherly.mapper.user.AccountUserMapper;
import org.oswh.sherly.mapper.user.UserMapper;
import org.oswh.sherly.mapper.user.UserRoleMapper;
import org.oswh.sherly.model.*;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

import static org.oswh.sherly.common.contants.CommonConstants.ROOT_PARENT_ID;
import static org.oswh.sherly.common.enums.UsableEnum.ENABLE;
import static org.oswh.sherly.common.exception.enums.AdminErrorEnum.DELETE_TENANT_ERROR;
import static org.oswh.sherly.common.exception.enums.AdminErrorEnum.TENANT_REPEAT;
import static org.oswh.sherly.controller.user.enums.GenderEnum.MALE;


/**
 * @author 谷子毅
 * @date 2022/3/24
 */
@Service
public class TenantService {

    @Resource
    private TenantDao tenantDao;

    @Resource
    private UserMapper userMapper;

    @Resource
    private RoleMapper roleMapper;

    @Resource
    private UserRoleMapper userRoleMapper;

    @Resource
    private DepartmentMapper departmentMapper;

    @Resource
    private MenuMapper menuMapper;

    @Resource
    private RoleMenuMapper roleMenuMapper;

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private AccountUserMapper accountUserMapper;

    /**
     * 租户条件分页
     * @param dto
     * @return
     */
    public PageResult<TenantPageRespDTO> listPage(TenantPageReqDTO dto) {

        IPage<TenantDO> page = tenantDao.listPage(dto);

        List<TenantPageRespDTO> result = page.getRecords().stream().map(e -> {
            TenantPageRespDTO vo = new TenantPageRespDTO();
            BeanUtils.copyProperties(e, vo);
            return vo;
        }).collect(Collectors.toList());

        return PageResult.build(result, page.getTotal());
    }

    /**
     * 租户新增
     * @param dto
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveOne(TenantInsertReqDTO dto) {
        // 查重
        TenantDO one = tenantDao.getByTenantNameOrTenantCode(dto.getTenantName(), dto.getTenantCode());
        if (one != null) {
            throw new BizException(TENANT_REPEAT);
        }

        TenantDO tenantDO = new TenantDO();
        BeanUtils.copyProperties(dto, tenantDO);
        tenantDao.save(tenantDO);

        // 执行sql语句创建新租户的数据库表
        ExecSqlUtil.execSql(SqlStatement.CREATE_TENANT, Collections.singletonMap(SqlParam.DATABASE, dto.getTenantCode()));

        // 新建用户租户
        AccountUserDO accountUserDO = accountUserMapper.getByPhone(dto.getContactPhone());
        if (accountUserDO == null) {
            accountUserDO = new AccountUserDO();
            accountUserDO.setPhone(dto.getContactPhone());
            accountUserDO.setPassword(passwordEncoder.encode(GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultPassword()));
            accountUserDO.setTenantData(dto.getTenantCode());
            accountUserDO.setLastLoginTenantCode(dto.getTenantCode());
            accountUserMapper.insert(accountUserDO);
        } else {
            List<String> split = StrUtil.split(accountUserDO.getTenantData(), ",");
            split.add(dto.getTenantCode());
            split = split.stream().filter(StrUtil::isNotBlank).collect(Collectors.toList());
            String tenantData = String.join(",", split);
            accountUserDO.setTenantData(tenantData);
            accountUserMapper.updateById(accountUserDO);
        }

        // 设置要操作的租户数据库
        SecurityUtil.setOperateTenantCode(dto.getTenantCode());

        // 新建部门
        DepartmentDO departmentDO = new DepartmentDO();
        departmentDO.setDepartmentName(dto.getTenantName());
        departmentDO.setParentId(ROOT_PARENT_ID);
        departmentDO.setSort(1);
        departmentMapper.insert(departmentDO);

        // 新建角色
        RoleDO roleDO = new RoleDO();
        roleDO.setRoleName("超级管理员");
        roleMapper.insert(roleDO);

        // 新建用户
        UserDO userDO = new UserDO();
        userDO.setAccountUserId(accountUserDO.getAccountUserId());
        userDO.setPhone(dto.getContactPhone());
        userDO.setRealName(dto.getContactUser());
        userDO.setUsable(ENABLE);
        userDO.setDepartmentId(departmentDO.getDepartmentId());
        userDO.setGender(MALE);
        userDO.setLastLoginTime(new Date());
        userMapper.insert(userDO);

        // 关联用户角色
        UserRoleDO userRoleDO = new UserRoleDO();
        userRoleDO.setRoleId(roleDO.getRoleId());
        userRoleDO.setUserId(userDO.getUserId());
        userRoleMapper.insert(userRoleDO);

        SecurityUtil.clearOperateTenantCode();

    }

    /**
     * 租户更新
     * @param dto
     */
    public void updateOne(TenantUpdateReqDTO dto) {
        TenantDO tenantDO = new TenantDO();
        BeanUtils.copyProperties(dto, tenantDO);
        tenantDao.updateById(tenantDO);
    }

    /**
     * 租户删除
     * @param tenantId
     */
    public void removeOne(Long tenantId) {
        if (Objects.equals(tenantId, 1L)) {
            throw new BizException(DELETE_TENANT_ERROR);
        }
        tenantDao.removeById(tenantId);
    }

    /**
     * 租户菜单更新
     * @param dto
     */
    @Transactional(rollbackFor = Exception.class)
    public void updateMenu(TenantMenuUpdateReqDTO dto) {
        TenantDO tenantDO = tenantDao.getById(dto.getTenantId());
        if (tenantDO.getTenantCode().equals(GlobalPropertiesUtil.SHERLY_PROPERTIES.getDefaultDb())) {
            return;
        }

        List<Long> menuIds = dto.getMenuIds();
        List<MenuDO> menuDOs = menuMapper.selectBatchIds(menuIds);

        SecurityUtil.setOperateTenantCode(tenantDO.getTenantCode());

        // 先清空菜单，再分配新的菜单
        menuMapper.removeAll();
        menuMapper.insertBatch(menuDOs);

        // 处理角色菜单数据
        List<RoleDO> roleDOs = roleMapper.selectList();
        roleDOs.forEach(e -> {
            // 如果是管理员
            if (Objects.equals(e.getRoleId(), 1L)) {
                roleMenuMapper.removeByRoleId(1L);
                roleMenuMapper.saveRoleMenu(1L, menuIds);
                return;
            }
            // 如果是其他角色
            List<RoleMenuDO> roleMenuDOs = roleMenuMapper.listByRoleId(e.getRoleId());
            List<Long> oldMenuIds = roleMenuDOs.stream().map(RoleMenuDO::getMenuId).collect(Collectors.toList());
            Set<Long> resultMenuIds = CollUtil.intersectionDistinct(menuIds, oldMenuIds);
            roleMenuMapper.removeByRoleId(e.getRoleId());
            roleMenuMapper.saveRoleMenu(e.getRoleId(), resultMenuIds);
        });

        SecurityUtil.clearOperateTenantCode();
    }

    /**
     * 租户菜单列表
     * @param tenantId
     * @return
     */
    public List<Long> listMenu(Long tenantId) {
        TenantDO tenantDO = tenantDao.getById(tenantId);

        SecurityUtil.setOperateTenantCode(tenantDO.getTenantCode());
        List<MenuDO> list = menuMapper.selectList();
        SecurityUtil.clearOperateTenantCode();

        return list.stream().map(MenuDO::getMenuId).collect(Collectors.toList());
    }

    /**
     * 租户导出
     * @param response
     */
    @SneakyThrows
    public void listExport(HttpServletResponse response) {
        List<TenantDO> list = tenantDao.list();

        List<TenantEO> result = list.stream().map(e -> {
            TenantEO tenantEO = new TenantEO();
            BeanUtils.copyProperties(e, tenantEO);
            return tenantEO;
        }).collect(Collectors.toList());

        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("租户列表", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        EasyExcel.write(response.getOutputStream(), TenantEO.class)
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                .sheet("租户列表")
                .doWrite(result);
    }


}
