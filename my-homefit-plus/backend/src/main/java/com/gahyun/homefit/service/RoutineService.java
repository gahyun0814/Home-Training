package com.gahyun.homefit.service;

import com.gahyun.homefit.entity.Routine;
import com.gahyun.homefit.repository.RoutineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoutineService {

    private final RoutineRepository routineRepository;

    // ✅ 루틴 등록
    public Routine addRoutine(Routine routine) {
        if (routine.getCompletedDates() == null) {
            routine.setCompletedDates(new ArrayList<>());
        }
        return routineRepository.save(routine);
    }

    // ✅ 전체 루틴 중 ownerEmail / bodyPart 로 필터링해서 돌려주기
    public List<Routine> getMyRoutines(String ownerEmail, String bodyPart) {
        List<Routine> all = routineRepository.findAll();
        List<Routine> result = new ArrayList<>();

        for (Routine r : all) {
            if (r.getOwnerEmail() == null) continue;
            if (!r.getOwnerEmail().equals(ownerEmail)) continue;

            // bodyPart 가 없거나 "ALL"이면 그냥 추가
            if (bodyPart == null || bodyPart.equals("ALL")) {
                result.add(r);
            } else {
                if (bodyPart.equals(r.getBodyPart())) {
                    result.add(r);
                }
            }
        }
        return result;
    }

    // ✅ 오늘 완료 버튼
    public Routine completeToday(Long id) {
        return routineRepository.findById(id).map(r -> {
            if (r.getCompletedDates() == null) {
                r.setCompletedDates(new ArrayList<>());
            }
            LocalDate today = LocalDate.now();
            if (!r.getCompletedDates().contains(today)) {
                r.getCompletedDates().add(today);
            }
            return routineRepository.save(r);
        }).orElse(null);
    }

    // ✅ 랜덤 추천
    public Routine getRandomRoutine(String ownerEmail) {
        List<Routine> list = getMyRoutines(ownerEmail, "ALL");
        if (list.isEmpty()) return null;
        int idx = (int) (Math.random() * list.size());
        return list.get(idx);
    }

    // ✅ 삭제
    public void deleteRoutine(Long id) {
        routineRepository.deleteById(id);
    }
}
