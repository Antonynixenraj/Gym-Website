package com.gym.site.Configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class PasswordEncrypt {
    public String passwordEncrypt(String password){
        return new BCryptPasswordEncoder().encode(password);
    }
    public boolean passwordMatch(String password,String hash){
        return new BCryptPasswordEncoder().matches(password,hash);
    }
}
