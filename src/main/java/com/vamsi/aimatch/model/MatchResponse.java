package com.vamsi.aimatch.model;

import java.util.List;

public record MatchResponse(int matchScore, List<String> matchedSkills, List<String> missingSkills,
                            List<String> interviewQuestions) {
}
