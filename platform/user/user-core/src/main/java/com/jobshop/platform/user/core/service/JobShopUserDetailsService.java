package com.jobshop.platform.user.core.service;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.RoleRepository;
import com.jobshop.platform.user.api.repository.UserRepository;
import com.jobshop.platform.user.model.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@LogClass
@RequiredArgsConstructor
public class JobShopUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.selectByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        boolean deleted = user.getSoftDeletion() != null && Boolean.TRUE.equals(user.getSoftDeletion().getIsDeleted());
        if (deleted || !Boolean.TRUE.equals(user.getIsEnabled())) {
            throw new UsernameNotFoundException("User is disabled or deleted: " + email);
        }

        List<GrantedAuthority> authorities = new ArrayList<>();
        if (user.getRole() != null) {
            authorities.add(new SimpleGrantedAuthority(user.getRole().name()));
            List<String> scopeIds = roleRepository.selectScopeIdsByRoleId(user.getRole().getRoleId());
            for (String scopeId : scopeIds) {
                authorities.add(new SimpleGrantedAuthority(scopeId));
            }
        }

        return org.springframework.security.core.userdetails.User.withUsername(user.getEmail())
                .password(user.getPasswordHash())
                .authorities(authorities)
                .build();
    }
}
