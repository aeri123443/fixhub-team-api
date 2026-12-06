package com.fixhub.team_api.web;

import com.fixhub.team_api.service.TeamMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 팀원 API 컨트롤러.
 *
 * @RestController: 메서드가 반환한 객체를 JSON으로 바꿔서 응답 본문에 담음
 * @RequestMapping("/teams"): 이 컨트롤러의 모든 API 주소 앞에 /teams를 붙임
 */
@RestController
@RequestMapping("/teams")
@RequiredArgsConstructor // Service를 생성자 주입으로 받음
public class TeamMemberController {

    private final TeamMemberService teamMemberService;

    /**
     * GET /teams/{teamId}/members
     * 팀원 목록을 랭킹 순서(점수 → 이름 → 가입일)로 반환
     *
     * @GetMapping: GET 요청과 이 메서드를 연결
     * @PathVariable: URL의 {teamId} 자리 값을 꺼냄 (Long 타입으로)
     *                숫자가 아닌 값(/teams/abc/members)이 오면 Spring이 자동으로 400을 반환
     *
     * 컨트롤러는 "요청 받기 -> 서비스 호출 -> 결과 반환"만 하고, 판단 로직은 서비스에
     */
    @GetMapping("/{teamId}/members")
    public List<TeamMemberResponse> getMembers(@PathVariable Long teamId) {
        return teamMemberService.getMembers(teamId);
    }
}
