package org.nauka.service;

import lombok.RequiredArgsConstructor;
import org.nauka.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

import static org.yaml.snakeyaml.nodes.Tag.STR;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        org.nauka.model.dao.User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UsernameNotFoundException(STR."User not found with email: \{user}");
        }
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                Collections.emptyList()
        );
    }
}
