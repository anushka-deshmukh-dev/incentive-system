package com.example.incentive_system.repository;

import com.example.incentive_system.model.RuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RuleRepository extends JpaRepository<RuleEntity, String> {
    List<RuleEntity> findByRuleType(String ruleType);
}