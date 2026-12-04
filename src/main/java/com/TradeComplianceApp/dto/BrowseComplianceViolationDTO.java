package com.TradeComplianceApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseComplianceViolationDTO {

	private Integer ownerId;

	private Integer complianceViolationId;

	private Integer complianceViolationStatus;
	
	private Integer nextOrPrevious;
}

