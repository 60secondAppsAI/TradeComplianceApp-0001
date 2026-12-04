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

import com.TradeComplianceApp.domain.RestrictedInstrument;
import com.TradeComplianceApp.dto.RestrictedInstrumentDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentSearchDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentPageDTO;
import com.TradeComplianceApp.service.RestrictedInstrumentService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/restrictedInstrument")
@RestController
public class RestrictedInstrumentController {

	private final static Logger logger = LoggerFactory.getLogger(RestrictedInstrumentController.class);

	@Autowired
	RestrictedInstrumentService restrictedInstrumentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<RestrictedInstrument> getAll() {

		List<RestrictedInstrument> restrictedInstruments = restrictedInstrumentService.findAll();
		
		return restrictedInstruments;	
	}

	@GetMapping(value = "/{restrictedInstrumentId}")
	@ResponseBody
	public RestrictedInstrumentDTO getRestrictedInstrument(@PathVariable Integer restrictedInstrumentId) {
		
		return (restrictedInstrumentService.getRestrictedInstrumentDTOById(restrictedInstrumentId));
	}

 	@RequestMapping(value = "/addRestrictedInstrument", method = RequestMethod.POST)
	public ResponseEntity<?> addRestrictedInstrument(@RequestBody RestrictedInstrumentDTO restrictedInstrumentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = restrictedInstrumentService.addRestrictedInstrument(restrictedInstrumentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/restrictedInstruments")
	public ResponseEntity<RestrictedInstrumentPageDTO> getRestrictedInstruments(RestrictedInstrumentSearchDTO restrictedInstrumentSearchDTO) {
 
		return restrictedInstrumentService.getRestrictedInstruments(restrictedInstrumentSearchDTO);
	}	

	@RequestMapping(value = "/updateRestrictedInstrument", method = RequestMethod.POST)
	public ResponseEntity<?> updateRestrictedInstrument(@RequestBody RestrictedInstrumentDTO restrictedInstrumentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = restrictedInstrumentService.updateRestrictedInstrument(restrictedInstrumentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
