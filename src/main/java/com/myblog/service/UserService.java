package com.myblog.service;

import com.myblog.entity.User;
import java.util.List;

public interface UserService {
    User getByUsername(String username);
    User getById(Long id);
    User register(User user);
    User update(User user);
    void changePassword(Long id, String password);
    List<User> getAll();
}
