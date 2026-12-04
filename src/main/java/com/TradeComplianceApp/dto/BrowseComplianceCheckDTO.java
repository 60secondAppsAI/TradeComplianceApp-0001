package com.TradeComplianceApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseComplianceCheckDTO {

	private Integer ownerId;

	private Integer complianceCheckId;

	private Integer complianceCheckStatus;
	
	private Integer nextOrPrevious;
}

