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
@Table(name="restricted_instruments")
@Getter @Setter @NoArgsConstructor
public class RestrictedInstrument {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="restricted_instrument_id")
	private Integer restrictedInstrumentId;
    
  	@Column(name="instrument_id")
	private Integer instrumentId;
    
  	@Column(name="restriction_type")
	private String restrictionType;
    
  	@Column(name="reason")
	private String reason;
    
  	@Column(name="effective_date")
	private Date effectiveDate;
    
  	@Column(name="expiration_date")
	private Date expirationDate;
    

}
