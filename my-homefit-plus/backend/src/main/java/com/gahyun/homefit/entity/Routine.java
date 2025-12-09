package com.gahyun.homefit.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "routines")
public class Routine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ 이 루틴을 만든 사용자 이메일
    private String ownerEmail;

    private String title;      // 루틴 제목
    private String bodyPart;   // 하체/복부/전신
    private String level;      // 하/중/상
    private String youtubeUrl; // 유튜브 링크
    private String memo;       // 메모

    // ✅ 완료한 날짜들을 저장할 리스트
    @ElementCollection
    private List<LocalDate> completedDates;
}
