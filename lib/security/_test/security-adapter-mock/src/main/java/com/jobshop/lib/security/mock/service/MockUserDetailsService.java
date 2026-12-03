package com.jobshop.lib.security.mock.service;

import com.jobshop.lib.user.adapter.mock.core.service.MockUsers;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Primary
@Service
public class MockUserDetailsService implements UserDetailsService {

    // Authorities are the raw API scopes checked by @Secured on the workflow-engine controllers
    @Override
    public UserDetails loadUserByUsername(String username) {
        return MockUsers.findByUsername(username)
                .map(user -> User.withUsername(user.getUsername())
                        .password("")
                        .authorities(user.getScopes().toArray(String[]::new))
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException("Mock user not found: " + username));
    }
}
