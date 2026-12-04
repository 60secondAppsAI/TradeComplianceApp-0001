package com.TradeComplianceApp.dao;

import java.util.List;
import java.util.Date;

import com.TradeComplianceApp.dao.GenericDAO;
import com.TradeComplianceApp.domain.ComplianceViolation;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ComplianceViolationDAO extends GenericDAO<ComplianceViolation, Integer> {
  
	List<ComplianceViolation> findAll();
	


}

