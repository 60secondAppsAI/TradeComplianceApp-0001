package com.TradeComplianceApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.TradeComplianceApp.domain.ComplianceViolation;
import com.TradeComplianceApp.dto.ComplianceViolationDTO;
import com.TradeComplianceApp.dto.ComplianceViolationSearchDTO;
import com.TradeComplianceApp.dto.ComplianceViolationPageDTO;
import com.TradeComplianceApp.dto.ComplianceViolationConvertCriteriaDTO;
import com.TradeComplianceApp.service.GenericService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ComplianceViolationService extends GenericService<ComplianceViolation, Integer> {

	List<ComplianceViolation> findAll();

	ResultDTO addComplianceViolation(ComplianceViolationDTO complianceViolationDTO, RequestDTO requestDTO);

	ResultDTO updateComplianceViolation(ComplianceViolationDTO complianceViolationDTO, RequestDTO requestDTO);

    Page<ComplianceViolation> getAllComplianceViolations(Pageable pageable);

    Page<ComplianceViolation> getAllComplianceViolations(Specification<ComplianceViolation> spec, Pageable pageable);

	ResponseEntity<ComplianceViolationPageDTO> getComplianceViolations(ComplianceViolationSearchDTO complianceViolationSearchDTO);
	
	List<ComplianceViolationDTO> convertComplianceViolationsToComplianceViolationDTOs(List<ComplianceViolation> complianceViolations, ComplianceViolationConvertCriteriaDTO convertCriteria);

	ComplianceViolationDTO getComplianceViolationDTOById(Integer complianceViolationId);



	
}
