package com.forohub.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.User;

import java.util.ArrayList;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Aquí normalmente buscarías el usuario en la base de datos
        // Por simplicidad, devolvemos un usuario estático
        if ("admin".equals(username)) {
            return User.builder()
                    .username("admin")
                    .password("$2a$10$w2J.zxL3lJxMnH9kIl6rGOiB.hb1dfjTcH2shtxdkpFokH6Wm4d4K") // password: admin123
                    .roles("ADMIN")
                    .build();
        } else {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }
    }
}
