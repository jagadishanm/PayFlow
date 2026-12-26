
package com.payflow.user.service.impl;

import com.payflow.config.JwtService;
import com.payflow.user.dto.LoginRequest;
import com.payflow.user.dto.LoginResponse;
import com.payflow.user.dto.RegisterRequest;
import com.payflow.user.dto.RegisterResponse;
import com.payflow.user.entity.Role;
import com.payflow.user.enums.RoleName;
import com.payflow.user.entity.User;
import com.payflow.user.enums.AccountStatus;
import com.payflow.user.repository.RoleRepository;
import com.payflow.user.repository.UserRepository;
import com.payflow.user.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional
    public RegisterResponse registerCustomer(RegisterRequest request) {

        if (userRepository.existsByEmailIgnoreCase(request.email())) {
            throw new IllegalArgumentException("Email is already registered");
        }

        Role customerRole = roleRepository.findByName(RoleName.CUSTOMER)
                .orElseThrow(() ->
                        new IllegalStateException("CUSTOMER role not found in database"));

        String encodedPassword = passwordEncoder.encode(request.password());

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPasswordHash(encodedPassword);
        user.setAccountStatus(AccountStatus.ACTIVE);
        user.getRoles().add(customerRole);

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getAccountStatus().name(),
                "Customer registered successfully"
        );
    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        User user = userRepository.findByEmailIgnoreCase(request.email())
                .orElseThrow(() ->
                        new IllegalStateException("User not found"));

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getId()
        );

        return new LoginResponse(
                token,
                "Bearer",
                3600L,
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }
}
