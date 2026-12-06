package com.fixhub.team_api.domain;

/**
 * 팀 내 역할 정의.
 * 문자열 "LEADER"를 코드 곳곳에 직접 쓰면 오타가 나도 컴파일러가
 * enum: 정해진 두 값만 쓸 수 있음.
 * = Prisma schema의 enum Role { LEADER MEMBER }
 */
public enum TeamRole {
    LEADER, // 팀장
    MEMBER  // 일반 팀원
}
