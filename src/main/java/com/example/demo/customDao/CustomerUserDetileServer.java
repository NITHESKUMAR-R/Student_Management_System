package com.example.demo.customDao;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.loginEntity;
import com.example.demo.repo.loginRepo;

@Service
public class CustomerUserDetileServer implements UserDetailsService {
    private final loginRepo repo;

    public CustomerUserDetileServer(loginRepo repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String phoneNumber) throws UsernameNotFoundException {
        loginEntity account = repo.findByPhoneNo(phoneNumber)
                .orElseThrow(() -> new UsernameNotFoundException("Account not found"));
        if (account.getPassword() == null || !account.isRegistered()) {
            throw new UsernameNotFoundException("Account registration is not completed");
        }
        return new User(account.getPhoneNo(), account.getPassword(),
                List.of(new SimpleGrantedAuthority(account.getRole())));
    }
}
