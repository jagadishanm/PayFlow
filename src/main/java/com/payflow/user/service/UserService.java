package com.payflow.user.service;

import com.payflow.user.dto.LoginRequest;
import com.payflow.user.dto.LoginResponse;
import com.payflow.user.dto.RegisterRequest;
import com.payflow.user.dto.RegisterResponse;

public interface UserService {

    RegisterResponse registerCustomer(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}