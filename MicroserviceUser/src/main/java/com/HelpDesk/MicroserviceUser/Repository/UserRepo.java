package com.HelpDesk.MicroserviceUser.Repository;


import com.HelpDesk.MicroserviceUser.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepo extends JpaRepository<User, UUID> {

    @Query("SELECT u FROM User u WHERE u.username= :username")
    Optional<User> findUserByUsername(@Param("username")String username);
}

