package com.example.webapisns.Security;

import com.example.webapisns.dto.User;
import com.example.webapisns.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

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
}
