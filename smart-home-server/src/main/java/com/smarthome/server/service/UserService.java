package com.smarthome.server.service;

import com.smarthome.pojo.dto.RoleAssignDTO;
import com.smarthome.pojo.dto.UserAddDTO;
import com.smarthome.pojo.dto.UserLoginDTO;
import com.smarthome.pojo.vo.UserVO;

import java.util.List;
import java.util.Map;

/**
 * 家庭成员服务接口
 */
public interface UserService {
    /**
     * 用户登录（生成JWT令牌）
     */
    Map<String, Object> login(UserLoginDTO dto);

    /**
     * 新增家庭成员
     */
    void addUser(UserAddDTO dto);

    /**
     * 为用户分配角色
     */
    void assignRole(RoleAssignDTO dto);

    /**
     * 查询所有家庭成员
     */
    List<UserVO> listUser();
}