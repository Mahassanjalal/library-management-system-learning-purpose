package io.bootify.library_management.service;

import io.bootify.library_management.domain.User;
import io.bootify.library_management.model.JwtUserDetails;
import io.bootify.library_management.model.UserType;
import io.bootify.library_management.repos.UserRepository;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class JwtUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public JwtUserDetailsService(final UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public JwtUserDetails loadUserByUsername(final String username) {
        final User user = userRepository.findByEmailIgnoreCase(username);
        if (user == null) {
            log.warn("user not found: {}", username);
            throw new UsernameNotFoundException("User " + username + " not found");
        }
//        final String role = "admin@invalid.bootify.io".equals(username) ? UserType.ADMIN.name() : UserType.USER.name();
        final List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(user.getUserType().name()));
        return new JwtUserDetails(user.getUserId(), username, user.getPassword(), authorities);
    }

}
