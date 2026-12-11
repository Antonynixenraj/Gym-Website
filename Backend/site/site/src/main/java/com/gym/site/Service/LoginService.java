package com.gym.site.Service;

import com.gym.site.Configuration.PasswordEncrypt;
import com.gym.site.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class LoginService {

        @Autowired
        UserRepo repo;

        @Autowired
        PasswordEncrypt encrypt;

        public LoginService(UserRepo repo) {
            this.repo = repo;
        }

        public Boolean loginAuth(String email, String password) {

            String encryptedPassword = repo.findPasswordByEmail(email).get().getPassword();

            return encrypt.passwordMatch(password, encryptedPassword);
        }


}
