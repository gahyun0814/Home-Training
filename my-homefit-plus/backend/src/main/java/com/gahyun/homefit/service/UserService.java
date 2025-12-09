package com.gahyun.homefit.service;

import com.gahyun.homefit.entity.User;
import com.gahyun.homefit.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // 1️⃣ 회원가입
    public String register(String email, String password, String name, int goalWeight) {

        User exist = userRepository.findByEmail(email);
        if (exist != null) {
            return "이미 존재하는 이메일입니다.";
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);  // 과제용이라 암호화 생략
        user.setName(name);
        user.setGoalWeight(goalWeight);
        user.setCurrentWeight(0);    // 처음엔 0, 나중에 목표 설정 API로 업데이트

        userRepository.save(user);
        return "success";
    }

    // 2️⃣ 로그인
    public boolean login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user == null) return false;

        return user.getPassword().equals(password);
    }

    // 3️⃣ 목표 + 현재 체중 업데이트
    public User updateGoalAndWeight(String email, int currentWeight, int goalWeight) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            return null;
        }
        user.setCurrentWeight(currentWeight);
        user.setGoalWeight(goalWeight);
        return userRepository.save(user);
    }

    // 4️⃣ 특정 사용자 정보 조회
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
