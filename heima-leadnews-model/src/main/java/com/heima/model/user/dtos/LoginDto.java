package com.heima.model.user.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Data
@Schema(description = "登录请求参数")
public class LoginDto implements Serializable {

    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;


    /**
     * 密码
     */
    @Schema(description = "密码")
    private String password;

}
