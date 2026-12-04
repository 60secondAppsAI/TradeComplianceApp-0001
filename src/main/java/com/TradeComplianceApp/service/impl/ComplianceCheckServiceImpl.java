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
import com.TradeComplianceApp.dao.ComplianceCheckDAO;
import com.TradeComplianceApp.domain.ComplianceCheck;
import com.TradeComplianceApp.dto.ComplianceCheckDTO;
import com.TradeComplianceApp.dto.ComplianceCheckSearchDTO;
import com.TradeComplianceApp.dto.ComplianceCheckPageDTO;
import com.TradeComplianceApp.dto.ComplianceCheckConvertCriteriaDTO;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import com.TradeComplianceApp.service.ComplianceCheckService;
import com.TradeComplianceApp.util.ControllerUtils;


@Service
public class ComplianceCheckServiceImpl extends GenericServiceImpl<ComplianceCheck, Integer> implements ComplianceCheckService {

    private final static Logger logger = LoggerFactory.getLogger(ComplianceCheckServiceImpl.class);

	@Autowired
	ComplianceCheckDAO complianceCheckDao;

	

	@Override
	public GenericDAO<ComplianceCheck, Integer> getDAO() {
		return (GenericDAO<ComplianceCheck, Integer>) complianceCheckDao;
	}
	
	public List<ComplianceCheck> findAll () {
		List<ComplianceCheck> complianceChecks = complianceCheckDao.findAll();
		
		return complianceChecks;	
		
	}

	public ResultDTO addComplianceCheck(ComplianceCheckDTO complianceCheckDTO, RequestDTO requestDTO) {

		ComplianceCheck complianceCheck = new ComplianceCheck();

		complianceCheck.setComplianceCheckId(complianceCheckDTO.getComplianceCheckId());

		complianceCheck.setComplianceRuleId(complianceCheckDTO.getComplianceRuleId());

		complianceCheck.setOrderId(complianceCheckDTO.getOrderId());

		complianceCheck.setPortfolioId(complianceCheckDTO.getPortfolioId());

		complianceCheck.setResult(complianceCheckDTO.getResult());

		complianceCheck.setCheckedAt(complianceCheckDTO.getCheckedAt());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		complianceCheck = complianceCheckDao.save(complianceCheck);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ComplianceCheck> getAllComplianceChecks(Pageable pageable) {
		return complianceCheckDao.findAll(pageable);
	}

	public Page<ComplianceCheck> getAllComplianceChecks(Specification<ComplianceCheck> spec, Pageable pageable) {
		return complianceCheckDao.findAll(spec, pageable);
	}

	public ResponseEntity<ComplianceCheckPageDTO> getComplianceChecks(ComplianceCheckSearchDTO complianceCheckSearchDTO) {
	
			Integer complianceCheckId = complianceCheckSearchDTO.getComplianceCheckId(); 
 			Integer complianceRuleId = complianceCheckSearchDTO.getComplianceRuleId(); 
 			Integer orderId = complianceCheckSearchDTO.getOrderId(); 
 			Integer portfolioId = complianceCheckSearchDTO.getPortfolioId(); 
 			String result = complianceCheckSearchDTO.getResult(); 
 			Date checkedAt = complianceCheckSearchDTO.getCheckedAt();
 			String sortBy = complianceCheckSearchDTO.getSortBy();
			String sortOrder = complianceCheckSearchDTO.getSortOrder();
			String searchQuery = complianceCheckSearchDTO.getSearchQuery();
			Integer page = complianceCheckSearchDTO.getPage();
			Integer size = complianceCheckSearchDTO.getSize();

	        Specification<ComplianceCheck> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, complianceCheckId, "complianceCheckId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, complianceRuleId, "complianceRuleId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, orderId, "orderId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, portfolioId, "portfolioId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, result, "result"); 
			
			spec = ControllerUtils.andIfNecessary(spec, checkedAt, "checkedAt");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("result")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ComplianceCheck> complianceChecks = this.getAllComplianceChecks(spec, pageable);
		
		//System.out.println(String.valueOf(complianceChecks.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(complianceChecks.getTotalPages()));
		
		List<ComplianceCheck> complianceChecksList = complianceChecks.getContent();
		
		ComplianceCheckConvertCriteriaDTO convertCriteria = new ComplianceCheckConvertCriteriaDTO();
		List<ComplianceCheckDTO> complianceCheckDTOs = this.convertComplianceChecksToComplianceCheckDTOs(complianceChecksList,convertCriteria);
		
		ComplianceCheckPageDTO complianceCheckPageDTO = new ComplianceCheckPageDTO();
		complianceCheckPageDTO.setComplianceChecks(complianceCheckDTOs);
		complianceCheckPageDTO.setTotalElements(complianceChecks.getTotalElements());
		return ResponseEntity.ok(complianceCheckPageDTO);
	}

	public List<ComplianceCheckDTO> convertComplianceChecksToComplianceCheckDTOs(List<ComplianceCheck> complianceChecks, ComplianceCheckConvertCriteriaDTO convertCriteria) {
		
		List<ComplianceCheckDTO> complianceCheckDTOs = new ArrayList<ComplianceCheckDTO>();
		
		for (ComplianceCheck complianceCheck : complianceChecks) {
			complianceCheckDTOs.add(convertComplianceCheckToComplianceCheckDTO(complianceCheck,convertCriteria));
		}
		
		return complianceCheckDTOs;

	}
	
	public ComplianceCheckDTO convertComplianceCheckToComplianceCheckDTO(ComplianceCheck complianceCheck, ComplianceCheckConvertCriteriaDTO convertCriteria) {
		
		ComplianceCheckDTO complianceCheckDTO = new ComplianceCheckDTO();

		complianceCheckDTO.setComplianceCheckId(complianceCheck.getComplianceCheckId());

		complianceCheckDTO.setComplianceRuleId(complianceCheck.getComplianceRuleId());

		complianceCheckDTO.setOrderId(complianceCheck.getOrderId());

		complianceCheckDTO.setPortfolioId(complianceCheck.getPortfolioId());

		complianceCheckDTO.setResult(complianceCheck.getResult());

		complianceCheckDTO.setCheckedAt(complianceCheck.getCheckedAt());
		
		return complianceCheckDTO;
	}

	public ResultDTO updateComplianceCheck(ComplianceCheckDTO complianceCheckDTO, RequestDTO requestDTO) {
		
		ComplianceCheck complianceCheck = complianceCheckDao.getById(complianceCheckDTO.getComplianceCheckId());
		
		complianceCheck.setComplianceCheckId(ControllerUtils.setValue(complianceCheck.getComplianceCheckId(), complianceCheckDTO.getComplianceCheckId()));
		
		complianceCheck.setComplianceRuleId(ControllerUtils.setValue(complianceCheck.getComplianceRuleId(), complianceCheckDTO.getComplianceRuleId()));
		
		complianceCheck.setOrderId(ControllerUtils.setValue(complianceCheck.getOrderId(), complianceCheckDTO.getOrderId()));
		
		complianceCheck.setPortfolioId(ControllerUtils.setValue(complianceCheck.getPortfolioId(), complianceCheckDTO.getPortfolioId()));
		
		complianceCheck.setResult(ControllerUtils.setValue(complianceCheck.getResult(), complianceCheckDTO.getResult()));
		
		complianceCheck.setCheckedAt(ControllerUtils.setValue(complianceCheck.getCheckedAt(), complianceCheckDTO.getCheckedAt()));

        complianceCheck = complianceCheckDao.save(complianceCheck);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ComplianceCheckDTO getComplianceCheckDTOById(Integer complianceCheckId) {
	
		ComplianceCheck complianceCheck = complianceCheckDao.getById(complianceCheckId);
		
		ComplianceCheckConvertCriteriaDTO convertCriteria = new ComplianceCheckConvertCriteriaDTO();
		return(this.convertComplianceCheckToComplianceCheckDTO(complianceCheck,convertCriteria));
	}

}
