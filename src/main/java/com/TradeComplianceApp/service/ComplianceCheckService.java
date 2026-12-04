package com.TradeComplianceApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.TradeComplianceApp.domain.ComplianceCheck;
import com.TradeComplianceApp.dto.ComplianceCheckDTO;
import com.TradeComplianceApp.dto.ComplianceCheckSearchDTO;
import com.TradeComplianceApp.dto.ComplianceCheckPageDTO;
import com.TradeComplianceApp.dto.ComplianceCheckConvertCriteriaDTO;
import com.TradeComplianceApp.service.GenericService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ComplianceCheckService extends GenericService<ComplianceCheck, Integer> {

	List<ComplianceCheck> findAll();

	ResultDTO addComplianceCheck(ComplianceCheckDTO complianceCheckDTO, RequestDTO requestDTO);

	ResultDTO updateComplianceCheck(ComplianceCheckDTO complianceCheckDTO, RequestDTO requestDTO);

    Page<ComplianceCheck> getAllComplianceChecks(Pageable pageable);

    Page<ComplianceCheck> getAllComplianceChecks(Specification<ComplianceCheck> spec, Pageable pageable);

	ResponseEntity<ComplianceCheckPageDTO> getComplianceChecks(ComplianceCheckSearchDTO complianceCheckSearchDTO);
	
	List<ComplianceCheckDTO> convertComplianceChecksToComplianceCheckDTOs(List<ComplianceCheck> complianceChecks, ComplianceCheckConvertCriteriaDTO convertCriteria);

	ComplianceCheckDTO getComplianceCheckDTOById(Integer complianceCheckId);



	
}
