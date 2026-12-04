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

import com.TradeComplianceApp.domain.ComplianceCheck;
import com.TradeComplianceApp.dto.ComplianceCheckDTO;
import com.TradeComplianceApp.dto.ComplianceCheckSearchDTO;
import com.TradeComplianceApp.dto.ComplianceCheckPageDTO;
import com.TradeComplianceApp.service.ComplianceCheckService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/complianceCheck")
@RestController
public class ComplianceCheckController {

	private final static Logger logger = LoggerFactory.getLogger(ComplianceCheckController.class);

	@Autowired
	ComplianceCheckService complianceCheckService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ComplianceCheck> getAll() {

		List<ComplianceCheck> complianceChecks = complianceCheckService.findAll();
		
		return complianceChecks;	
	}

	@GetMapping(value = "/{complianceCheckId}")
	@ResponseBody
	public ComplianceCheckDTO getComplianceCheck(@PathVariable Integer complianceCheckId) {
		
		return (complianceCheckService.getComplianceCheckDTOById(complianceCheckId));
	}

 	@RequestMapping(value = "/addComplianceCheck", method = RequestMethod.POST)
	public ResponseEntity<?> addComplianceCheck(@RequestBody ComplianceCheckDTO complianceCheckDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceCheckService.addComplianceCheck(complianceCheckDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/complianceChecks")
	public ResponseEntity<ComplianceCheckPageDTO> getComplianceChecks(ComplianceCheckSearchDTO complianceCheckSearchDTO) {
 
		return complianceCheckService.getComplianceChecks(complianceCheckSearchDTO);
	}	

	@RequestMapping(value = "/updateComplianceCheck", method = RequestMethod.POST)
	public ResponseEntity<?> updateComplianceCheck(@RequestBody ComplianceCheckDTO complianceCheckDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceCheckService.updateComplianceCheck(complianceCheckDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
