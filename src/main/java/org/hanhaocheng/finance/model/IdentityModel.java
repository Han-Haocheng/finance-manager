package org.hanhaocheng.finance.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class IdentityModel {
    // 操作id
    @NotBlank(message = "用户异常：用户名不能为空")
    @Size(min = 8, max = 16, message = "用户异常：用户名在8~16位")
    private String username;

    // 操作密码
    @NotBlank(message = "用户异常：密码不能为空")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]+$", message = "用户异常：密码必须包含英文大小写和数字")
    @Size(min = 8, max = 16, message = "用户异常：密码在8~16位")
    private String password;


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
