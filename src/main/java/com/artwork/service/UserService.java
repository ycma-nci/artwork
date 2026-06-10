package com.artwork.service;

import com.artwork.entity.User;

public interface UserService {

    void register(String username, String password);

    User login(String username, String password);

    User getById(Long userId);
}
