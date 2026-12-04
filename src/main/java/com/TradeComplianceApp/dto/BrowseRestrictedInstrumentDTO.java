package com.TradeComplianceApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseRestrictedInstrumentDTO {

	private Integer ownerId;

	private Integer restrictedInstrumentId;

	private Integer restrictedInstrumentStatus;
	
	private Integer nextOrPrevious;
}

