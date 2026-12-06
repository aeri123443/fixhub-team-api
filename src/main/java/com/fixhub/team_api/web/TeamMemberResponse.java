package com.fixhub.team_api.web;

import com.fixhub.team_api.domain.TeamMember;
import com.fixhub.team_api.domain.TeamRole;

import java.time.LocalDateTime;

/**
 * 팀원 응답 DTO.
 *
 * 엔티티(TeamMember)를 그대로 반환하지 않는 이유
 *  - 엔티티에는 내부 id, team 연관관계처럼 밖에 보여줄 필요 없는 값이 존재
 *  - 엔티티 구조가 바뀌면 API 응답 모양까지 같이 바뀌어서 프론트가 깨질 수 있음
 *  - LAZY로 설정한 team을 JSON으로 바꾸다가 에러가 나기도 함
 *  → 응답에 필요한 값만 골라 담는 전용 객체를 따로 둠
 *
 * record: Java 16부터 생긴 문법. 값만 담는 불변 객체를 한 줄로 만들어줌
 *         생성자, getter, equals/toString 자동 생성 (TypeScript의 readonly 타입과 비슷)
 */
public record TeamMemberResponse(Long userId, String name, TeamRole role, int score, LocalDateTime joinedAt) {

    /**
     * 엔티티 → DTO 변환 메서드
     */
    public static TeamMemberResponse from(TeamMember m) {
        return new TeamMemberResponse(m.getUserId(), m.getName(), m.getRole(), m.getScore(), m.getJoinedAt());
    }
}
