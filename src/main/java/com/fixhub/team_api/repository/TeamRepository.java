package com.fixhub.team_api.repository;

import com.fixhub.team_api.domain.Team;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * JpaRepository<엔티티 타입, PK 타입>을 상속하기만 하면
 * save(), findById(), existsById(), findAll(), delete() 같은 기본 메서드가 자동으로 생김
 * 직접 구현 클래스를 만들지 않아도 Spring Data JPA가 실행 시점에 구현체를 만들어 Bean으로 등록
 * (Prisma의 prisma.team.findUnique(), create() 같은 것들이 자동으로 생기는 것과 유사)
 */
public interface TeamRepository extends JpaRepository<Team, Long> {
}