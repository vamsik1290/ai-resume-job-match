package com.vamsi.aimatch.controller;

import com.vamsi.aimatch.model.MatchRequest;
import com.vamsi.aimatch.model.MatchResponse;
import com.vamsi.aimatch.service.MatchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @PostMapping("/match")
    public MatchResponse match(@RequestBody MatchRequest request) {
        return matchService.match(request);
    }
}
