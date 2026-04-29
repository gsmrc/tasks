package com.finmkt.securityApplication2.configuration

import com.finmkt.securityApplication2.model.User
import com.finmkt.securityApplication2.repo.UserRepo
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.config.core.userdetails.UserDetailsResourceFactoryBean
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException

class MyUserDetailsService implements UserDetailsService{

    @Autowired
    UserRepo userRepo

    @Override
    UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


        Optional<User> user = userRepo.findByUsername(username);
        if(user.isEmpty())
        {
            throw new UsernameNotFoundException("Username Not Found...!")
        }

        User user1 = user.get()
        return new UserPrincipal(user);


    }
}
