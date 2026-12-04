package com.TradeComplianceApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseComplianceRuleDTO {

	private Integer ownerId;

	private Integer complianceRuleId;

	private Integer complianceRuleStatus;
	
	private Integer nextOrPrevious;
}

