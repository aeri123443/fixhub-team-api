package com.fixhub.team_api.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 팀 엔티티
 * @Entity 붙이면 JPA가 이 클래스를 DB 테이블(team)과 연결
 * 서버가 뜰 때 Hibernate가 이 클래스를 보고 테이블도 자동으로 만들어준다. (H2 개발 환경 기본 동작)
 */
@Entity
@Getter // Lombok: 모든 필드의 getter(getId(), getName())를 자동 생성
// Lombok: 파라미터 없는 기본 생성자를 생성
// JPA는 DB에서 꺼낸 데이터로 객체를 만들 때 기본 생성자가 필요
// PROTECTED로 막아서, 개발자가 실수로 new Team()으로 빈 객체를 만들지 못하게 함.
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Team {

    @Id // 기본 키(PK)
    // PK 값을 DB의 auto increment에 맡김 (Prisma의 @default(autoincrement()))
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // 팀 이름 → name 컬럼

    // 실제로 팀을 만들 때 쓰는 생성자. id는 DB가 정하므로 따로 받지 않아도 됨.
    public Team(String name) {
        this.name = name;
    }
}
