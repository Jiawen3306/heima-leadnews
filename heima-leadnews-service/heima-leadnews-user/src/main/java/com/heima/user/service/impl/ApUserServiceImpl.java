package com.heima.user.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.common.enums.AppHttpCodeEnum;
import com.heima.model.user.dtos.LoginDto;
import com.heima.model.user.pojos.ApUser;
import com.heima.user.mapper.ApUserMapper;
import com.heima.user.service.ApUserService;
import com.heima.utils.common.AppJwtUtil;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.HashMap;
import java.util.Map;

@Service
@AllArgsConstructor
public class ApUserServiceImpl extends ServiceImpl<ApUserMapper, ApUser>  implements ApUserService {



    @Override
    public ResponseResult login(LoginDto dto) {

        // 游客同样返回token id = 0
        if (StringUtils.isBlank(dto.getPhone()) && StringUtils.isBlank(dto.getPassword())){
            Map<String,Object> map = new HashMap<>();
            map.put("token", AppJwtUtil.getToken(0L));
            return ResponseResult.okResult(map);
        }

        // 正常登录
        // 1.查询用户
        ApUser apUser = getOne(Wrappers.<ApUser>lambdaQuery().eq(ApUser::getPhone, dto.getPhone()));
        if (apUser == null){
            return ResponseResult.errorResult(AppHttpCodeEnum.DATA_NOT_EXIST, "用户不存在");
        }
        // 2.校验用户
        // 获取密码盐
        String salt = apUser.getSalt();
        String pswd = dto.getPassword();
        // 把密码进行加密后匹配
        pswd = DigestUtils.md5DigestAsHex((pswd + salt).getBytes());
        // 判断密码是否匹配
        if (!pswd.equals(apUser.getPassword())){
            return ResponseResult.errorResult(AppHttpCodeEnum.LOGIN_PASSWORD_ERROR);
        }
        // 3.返回结果
        Map<String, Object> map = new HashMap<>();
        // 根据用户id生成token
        map.put("token", AppJwtUtil.getToken(apUser.getId().longValue()));
        // 删除密码和盐
        apUser.setSalt("");
        apUser.setPassword("");
        map.put("user", apUser);
        return ResponseResult.okResult(map);
    }
}
