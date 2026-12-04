package com.TradeComplianceApp.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.TradeComplianceApp.dao.GenericDAO;
import com.TradeComplianceApp.service.GenericService;
import com.TradeComplianceApp.service.impl.GenericServiceImpl;
import com.TradeComplianceApp.dao.ComplianceRuleDAO;
import com.TradeComplianceApp.domain.ComplianceRule;
import com.TradeComplianceApp.dto.ComplianceRuleDTO;
import com.TradeComplianceApp.dto.ComplianceRuleSearchDTO;
import com.TradeComplianceApp.dto.ComplianceRulePageDTO;
import com.TradeComplianceApp.dto.ComplianceRuleConvertCriteriaDTO;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import com.TradeComplianceApp.service.ComplianceRuleService;
import com.TradeComplianceApp.util.ControllerUtils;


@Service
public class ComplianceRuleServiceImpl extends GenericServiceImpl<ComplianceRule, Integer> implements ComplianceRuleService {

    private final static Logger logger = LoggerFactory.getLogger(ComplianceRuleServiceImpl.class);

	@Autowired
	ComplianceRuleDAO complianceRuleDao;

	

	@Override
	public GenericDAO<ComplianceRule, Integer> getDAO() {
		return (GenericDAO<ComplianceRule, Integer>) complianceRuleDao;
	}
	
	public List<ComplianceRule> findAll () {
		List<ComplianceRule> complianceRules = complianceRuleDao.findAll();
		
		return complianceRules;	
		
	}

	public ResultDTO addComplianceRule(ComplianceRuleDTO complianceRuleDTO, RequestDTO requestDTO) {

		ComplianceRule complianceRule = new ComplianceRule();

		complianceRule.setComplianceRuleId(complianceRuleDTO.getComplianceRuleId());

		complianceRule.setName(complianceRuleDTO.getName());

		complianceRule.setDescription(complianceRuleDTO.getDescription());

		complianceRule.setRuleType(complianceRuleDTO.getRuleType());

		complianceRule.setActive(complianceRuleDTO.getActive());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		complianceRule = complianceRuleDao.save(complianceRule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ComplianceRule> getAllComplianceRules(Pageable pageable) {
		return complianceRuleDao.findAll(pageable);
	}

	public Page<ComplianceRule> getAllComplianceRules(Specification<ComplianceRule> spec, Pageable pageable) {
		return complianceRuleDao.findAll(spec, pageable);
	}

	public ResponseEntity<ComplianceRulePageDTO> getComplianceRules(ComplianceRuleSearchDTO complianceRuleSearchDTO) {
	
			Integer complianceRuleId = complianceRuleSearchDTO.getComplianceRuleId(); 
 			String name = complianceRuleSearchDTO.getName(); 
 			String description = complianceRuleSearchDTO.getDescription(); 
 			String ruleType = complianceRuleSearchDTO.getRuleType(); 
  			String sortBy = complianceRuleSearchDTO.getSortBy();
			String sortOrder = complianceRuleSearchDTO.getSortOrder();
			String searchQuery = complianceRuleSearchDTO.getSearchQuery();
			Integer page = complianceRuleSearchDTO.getPage();
			Integer size = complianceRuleSearchDTO.getSize();

	        Specification<ComplianceRule> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, complianceRuleId, "complianceRuleId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			spec = ControllerUtils.andIfNecessary(spec, ruleType, "ruleType"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("ruleType")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<ComplianceRule> complianceRules = this.getAllComplianceRules(spec, pageable);
		
		//System.out.println(String.valueOf(complianceRules.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(complianceRules.getTotalPages()));
		
		List<ComplianceRule> complianceRulesList = complianceRules.getContent();
		
		ComplianceRuleConvertCriteriaDTO convertCriteria = new ComplianceRuleConvertCriteriaDTO();
		List<ComplianceRuleDTO> complianceRuleDTOs = this.convertComplianceRulesToComplianceRuleDTOs(complianceRulesList,convertCriteria);
		
		ComplianceRulePageDTO complianceRulePageDTO = new ComplianceRulePageDTO();
		complianceRulePageDTO.setComplianceRules(complianceRuleDTOs);
		complianceRulePageDTO.setTotalElements(complianceRules.getTotalElements());
		return ResponseEntity.ok(complianceRulePageDTO);
	}

	public List<ComplianceRuleDTO> convertComplianceRulesToComplianceRuleDTOs(List<ComplianceRule> complianceRules, ComplianceRuleConvertCriteriaDTO convertCriteria) {
		
		List<ComplianceRuleDTO> complianceRuleDTOs = new ArrayList<ComplianceRuleDTO>();
		
		for (ComplianceRule complianceRule : complianceRules) {
			complianceRuleDTOs.add(convertComplianceRuleToComplianceRuleDTO(complianceRule,convertCriteria));
		}
		
		return complianceRuleDTOs;

	}
	
	public ComplianceRuleDTO convertComplianceRuleToComplianceRuleDTO(ComplianceRule complianceRule, ComplianceRuleConvertCriteriaDTO convertCriteria) {
		
		ComplianceRuleDTO complianceRuleDTO = new ComplianceRuleDTO();

		complianceRuleDTO.setComplianceRuleId(complianceRule.getComplianceRuleId());

		complianceRuleDTO.setName(complianceRule.getName());

		complianceRuleDTO.setDescription(complianceRule.getDescription());

		complianceRuleDTO.setRuleType(complianceRule.getRuleType());

		complianceRuleDTO.setActive(complianceRule.getActive());
		
		return complianceRuleDTO;
	}

	public ResultDTO updateComplianceRule(ComplianceRuleDTO complianceRuleDTO, RequestDTO requestDTO) {
		
		ComplianceRule complianceRule = complianceRuleDao.getById(complianceRuleDTO.getComplianceRuleId());
		
		complianceRule.setComplianceRuleId(ControllerUtils.setValue(complianceRule.getComplianceRuleId(), complianceRuleDTO.getComplianceRuleId()));
		
		complianceRule.setName(ControllerUtils.setValue(complianceRule.getName(), complianceRuleDTO.getName()));
		
		complianceRule.setDescription(ControllerUtils.setValue(complianceRule.getDescription(), complianceRuleDTO.getDescription()));
		
		complianceRule.setRuleType(ControllerUtils.setValue(complianceRule.getRuleType(), complianceRuleDTO.getRuleType()));
		
		complianceRule.setActive(ControllerUtils.setValue(complianceRule.getActive(), complianceRuleDTO.getActive()));

        complianceRule = complianceRuleDao.save(complianceRule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ComplianceRuleDTO getComplianceRuleDTOById(Integer complianceRuleId) {
	
		ComplianceRule complianceRule = complianceRuleDao.getById(complianceRuleId);
		
		ComplianceRuleConvertCriteriaDTO convertCriteria = new ComplianceRuleConvertCriteriaDTO();
		return(this.convertComplianceRuleToComplianceRuleDTO(complianceRule,convertCriteria));
	}

}
