package com.lalit.portfolio.controller;

import com.lalit.portfolio.dto.SkillDTO;
import com.lalit.portfolio.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
public class SkillController {

    private final SkillService skillService;

    @GetMapping
    public List<SkillDTO> getSkills(@RequestParam(required = false) String category) {
        return category != null
                ? skillService.getSkillsByCategory(category)
                : skillService.getAllSkills();
    }

    @GetMapping("/grouped")
    public Map<String, List<SkillDTO>> getSkillsGrouped() {
        return skillService.getSkillsGroupedByCategory();
    }
}