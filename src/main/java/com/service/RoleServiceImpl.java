package com.service;

import com.mapper.RoleMapper;
import com.pojo.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleMapper roleMapper;

    @Override
    public int getRole(Role role) {
        return roleMapper.getRole(role);
    }
}
