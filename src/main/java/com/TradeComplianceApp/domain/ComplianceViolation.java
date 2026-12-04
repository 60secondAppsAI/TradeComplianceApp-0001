package com.TradeComplianceApp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="compliance_violations")
@Getter @Setter @NoArgsConstructor
public class ComplianceViolation {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="compliance_violation_id")
	private Integer complianceViolationId;
    
  	@Column(name="compliance_check_id")
	private Integer complianceCheckId;
    
  	@Column(name="severity")
	private String severity;
    
  	@Column(name="description")
	private String description;
    
  	@Column(name="status")
	private String status;
    

}
