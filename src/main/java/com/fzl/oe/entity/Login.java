package com.fzl.oe.entity;

import lombok.Data;

/**
 * 用户登录信息
 *
 * @author: ShanZhu
 * @date: 2023-11-20
 */
@Data
public class Login {

    /**
     * 用户名（id）
     */
    private String username;

    /**
     * 密码
     */
    private String password;

}
