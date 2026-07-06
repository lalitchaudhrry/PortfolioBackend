package com.lalit.portfolio.dto;

import com.lalit.portfolio.entity.Project;

import java.util.List;

public record ProjectDetailDTO(
        Long id,
        String title,
        String slug,
        String shortDescription,
        String problem,
        String role,
        String solution,
        String outcome,
        List<String> techStack,
        String githubUrl,
        String liveUrl,
        List<String> imageUrls,
        String thumbnailUrl
) {
    public static ProjectDetailDTO from(Project project) {
        return new ProjectDetailDTO(
                project.getId(),
                project.getTitle(),
                project.getSlug(),
                project.getShortDescription(),
                project.getProblem(),
                project.getRole(),
                project.getSolution(),
                project.getOutcome(),
                project.getTechStack(),
                project.getGithubUrl(),
                project.getLiveUrl(),
                project.getImageUrls(),
                project.getThumbnailUrl()
        );
    }
}