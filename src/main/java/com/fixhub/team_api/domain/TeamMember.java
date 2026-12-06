package com.fixhub.team_api.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 팀원 엔티티 (team_member 테이블).
 * User 엔티티는 향후 개발.
 */
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TeamMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // [연관관계] 팀원 여러 명(Many)이 팀 하나(One)에 속함 -> N:1
    // DB에는 team_id라는 외래 키(FK) 컬럼으로 저장
    // LAZY: 팀원을 조회할 때 팀 정보까지 바로 가져오지 않고, 실제로 team을 쓸 때 조회
    //       (필요 없는 JOIN을 줄이려는 실무 기본 설정)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

    private Long userId; // 사용자 식별자 (임시 - 인증 대신 사용자를 구분)
    private String name; // 사용자 이름

    // enum을 DB에 저장하는 방식.
    // 기본값(ORDINAL)은 순서 숫자 0, 1로 저장돼서, 향후 enum 순서를 바꾸면 데이터가 꼬임
    // STRING으로 "LEADER", "MEMBER" 글자 그대로 저장
    @Enumerated(EnumType.STRING)
    private TeamRole role;

    private int score;               // 점수
    private LocalDateTime joinedAt;  // 가입일

    // 팀원을 만들 때 쓰는 생성자 (테스트 데이터 넣을 때 사용)
    public TeamMember(Team team, Long userId, String name, TeamRole role, int score, LocalDateTime joinedAt) {
        this.team = team;
        this.userId = userId;
        this.name = name;
        this.role = role;
        this.score = score;
        this.joinedAt = joinedAt;
    }

    /**
     * 이 팀원이 팀장인지 판단
     * "role == LEADER" 비교를 여러 곳에 흩어 쓰지 않고 엔티티 안에 한 번만 둬요.
     */
    public boolean isLeader() {
        return role == TeamRole.LEADER;
    }
}