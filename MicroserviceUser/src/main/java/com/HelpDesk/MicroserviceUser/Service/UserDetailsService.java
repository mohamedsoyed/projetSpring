package com.HelpDesk.MicroserviceUser.Service;


import com.HelpDesk.MicroserviceUser.Model.MyUserDetails;
import com.HelpDesk.MicroserviceUser.Model.User;
import com.HelpDesk.MicroserviceUser.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    public MyUserDetails loadUserByUsername(String username) {
        User user= userRepo.findUserByUsername(username).orElseThrow(()->new RuntimeException("user not Found"));
        MyUserDetails userDetails = new MyUserDetails(user);
        return userDetails;
    }
}
