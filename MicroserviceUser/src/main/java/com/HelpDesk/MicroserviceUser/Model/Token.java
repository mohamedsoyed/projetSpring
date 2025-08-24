package com.HelpDesk.MicroserviceUser.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int tokenid;
    private String token;
    private Boolean isrevoked;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
}
