package com.TradeComplianceApp.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ComplianceViolationPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<ComplianceViolationDTO> complianceViolations;
}





