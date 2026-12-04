package com.TradeComplianceApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class RestrictedInstrumentDTO {

	private Integer restrictedInstrumentId;

	private Integer instrumentId;

	private String restrictionType;

	private String reason;

	private Date effectiveDate;

	private Date expirationDate;






}
