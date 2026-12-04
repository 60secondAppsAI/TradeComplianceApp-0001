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

import com.TradeComplianceApp.domain.ComplianceRule;
import com.TradeComplianceApp.dto.ComplianceRuleDTO;
import com.TradeComplianceApp.dto.ComplianceRuleSearchDTO;
import com.TradeComplianceApp.dto.ComplianceRulePageDTO;
import com.TradeComplianceApp.service.ComplianceRuleService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/complianceRule")
@RestController
public class ComplianceRuleController {

	private final static Logger logger = LoggerFactory.getLogger(ComplianceRuleController.class);

	@Autowired
	ComplianceRuleService complianceRuleService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ComplianceRule> getAll() {

		List<ComplianceRule> complianceRules = complianceRuleService.findAll();
		
		return complianceRules;	
	}

	@GetMapping(value = "/{complianceRuleId}")
	@ResponseBody
	public ComplianceRuleDTO getComplianceRule(@PathVariable Integer complianceRuleId) {
		
		return (complianceRuleService.getComplianceRuleDTOById(complianceRuleId));
	}

 	@RequestMapping(value = "/addComplianceRule", method = RequestMethod.POST)
	public ResponseEntity<?> addComplianceRule(@RequestBody ComplianceRuleDTO complianceRuleDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceRuleService.addComplianceRule(complianceRuleDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/complianceRules")
	public ResponseEntity<ComplianceRulePageDTO> getComplianceRules(ComplianceRuleSearchDTO complianceRuleSearchDTO) {
 
		return complianceRuleService.getComplianceRules(complianceRuleSearchDTO);
	}	

	@RequestMapping(value = "/updateComplianceRule", method = RequestMethod.POST)
	public ResponseEntity<?> updateComplianceRule(@RequestBody ComplianceRuleDTO complianceRuleDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = complianceRuleService.updateComplianceRule(complianceRuleDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
