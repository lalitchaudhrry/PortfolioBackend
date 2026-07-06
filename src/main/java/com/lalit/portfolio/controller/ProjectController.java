package com.lalit.portfolio.controller;

import com.lalit.portfolio.dto.ProjectDetailDTO;
import com.lalit.portfolio.dto.ProjectSummaryDTO;
import com.lalit.portfolio.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public List<ProjectSummaryDTO> getProjects(
            @RequestParam(required = false, defaultValue = "false") boolean featuredOnly) {
        return featuredOnly
                ? projectService.getFeaturedProjects()
                : projectService.getAllProjects();
    }

    @GetMapping("/{slug}")
    public ProjectDetailDTO getProjectBySlug(@PathVariable String slug) {
        return projectService.getProjectBySlug(slug);
    }
}