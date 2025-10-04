package org.hanhaocheng.finance.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UserModel {

    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]+$", message = "用户异常：密码必须包含英文大小写和数字")
    @Size(min = 8, max = 16, message = "用户异常：密码在8~16位")
    private String password;
    @Email(message = "用户异常：邮箱错误")
    private String email;
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "用户异常：手机号格式不正确")
    private String phone;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
