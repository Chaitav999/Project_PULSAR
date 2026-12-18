package com.example.Project_PULSAR.Services;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Project_PULSAR.Entities.Users;
import com.example.Project_PULSAR.Repositories.UsersRepository;
import com.example.Project_PULSAR.Security.CustomUsersDetails;

@Service
public class CustomUserDetailService implements UserDetailsService{

    private final UsersRepository userRepo;

    public CustomUserDetailService(UsersRepository userRepo){
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Optional<Users> opUser = userRepo.findByEmail(email); // stores user, if nothing found then stores null

        if(opUser.isEmpty()){
            throw new UsernameNotFoundException("User not Found.");
        }

        return new CustomUsersDetails(opUser.get());
    }
    
}
