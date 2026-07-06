package com.lalit.portfolio.dto;

import com.lalit.portfolio.entity.Skill;

public record SkillDTO(
        Long id,
        String name,
        String category,
        int proficiency,
        String iconUrl
) {
    public static SkillDTO from(Skill skill) {
        return new SkillDTO(
                skill.getId(),
                skill.getName(),
                skill.getCategory(),
                skill.getProficiency(),
                skill.getIconUrl()
        );
    }
}