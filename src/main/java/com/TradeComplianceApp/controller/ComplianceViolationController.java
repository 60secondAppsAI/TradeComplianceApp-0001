package com.TradeComplianceApp.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.TradeComplianceApp.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.TradeComplianceApp.domain.ComplianceViolation;
import com.TradeComplianceApp.dto.ComplianceViolationDTO;
import com.TradeComplianceApp.dto.ComplianceViolationSearchDTO;
import com.TradeComplianceApp.dto.ComplianceViolationPageDTO;
import com.TradeComplianceApp.service.ComplianceViolationService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/complianceViolation")
@RestController
public class ComplianceViolationController {

	private final static Logger logger = LoggerFactory.getLogger(ComplianceViolationController.class);

	@Autowired
	ComplianceViolationService complianceViolationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ComplianceViolation> getAll() {

		List<ComplianceViolation> complianceViolations = complianceViolationService.findAll();
		
		return complianceViolations;	
	}

	@GetMapping(value = "/{complianceViolationId}")
	@ResponseBody
	public ComplianceViolationDTO getComplianceViolation(@PathVariable Integer complianceViolationId) {
		
		return (complianceViolationService.getComplianceViolationDTOById(complianceViolationId));
	}

 	@RequestMapping(value = "/addComplianceViolation", method = RequestMethod.POST)
	public ResponseEntity<?> addComplianceViolation(@RequestBody ComplianceViolationDTO complianceViolationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceViolationService.addComplianceViolation(complianceViolationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/complianceViolations")
	public ResponseEntity<ComplianceViolationPageDTO> getComplianceViolations(ComplianceViolationSearchDTO complianceViolationSearchDTO) {
 
		return complianceViolationService.getComplianceViolations(complianceViolationSearchDTO);
	}	

	@RequestMapping(value = "/updateComplianceViolation", method = RequestMethod.POST)
	public ResponseEntity<?> updateComplianceViolation(@RequestBody ComplianceViolationDTO complianceViolationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceViolationService.updateComplianceViolation(complianceViolationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
