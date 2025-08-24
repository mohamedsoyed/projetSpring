package com.HelpDesk.MicroserviceUser.Repository;

import com.HelpDesk.MicroserviceUser.Model.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TokenRepo extends JpaRepository<Token, Integer> {

   @Query("select t from Token t where t.user.userId=:userid and t.isrevoked=false")
    List<Token> findAllTokensByUserId(UUID userid);

   Optional<Token> findByToken(String token);


}
