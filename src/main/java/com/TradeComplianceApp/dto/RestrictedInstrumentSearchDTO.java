package com.TradeComplianceApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RestrictedInstrumentSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer restrictedInstrumentId;
	
	private Integer instrumentId;
	
	private String restrictionType;
	
	private String reason;
	
	private Date effectiveDate;
	
	private Date expirationDate;
	
}
