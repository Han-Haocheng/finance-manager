package org.hanhaocheng.finance.control;

import jakarta.validation.Valid;
import org.hanhaocheng.finance.entity.User;
import org.hanhaocheng.finance.model.IdentityModel;
import org.hanhaocheng.finance.model.UserModel;
import org.hanhaocheng.finance.request.UserOperateRequest;
import org.hanhaocheng.finance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/add")
    @ResponseBody
    public ResponseEntity<Map<String, String>> add(@Valid @RequestBody UserOperateRequest userOperateRequest) {
        return ResponseEntity.ok(Map.of("status", "success", "message", "用户创建成功"));
    }

    @DeleteMapping("/del")
    ResponseEntity<Map<String, String>> del(@Valid @RequestBody UserOperateRequest userOperateRequest) {
        if (!userService.delUserByName(userOperateRequest.getIdentityModel().getUsername())) {
            return new ResponseEntity<>(Map.of("status", "error"), HttpStatus.BAD_REQUEST);
        }

        return ResponseEntity.ok(Map.of("status", "success"));
    }

    @PutMapping("/set")
    ResponseEntity<Map<String, String>> set(@Valid @RequestBody UserOperateRequest userOperateRequest) {
        UserModel userModel = userOperateRequest.getUserModel();
        User user = new User(userOperateRequest.getIdentityModel().getUsername(), userModel.getEmail(), userModel.getPhone(), userModel.getPassword());

        if (!userService.setUser(user))
            return ResponseEntity.ok(Map.of("status", "success"));
    }

    @GetMapping("/get")
    @ResponseBody
    UserModel getByUsername(@Valid @RequestBody UserOperateRequest userOperateRequest) {
        UserModel userModel = new UserModel();

        return userModel;
    }

    @RequestMapping("/hello")
    @ResponseBody
    public String hello() {
        return "hello world";
    }
}
