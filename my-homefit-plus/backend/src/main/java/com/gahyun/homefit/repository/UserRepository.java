package com.gahyun.homefit.repository;

import com.gahyun.homefit.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    // 이메일로 회원 찾기 (로그인/중복체크에서 사용)
    User findByEmail(String email);
}
