package com.TradeComplianceApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ComplianceCheckSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer complianceCheckId;
	
	private Integer complianceRuleId;
	
	private Integer orderId;
	
	private Integer portfolioId;
	
	private String result;
	
	private Date checkedAt;
	
}
