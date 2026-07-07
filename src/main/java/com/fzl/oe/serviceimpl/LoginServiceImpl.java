package com.fzl.oe.serviceimpl;

import com.fzl.oe.entity.Admin;
import com.fzl.oe.entity.Student;
import com.fzl.oe.entity.Teacher;
import com.fzl.oe.mapper.LoginMapper;
import com.fzl.oe.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 用户登录 服务层实现类
 *
 * @author: ShanZhu
 * @date: 2023-11-20
 */
@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final LoginMapper loginMapper;

    /**
     * 管理员用户登录
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录用户信息
     */
    @Override
    public Admin adminLogin(String username, String password) {
        return loginMapper.adminLogin(username,password);
    }

    /**
     * 教师登录
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录用户信息
     */
    @Override
    public Teacher teacherLogin(String username, String password) {
        return loginMapper.teacherLogin(username,password);
    }

    /**
     * 学生登录
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录用户信息
     */
    @Override
    public Student studentLogin(String username, String password) {
        return loginMapper.studentLogin(username,password);
    }
}
