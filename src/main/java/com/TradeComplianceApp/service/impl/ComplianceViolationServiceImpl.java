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
import com.TradeComplianceApp.dao.ComplianceViolationDAO;
import com.TradeComplianceApp.domain.ComplianceViolation;
import com.TradeComplianceApp.dto.ComplianceViolationDTO;
import com.TradeComplianceApp.dto.ComplianceViolationSearchDTO;
import com.TradeComplianceApp.dto.ComplianceViolationPageDTO;
import com.TradeComplianceApp.dto.ComplianceViolationConvertCriteriaDTO;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import com.TradeComplianceApp.service.ComplianceViolationService;
import com.TradeComplianceApp.util.ControllerUtils;


@Service
public class ComplianceViolationServiceImpl extends GenericServiceImpl<ComplianceViolation, Integer> implements ComplianceViolationService {

    private final static Logger logger = LoggerFactory.getLogger(ComplianceViolationServiceImpl.class);

	@Autowired
	ComplianceViolationDAO complianceViolationDao;

	

	@Override
	public GenericDAO<ComplianceViolation, Integer> getDAO() {
		return (GenericDAO<ComplianceViolation, Integer>) complianceViolationDao;
	}
	
	public List<ComplianceViolation> findAll () {
		List<ComplianceViolation> complianceViolations = complianceViolationDao.findAll();
		
		return complianceViolations;	
		
	}

	public ResultDTO addComplianceViolation(ComplianceViolationDTO complianceViolationDTO, RequestDTO requestDTO) {

		ComplianceViolation complianceViolation = new ComplianceViolation();

		complianceViolation.setComplianceViolationId(complianceViolationDTO.getComplianceViolationId());

		complianceViolation.setComplianceCheckId(complianceViolationDTO.getComplianceCheckId());

		complianceViolation.setSeverity(complianceViolationDTO.getSeverity());

		complianceViolation.setDescription(complianceViolationDTO.getDescription());

		complianceViolation.setStatus(complianceViolationDTO.getStatus());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		complianceViolation = complianceViolationDao.save(complianceViolation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ComplianceViolation> getAllComplianceViolations(Pageable pageable) {
		return complianceViolationDao.findAll(pageable);
	}

	public Page<ComplianceViolation> getAllComplianceViolations(Specification<ComplianceViolation> spec, Pageable pageable) {
		return complianceViolationDao.findAll(spec, pageable);
	}

	public ResponseEntity<ComplianceViolationPageDTO> getComplianceViolations(ComplianceViolationSearchDTO complianceViolationSearchDTO) {
	
			Integer complianceViolationId = complianceViolationSearchDTO.getComplianceViolationId(); 
 			Integer complianceCheckId = complianceViolationSearchDTO.getComplianceCheckId(); 
 			String severity = complianceViolationSearchDTO.getSeverity(); 
 			String description = complianceViolationSearchDTO.getDescription(); 
 			String status = complianceViolationSearchDTO.getStatus(); 
 			String sortBy = complianceViolationSearchDTO.getSortBy();
			String sortOrder = complianceViolationSearchDTO.getSortOrder();
			String searchQuery = complianceViolationSearchDTO.getSearchQuery();
			Integer page = complianceViolationSearchDTO.getPage();
			Integer size = complianceViolationSearchDTO.getSize();

	        Specification<ComplianceViolation> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, complianceViolationId, "complianceViolationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, complianceCheckId, "complianceCheckId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, severity, "severity"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("severity")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ComplianceViolation> complianceViolations = this.getAllComplianceViolations(spec, pageable);
		
		//System.out.println(String.valueOf(complianceViolations.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(complianceViolations.getTotalPages()));
		
		List<ComplianceViolation> complianceViolationsList = complianceViolations.getContent();
		
		ComplianceViolationConvertCriteriaDTO convertCriteria = new ComplianceViolationConvertCriteriaDTO();
		List<ComplianceViolationDTO> complianceViolationDTOs = this.convertComplianceViolationsToComplianceViolationDTOs(complianceViolationsList,convertCriteria);
		
		ComplianceViolationPageDTO complianceViolationPageDTO = new ComplianceViolationPageDTO();
		complianceViolationPageDTO.setComplianceViolations(complianceViolationDTOs);
		complianceViolationPageDTO.setTotalElements(complianceViolations.getTotalElements());
		return ResponseEntity.ok(complianceViolationPageDTO);
	}

	public List<ComplianceViolationDTO> convertComplianceViolationsToComplianceViolationDTOs(List<ComplianceViolation> complianceViolations, ComplianceViolationConvertCriteriaDTO convertCriteria) {
		
		List<ComplianceViolationDTO> complianceViolationDTOs = new ArrayList<ComplianceViolationDTO>();
		
		for (ComplianceViolation complianceViolation : complianceViolations) {
			complianceViolationDTOs.add(convertComplianceViolationToComplianceViolationDTO(complianceViolation,convertCriteria));
		}
		
		return complianceViolationDTOs;

	}
	
	public ComplianceViolationDTO convertComplianceViolationToComplianceViolationDTO(ComplianceViolation complianceViolation, ComplianceViolationConvertCriteriaDTO convertCriteria) {
		
		ComplianceViolationDTO complianceViolationDTO = new ComplianceViolationDTO();

		complianceViolationDTO.setComplianceViolationId(complianceViolation.getComplianceViolationId());

		complianceViolationDTO.setComplianceCheckId(complianceViolation.getComplianceCheckId());

		complianceViolationDTO.setSeverity(complianceViolation.getSeverity());

		complianceViolationDTO.setDescription(complianceViolation.getDescription());

		complianceViolationDTO.setStatus(complianceViolation.getStatus());
		
		return complianceViolationDTO;
	}

	public ResultDTO updateComplianceViolation(ComplianceViolationDTO complianceViolationDTO, RequestDTO requestDTO) {
		
		ComplianceViolation complianceViolation = complianceViolationDao.getById(complianceViolationDTO.getComplianceViolationId());
		
		complianceViolation.setComplianceViolationId(ControllerUtils.setValue(complianceViolation.getComplianceViolationId(), complianceViolationDTO.getComplianceViolationId()));
		
		complianceViolation.setComplianceCheckId(ControllerUtils.setValue(complianceViolation.getComplianceCheckId(), complianceViolationDTO.getComplianceCheckId()));
		
		complianceViolation.setSeverity(ControllerUtils.setValue(complianceViolation.getSeverity(), complianceViolationDTO.getSeverity()));
		
		complianceViolation.setDescription(ControllerUtils.setValue(complianceViolation.getDescription(), complianceViolationDTO.getDescription()));
		
		complianceViolation.setStatus(ControllerUtils.setValue(complianceViolation.getStatus(), complianceViolationDTO.getStatus()));

        complianceViolation = complianceViolationDao.save(complianceViolation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ComplianceViolationDTO getComplianceViolationDTOById(Integer complianceViolationId) {
	
		ComplianceViolation complianceViolation = complianceViolationDao.getById(complianceViolationId);
		
		ComplianceViolationConvertCriteriaDTO convertCriteria = new ComplianceViolationConvertCriteriaDTO();
		return(this.convertComplianceViolationToComplianceViolationDTO(complianceViolation,convertCriteria));
	}

}
