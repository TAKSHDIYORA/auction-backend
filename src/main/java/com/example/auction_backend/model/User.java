package com.example.auction_backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import javax.management.relation.Role;
import java.util.Collection;
import java.util.List;

@Entity//this tells springboot that this class will become a table in db.
@Table(name = "users")//this gives a custome name to table in db if this is not then table name in db was class name by default.
@Data//for generating getter and setter i use lombok
@NoArgsConstructor //automatically generates no argument construc.(lombok)
@AllArgsConstructor //automatically generates all argument construc.(lombok)
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false)
    private String username;

    private String password;

    @Column(name = "role",nullable = false)
    private String role;

}
