package com.lalit.portfolio.service;

import com.lalit.portfolio.dto.SkillDTO;
import com.lalit.portfolio.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;

    public List<SkillDTO> getAllSkills() {
        return skillRepository.findAllByOrderByDisplayOrderAsc()
                .stream()
                .map(SkillDTO::from)
                .toList();
    }

    public List<SkillDTO> getSkillsByCategory(String category) {
        return skillRepository.findByCategoryOrderByDisplayOrderAsc(category)
                .stream()
                .map(SkillDTO::from)
                .toList();
    }

    public Map<String, List<SkillDTO>> getSkillsGroupedByCategory() {
        return getAllSkills().stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        SkillDTO::category,
                        LinkedHashMap::new,
                        java.util.stream.Collectors.toList()
                ));
    }
}