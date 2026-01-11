package com.heima.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.user.dtos.LoginDto;
import com.heima.model.user.pojos.ApUser;


public interface ApUserService extends IService<ApUser> {

    /**
     * app端登录
     * @param dto 登录的手机号和密码
     * @return ResponseResult 登录结果
     */
     ResponseResult login(LoginDto dto);

}
