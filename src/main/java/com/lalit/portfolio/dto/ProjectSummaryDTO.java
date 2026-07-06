package com.lalit.portfolio.dto;

import com.lalit.portfolio.entity.Project;

import java.util.List;

public record ProjectSummaryDTO(
        Long id,
        String title,
        String slug,
        String shortDescription,
        List<String> techStack,
        String thumbnailUrl,
        boolean featured
) {
    public static ProjectSummaryDTO from(Project project) {
        return new ProjectSummaryDTO(
                project.getId(),
                project.getTitle(),
                project.getSlug(),
                project.getShortDescription(),
                project.getTechStack(),
                project.getThumbnailUrl(),
                project.isFeatured()
        );
    }
}