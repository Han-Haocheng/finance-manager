package org.hanhaocheng.finance.service;


import org.hanhaocheng.finance.entity.User;
import org.hanhaocheng.finance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicBoolean;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public boolean checkIdAndPws(Integer id, String password) {
        AtomicBoolean flag = new AtomicBoolean(false);
        userRepository.findById(id).ifPresent(user -> flag.set(password.equals(user.getPassword())));
        return flag.get();
    }

    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    public User getUserByName(String name) {
        return userRepository.findByUsername(name).orElse(null);
    }

    public boolean setUser(User user) {
        if (user == null) {
            return false;
        }
        User oldUser = userRepository.findByUsername(user.getUsername()).orElse(null);
        if (oldUser == null) {
            return false;
        }

        String username = oldUser.getUsername();
        String password = oldUser.getPassword();
        String email = oldUser.getEmail();
        String phone = oldUser.getPhone();

        // 如果  新用户名 不等于 老用户名
        //      也不等于老邮箱
        //      也不等于老手机号
        //
        // 则   设置失败

        if (!user.getUsername().equals(username)) {
            if (user.getUsername().equals(email)) {
                user.setUsername(username);
            } else if (user.getUsername().equals(phone)) {
                user.setPhone(phone);
            } else {
                return false;
            }
        }
        userRepository.save(user);
        return true;
    }

    public boolean addUser(User user) {
        if (user == null) {
            return false;
        }
        userRepository.existsByUsername(user.getUsername());
        User oldUser = userRepository.findByUsername(user.getUsername()).orElse(null);
        if (oldUser == null) {

        }
    }

    public boolean delUserByName(String username) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return false;
        }
        userRepository.deleteById(user.getUid());
        return true;
    }
}
