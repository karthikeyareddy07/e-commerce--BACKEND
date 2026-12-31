package com.retail.backend.service;

import com.retail.backend.model.User;
import com.retail.backend.repository.UserRepository;

import java.util.Optional;

public interface UserService {

    User register(User user);

    Optional<User> getByEmail(String email);

}