package com.fixhub.team_api;

import com.fixhub.team_api.domain.Team;
import com.fixhub.team_api.domain.TeamMember;
import com.fixhub.team_api.domain.TeamRole;
import com.fixhub.team_api.repository.TeamMemberRepository;
import com.fixhub.team_api.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 테스트 데이터 초기화.
 *
 * H2 메모리 DB는 서버를 끄면 데이터가 다 사라짐
 * 서버가 켜질 때마다 테스트 데이터를 생성
 *
 * @Component: 이 클래스를 Spring Bean으로 등록
 * CommandLineRunner: 서버 준비가 끝난 직후 run()을 한 번 자동으로 실행해 주는 인터페이스
 */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final TeamRepository teamRepository;
    private final TeamMemberRepository teamMemberRepository;

    @Override
    public void run(String... args) {
        // 팀 하나를 저장. save()는 DB가 정한 id가 채워진 객체를 돌려줌 → 이 팀이 id = 1
        Team team = teamRepository.save(new Team("FixHub"));

        // 가입일 계산의 기준 시각 (2026-04-01 09:00)
        LocalDateTime base = LocalDateTime.of(2026, 4, 1, 9, 0);

        // 정렬 규칙을 확인하려고 동점자를 일부러 넣음!
        //  - 정애리 vs 김민수: 점수 120으로 같음 → 이름순이라 "김민수"가 먼저
        //  - 박지훈 두 명: 점수 90, 이름도 같음 → 가입일순이라 4/3에 가입한 userId 4가 먼저
        // 기대 순서: 김민수 → 정애리 → 박지훈(4) → 박지훈(3) → 이서연
        teamMemberRepository.saveAll(List.of(
                new TeamMember(team, 1L, "정애리", TeamRole.LEADER, 120, base),              // 팀장
                new TeamMember(team, 2L, "김민수", TeamRole.MEMBER, 120, base.plusDays(1)),  // 4/2 가입
                new TeamMember(team, 3L, "박지훈", TeamRole.MEMBER, 90, base.plusDays(3)),   // 4/4 가입
                new TeamMember(team, 4L, "박지훈", TeamRole.MEMBER, 90, base.plusDays(2)),   // 4/3 가입
                new TeamMember(team, 5L, "이서연", TeamRole.MEMBER, 70, base.plusDays(1))    // 4/2 가입
        ));
    }
}