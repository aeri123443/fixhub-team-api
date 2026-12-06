package com.fixhub.team_api.repository;

import com.fixhub.team_api.domain.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {

    /**
     * [쿼리 메서드] 메서드 이름을 규칙대로 지으면 Spring Data JPA가 SQL을 생성
     *
     * findBy TeamId                      → WHERE team_id = ?
     * OrderBy ScoreDesc                   → ORDER BY score DESC       (1순위: 점수 높은 순)
     *         NameAsc                     →          , name ASC       (2순위: 점수 같으면 이름순)
     *         JoinedAtAsc                 →          , joined_at ASC  (3순위: 이름도 같으면 먼저 가입한 순)
     *
     */
    List<TeamMember> findByTeamIdOrderByScoreDescNameAscJoinedAtAsc(Long teamId);

    /**
     * 특정 팀에서 특정 사용자의 팀원 정보를 찾음
     * WHERE team_id = ? AND user_id = ?
     * 결과가 없을 수도 있어서 null 대신 Optional로 감싸서 돌려줌.
     */
    Optional<TeamMember> findByTeamIdAndUserId(Long teamId, Long userId);
}
