package com.Shumayl.demo.Security;

import com.Shumayl.demo.Entity.UserForAuthentication;
import com.Shumayl.demo.Repository.UserAuthRespo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;


@Service
@RequiredArgsConstructor
public class CustomeUserDetailService implements UserDetailsService {

    private final UserAuthRespo userAuthRespo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserForAuthentication userForAuthentication = userAuthRespo.findByUsername(username).orElseThrow();
        return userForAuthentication;
    }
}
