package com.retail.backend.service;

import com.retail.backend.dto.RegisterRequest;
import com.retail.backend.model.User;

import java.util.Optional;

public interface UserService {

    User register(RegisterRequest request);

    Optional<User> getByEmail(String email);

}