package com.revision.purpleStore.service.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.revision.purpleStore.entity.User;
import com.revision.purpleStore.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomUserImplementation implements UserDetailsService {
    @Autowired
    UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

            User user =userRepository.findByEmail(username);
            if(user==null) {
                throw new UsernameNotFoundException("user or seller not found with this email!!!");
            }

        List<GrantedAuthority> authorityList=new ArrayList<>();
        authorityList.add(new SimpleGrantedAuthority(user.getRole().toString()));

        return new org.springframework.security.core.userdetails.User(user.getEmail(),user.getPassword(),authorityList);


    }


}
