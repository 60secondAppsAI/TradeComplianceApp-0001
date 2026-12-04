package com.TradeComplianceApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ComplianceViolationDTO {

	private Integer complianceViolationId;

	private Integer complianceCheckId;

	private String severity;

	private String description;

	private String status;






}
