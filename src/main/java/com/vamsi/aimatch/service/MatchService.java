package com.vamsi.aimatch.service;

import com.vamsi.aimatch.model.MatchRequest;
import com.vamsi.aimatch.model.MatchResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {

    private static final List<String> SKILLS = List.of(
            "java", "spring boot", "react", "angular", "kafka", "sql",
            "postgresql", "mysql", "mongodb", "aws", "gcp", "docker",
            "kubernetes", "rest", "microservices", "typescript", "node.js",
            "redis", "hibernate", "jpa");

    public MatchResponse match(MatchRequest request) {
        String resume = request.resumeText() == null ? "" : request.resumeText().toLowerCase();
        String jobDescription = request.jobDescription() == null ? "" : request.jobDescription().toLowerCase();

        List<String> requiredSkills = SKILLS.stream()
                .filter(jobDescription::contains)
                .toList();
        List<String> matchedSkills = requiredSkills.stream()
                .filter(resume::contains)
                .toList();
        List<String> missingSkills = requiredSkills.stream()
                .filter(skill -> !resume.contains(skill))
                .toList();

        int matchScore = requiredSkills.isEmpty()
                ? 0
                : (int) Math.round(matchedSkills.size() * 100.0 / requiredSkills.size());

        List<String> interviewQuestions = missingSkills.stream()
                .map(skill -> "How have you used " + skill + " in a recent project?")
                .toList();

        return new MatchResponse(matchScore, matchedSkills, missingSkills, interviewQuestions);
    }
}
