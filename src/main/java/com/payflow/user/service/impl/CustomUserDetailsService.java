package com.payflow.user.service.impl;

import com.payflow.user.entity.User;
import com.payflow.user.enums.AccountStatus;
import com.payflow.user.repository.UserRepository;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {
        {

            User user = userRepository.findByEmailIgnoreCase(email)
                    .orElseThrow(() -> new UsernameNotFoundException(
                            "User not found with email: " + email
                    ));

            String[] authorities = user.getRoles()
                    .stream()
                    .map(role -> "ROLE_" + role.getName().name())
                    .toArray(String[]::new);

            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getEmail())
                    .password(user.getPasswordHash())
                    .authorities(authorities)
                    .disabled(user.getAccountStatus() != AccountStatus.ACTIVE)
                    .build();
        }
    }
}