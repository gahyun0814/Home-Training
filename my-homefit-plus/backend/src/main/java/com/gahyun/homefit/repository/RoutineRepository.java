package com.gahyun.homefit.repository;

import com.gahyun.homefit.entity.Routine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoutineRepository extends JpaRepository<Routine, Long> {

    // ownerEmail 기준 조회
    List<Routine> findByOwnerEmail(String ownerEmail);

    // ownerEmail + bodyPart 기준 조회
    List<Routine> findByOwnerEmailAndBodyPart(String ownerEmail, String bodyPart);
}
