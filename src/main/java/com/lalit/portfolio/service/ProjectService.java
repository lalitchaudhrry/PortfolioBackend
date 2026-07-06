package com.lalit.portfolio.service;

import com.lalit.portfolio.entity.Project;
import com.lalit.portfolio.dto.ProjectDetailDTO;
import com.lalit.portfolio.dto.ProjectSummaryDTO;
import com.lalit.portfolio.exception.ResourceNotFoundException;
import com.lalit.portfolio.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public List<ProjectSummaryDTO> getAllProjects() {
        return projectRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(ProjectSummaryDTO::from)
                .toList();
    }

    public List<ProjectSummaryDTO> getFeaturedProjects() {
        return projectRepository.findByFeaturedTrueOrderByDisplayOrderAsc()
                .stream()
                .map(ProjectSummaryDTO::from)
                .toList();
    }

    public ProjectDetailDTO getProjectBySlug(String slug) {
        Project project = projectRepository.findBySlug(slug)
                .orElseThrow(() -> ResourceNotFoundException.forSlug(slug));
        return ProjectDetailDTO.from(project);
    }
}