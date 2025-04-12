package cn.botter.auth.application.controller;

import cn.botter.auth.application.convert.AuthRoleConvert;
import cn.botter.auth.application.dto.AuthRoleDTO;
import cn.botter.auth.application.exception.RegistrationException;
import cn.botter.auth.domain.entity.AuthRoleBO;
import cn.botter.auth.domain.service.AuthRoleDomainService;
import cn.botter.auth.entity.Result;
import com.alibaba.fastjson.JSON;
import com.google.common.base.Preconditions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.application.controller
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-03-17:08:21
 * @Description: 描述
 * @Version: 1.0
 */
@RestController
@RequestMapping("/role/")
@Slf4j
public class AuthRoleController {

    @Resource
    private AuthRoleDomainService authRoleDomainService;

    /**
     * 添加用户角色信息
     * @param authRoleDTO
     * @return
     */
    @RequestMapping("add")
    public Result<AuthRoleDTO> add(@RequestBody AuthRoleDTO authRoleDTO) {
        try {
            Preconditions.checkNotNull(authRoleDTO.getRoleName() , "用户角色名不能为空");
            Preconditions.checkNotNull(authRoleDTO.getRoleKey() , "用户角色key不能为空");
            if (log.isInfoEnabled()){
                log.info("AuthRoleController.add.dto:{}", JSON.toJSONString(authRoleDTO));
            }
            AuthRoleBO authRoleBO = AuthRoleConvert.INSTANCE.convertDtoToBO(authRoleDTO);
            Boolean result = authRoleDomainService.add(authRoleBO);
            if (result!=null && result){
                return Result.OK("添加用户角色成功!", result);
            }
            else {
                throw new RegistrationException("用户已存在");
            }
        } catch (Exception e) {
            log.info("AuthRoleController.add.error:{}", e.getMessage());
            return Result.FAILED("添加用户角色失败!",e.getMessage());
        }
    }

    /**
     * 更新用户角色信息
     * @param authRoleDTO
     * @return
     */
    @RequestMapping("update")
    public Result<AuthRoleDTO> update(@RequestBody AuthRoleDTO authRoleDTO) {
        try {
            Preconditions.checkNotNull(authRoleDTO.getId(),"用户角色id不能为空");
            Preconditions.checkNotNull(authRoleDTO.getRoleName() , "用户角色名不能为空");
            Preconditions.checkNotNull(authRoleDTO.getRoleKey() , "用户角色key不能为空");
            if (log.isInfoEnabled()){
                log.info("AuthRoleController.updata.dto:{}", JSON.toJSONString(authRoleDTO));
            }
            AuthRoleBO authRoleBO = AuthRoleConvert.INSTANCE.convertDtoToBO(authRoleDTO);
            Boolean result = authRoleDomainService.update(authRoleBO);
            if (result!=null && result){
                return Result.OK("修改用户角色信息成功!", result);
            }
            else {
                throw new RegistrationException("服务异常");
            }
        } catch (Exception e) {
            log.info("AuthRoleController.updata.error:{}", e.getMessage());
            return Result.FAILED("修改用户信息角色失败!",e.getMessage());
        }
    }

    /**
     * 删除用户角色信息
     * @param authRoleDTO
     * @return
     */
    @RequestMapping("delete")
    public Result<AuthRoleDTO> delete(@RequestBody AuthRoleDTO authRoleDTO) {
        try {
            Preconditions.checkNotNull(authRoleDTO.getId(),"用户角色id不能为空");
            if (log.isInfoEnabled()){
                log.info("AuthRoleController.delete.dto:{}", JSON.toJSONString(authRoleDTO));
            }
            AuthRoleBO authRoleBO = AuthRoleConvert.INSTANCE.convertDtoToBO(authRoleDTO);
            Boolean result = authRoleDomainService.delete(authRoleBO);
            if (result!=null && result){
                return Result.OK("删除用户角色信息成功!", result);
            }
            else {
                throw new RegistrationException("服务异常");
            }
        } catch (Exception e) {
            log.info("AuthRoleController.delete.error:{}", e.getMessage());
            return Result.FAILED("删除用户信息角色失败!",e.getMessage());
        }
    }


}
