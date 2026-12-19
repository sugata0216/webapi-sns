package com.example.webapisns.security;

import com.example.webapisns.dto.User;
import com.example.webapisns.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
        User user = userRepository.selectUserByLoginIdentifier(identifier);
        if (user == null) {
            throw new UsernameNotFoundException(identifier);
        }
        return new CustomUserDetails(user);
    }
    private String normalize(String identifier) {
        String value = identifier.trim();
        if (value.contains("@")) {
            return value.toLowerCase(Locale.ROOT);
        }
        if (value.matches("[+0-9\\s()-]+")) {
            return value.replaceAll("[\\s()-]", "");
        }
        return value;
    }
}
