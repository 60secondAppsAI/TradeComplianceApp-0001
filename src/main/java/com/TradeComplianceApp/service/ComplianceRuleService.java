package com.TradeComplianceApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.TradeComplianceApp.domain.ComplianceRule;
import com.TradeComplianceApp.dto.ComplianceRuleDTO;
import com.TradeComplianceApp.dto.ComplianceRuleSearchDTO;
import com.TradeComplianceApp.dto.ComplianceRulePageDTO;
import com.TradeComplianceApp.dto.ComplianceRuleConvertCriteriaDTO;
import com.TradeComplianceApp.service.GenericService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ComplianceRuleService extends GenericService<ComplianceRule, Integer> {

	List<ComplianceRule> findAll();

	ResultDTO addComplianceRule(ComplianceRuleDTO complianceRuleDTO, RequestDTO requestDTO);

	ResultDTO updateComplianceRule(ComplianceRuleDTO complianceRuleDTO, RequestDTO requestDTO);

    Page<ComplianceRule> getAllComplianceRules(Pageable pageable);

    Page<ComplianceRule> getAllComplianceRules(Specification<ComplianceRule> spec, Pageable pageable);

	ResponseEntity<ComplianceRulePageDTO> getComplianceRules(ComplianceRuleSearchDTO complianceRuleSearchDTO);
	
	List<ComplianceRuleDTO> convertComplianceRulesToComplianceRuleDTOs(List<ComplianceRule> complianceRules, ComplianceRuleConvertCriteriaDTO convertCriteria);

	ComplianceRuleDTO getComplianceRuleDTOById(Integer complianceRuleId);



	
}
