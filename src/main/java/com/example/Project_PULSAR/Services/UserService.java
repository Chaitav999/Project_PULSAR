package com.example.Project_PULSAR.Services;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Project_PULSAR.DTO.ApiResponse;
import com.example.Project_PULSAR.Entities.Users;
import com.example.Project_PULSAR.Repositories.UsersRepository;

@Service
public class UserService {
    
    private final UsersRepository userRepo;
    private final AuthenticationManager authManager;
    private final BCryptPasswordEncoder encoder;
    private JWTService jwt;

    public UserService(
        UsersRepository userRepo, AuthenticationManager authManager, BCryptPasswordEncoder encoder, JWTService jwt){
        this.userRepo = userRepo;
        this.authManager = authManager;
        this.encoder = encoder;
        this.jwt = jwt;
    }


    public ResponseEntity<ApiResponse> registerUser(Users user) throws Exception{

        ApiResponse response = new ApiResponse();

        if(user.getFirstName() == null || user.getLastName() == null ||
            user.getEmail() == null || user.getPassword() == null){
                throw new Exception("Null value is not allowed.");
            }
        
        user.setPassword(encoder.encode(user.getPassword())); //encodes the passsword to hash
        userRepo.save(user);

        response.setSuccessStatus(true);
        response.setMessage("Registering successful");
        
        return ResponseEntity.ok(response);
    }

    public Optional<Users> getUsers(Long userId){
        
        return userRepo.findById(userId);
    }


    public ResponseEntity<ApiResponse> login(Users user){

        System.out.println("reached");
        ApiResponse response = new ApiResponse();

        try
        {
            Authentication authentication = 
                        authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));

            System.out.println("Success");
                
            if(authentication.isAuthenticated()){
                response.setSuccessStatus(true);
                response.setMessage("Login Successful.");
                
            }
            return ResponseEntity.ok(response);
            
        } catch(AuthenticationException e){
            response.setSuccessStatus(false);
            response.setMessage("Login Failed");
            System.out.println("Login failed");

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }   
        
    }
}
  //check failed login not working properly