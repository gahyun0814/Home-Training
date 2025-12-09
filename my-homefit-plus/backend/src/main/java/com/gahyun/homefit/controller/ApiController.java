package com.gahyun.homefit.controller;

import com.gahyun.homefit.entity.Routine;
import com.gahyun.homefit.entity.User;
import com.gahyun.homefit.service.RoutineService;
import com.gahyun.homefit.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ApiController {

    private final UserService userService;
    private final RoutineService routineService;

    // ============== 1. 회원가입 ==============
    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, Object> body) {
        String email = (String) body.get("email");
        String password = (String) body.get("password");
        String name = (String) body.getOrDefault("name", "");

        Object gwObj = body.get("goalWeight");
        int goalWeight = gwObj == null ? 0 : ((Number) gwObj).intValue();

        String result = userService.register(email, password, name, goalWeight);
        return Map.of("message", result);
    }

    // ============== 2. 로그인 ==============
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");
        boolean ok = userService.login(email, password);

        if (ok) {
            return Map.of("message", "success", "email", email);
        } else {
            return Map.of("message", "fail");
        }
    }

    // ============== 3. 목표 설정 & 현재 몸무게 저장 ==============
    // POST /api/user/goal
    // body: { "email": "...", "currentWeight": 58, "goalWeight": 52 }
    @PostMapping("/user/goal")
    public Map<String, Object> setGoal(@RequestBody Map<String, Object> body) {
        String email = (String) body.get("email");
        int currentWeight = ((Number) body.get("currentWeight")).intValue();
        int goalWeight = ((Number) body.get("goalWeight")).intValue();

        User updated = userService.updateGoalAndWeight(email, currentWeight, goalWeight);
        if (updated == null) {
            return Map.of("message", "user_not_found");
        }

        int remain = Math.max(updated.getCurrentWeight() - updated.getGoalWeight(), 0);
        boolean achieved = updated.getCurrentWeight() <= updated.getGoalWeight();

        return Map.of(
                "message", "success",
                "currentWeight", updated.getCurrentWeight(),
                "goalWeight", updated.getGoalWeight(),
                "remainKg", remain,
                "achieved", achieved
        );
    }

    // ============== 4. 진행 상황 조회 ==============
    // GET /api/user/progress?email=...
    @GetMapping("/user/progress")
    public Map<String, Object> getProgress(@RequestParam String email) {
        User user = userService.getUserByEmail(email);
        if (user == null) {
            return Map.of("message", "user_not_found");
        }

        int remain = Math.max(user.getCurrentWeight() - user.getGoalWeight(), 0);
        boolean achieved = user.getCurrentWeight() <= user.getGoalWeight();

        return Map.of(
                "message", "success",
                "currentWeight", user.getCurrentWeight(),
                "goalWeight", user.getGoalWeight(),
                "remainKg", remain,
                "achieved", achieved
        );
    }

    // ============== 5. 루틴 등록 ==============
// POST /api/routines
@PostMapping("/routines")
public Map<String, Object> addRoutine(@RequestBody Routine routine) {
    Routine saved = routineService.addRoutine(routine);
    return Map.of("message", "success", "routine", saved);
}

// ============== 6. 내 루틴 전체 조회 / 부위별 조회 ==============
// GET /api/routines?ownerEmail=...&bodyPart=하체(or ALL)
@GetMapping("/routines")
public List<Routine> getRoutines(
        @RequestParam("ownerEmail") String ownerEmail,
        @RequestParam(name = "bodyPart", required = false) String bodyPart
) {
    // 서비스에서 ownerEmail + bodyPart 둘 다 받아서 처리
    return routineService.getMyRoutines(ownerEmail, bodyPart);
}
    // ============== 7. 오늘 완료 체크 ==============
    // POST /api/routines/{id}/complete-today
    @PostMapping("/routines/{id}/complete-today")
    public Map<String, Object> completeToday(@PathVariable Long id) {
        Routine updated = routineService.completeToday(id);
        if (updated == null) {
            return Map.of("message", "not_found");
        }
        return Map.of("message", "success");
    }

    // ============== 8. 루틴 삭제 ==============
    // DELETE /api/routines/{id}
    @DeleteMapping("/routines/{id}")
    public Map<String, String> deleteRoutine(@PathVariable Long id) {
        routineService.deleteRoutine(id);
        return Map.of("message", "success");
    }

    // ============== 9. 오늘의 루틴 랜덤 추천 ==============
    // GET /api/routines-random?ownerEmail=...
    @GetMapping("/routines-random")
    public Routine getRandomRoutine(@RequestParam("ownerEmail") String ownerEmail) {
        return routineService.getRandomRoutine(ownerEmail);
    }
}
