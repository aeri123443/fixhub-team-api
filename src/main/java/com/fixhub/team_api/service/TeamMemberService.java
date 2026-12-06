package com.fixhub.team_api.service;

import com.fixhub.team_api.repository.TeamMemberRepository;
import com.fixhub.team_api.repository.TeamRepository;
import com.fixhub.team_api.web.TeamMemberResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * 팀원 관련 비즈니스 로직.
 *
 * @Service: 해당 클래스를 Spring Bean으로 등록 (NestJS의 @Injectable())
 *           Spring이 객체를 하나 만들어 두고, 필요한 곳(Controller)에 넣음
 */
@Service
// Lombok: final 필드 두 개를 받는 생성자를 자동 생성
// 생성자가 하나뿐이면 Spring이 알아서 그 생성자로 Repository를 넣음. -> 생성자 주입(DI)
@RequiredArgsConstructor
// 이 클래스의 모든 메서드를 트랜잭션 안에서 실행
// readOnly = true: 조회 전용. 변경 감지 같은 불필요한 작업을 생략해 성능을 아낌
// (쓰기 메서드를 만들 때는 그 메서드에만 @Transactional을 따로 붙임)
@Transactional(readOnly = true)
public class TeamMemberService {

    private final TeamRepository teamRepository;
    private final TeamMemberRepository teamMemberRepository;

    /**
     * 팀원 목록을 랭킹 순서로 조회.
     */
    public List<TeamMemberResponse> getMembers(Long teamId) {
        // 1) 팀이 존재하는지 먼저 확인
        //    없는 팀이면 404
        if (!teamRepository.existsById(teamId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "팀을 찾을 수 없습니다.");
        }

        // 2) 정렬된 팀원 목록을 가져와서 엔티티 → 응답 DTO로 변환
        return teamMemberRepository.findByTeamIdOrderByScoreDescNameAscJoinedAtAsc(teamId)
                .stream()                       // 리스트를 하나씩 흘려보내는 스트림으로 바꾸고 (JS의 배열 메서드 체인과 비슷)
                .map(TeamMemberResponse::from)  // 각 TeamMember를 TeamMemberResponse로 변환 (JS의 .map(m => from(m)))
                .toList();                      // 다시 리스트로 모음
    }
}