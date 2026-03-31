package com.anonystick.springboot.entity.user;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name= "java user 001")
public class userEntity {

    @Id
    private Long id;
    private String userName;
    private String userEmail;
}
