package com.TradeComplianceApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class ComplianceCheckDTO {

	private Integer complianceCheckId;

	private Integer complianceRuleId;

	private Integer orderId;

	private Integer portfolioId;

	private String result;

	private Date checkedAt;






}
