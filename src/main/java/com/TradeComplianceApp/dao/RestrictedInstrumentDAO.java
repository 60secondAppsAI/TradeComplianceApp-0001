package com.TradeComplianceApp.dao;

import java.util.List;
import java.util.Date;

import com.TradeComplianceApp.dao.GenericDAO;
import com.TradeComplianceApp.domain.RestrictedInstrument;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface RestrictedInstrumentDAO extends GenericDAO<RestrictedInstrument, Integer> {
  
	List<RestrictedInstrument> findAll();
	


}

