package org.hanhaocheng.finance.request;

import jakarta.validation.Valid;
import org.hanhaocheng.finance.model.IdentityModel;
import org.hanhaocheng.finance.model.UserModel;

public class UserOperateRequest {
    @Valid
    private IdentityModel identityModel;
    @Valid
    private UserModel userModel;

    public IdentityModel getIdentityModel() {
        return identityModel;
    }

    public void setIdentityModel(IdentityModel identityModel) {
        this.identityModel = identityModel;
    }

    public UserModel getUserModel() {
        return userModel;
    }

    public void setUserModel(UserModel userModel) {
        this.userModel = userModel;
    }
}
