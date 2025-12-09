package com.gahyun.homefit.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String password;   // 비밀번호

    private String name;

    private int goalWeight;    // 목표 체중

    private int currentWeight; // 현재 체중
}

