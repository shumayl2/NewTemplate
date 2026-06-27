package com.Shumayl.demo.Repository;

import com.Shumayl.demo.Entity.UserForAuthentication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserAuthRespo  extends JpaRepository<UserForAuthentication,Long> {

    Optional<UserForAuthentication> findByUsername(String username);
}
