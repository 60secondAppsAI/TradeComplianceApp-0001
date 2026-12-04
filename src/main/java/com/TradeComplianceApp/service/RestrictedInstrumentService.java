package com.TradeComplianceApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.TradeComplianceApp.domain.RestrictedInstrument;
import com.TradeComplianceApp.dto.RestrictedInstrumentDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentSearchDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentPageDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentConvertCriteriaDTO;
import com.TradeComplianceApp.service.GenericService;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface RestrictedInstrumentService extends GenericService<RestrictedInstrument, Integer> {

	List<RestrictedInstrument> findAll();

	ResultDTO addRestrictedInstrument(RestrictedInstrumentDTO restrictedInstrumentDTO, RequestDTO requestDTO);

	ResultDTO updateRestrictedInstrument(RestrictedInstrumentDTO restrictedInstrumentDTO, RequestDTO requestDTO);

    Page<RestrictedInstrument> getAllRestrictedInstruments(Pageable pageable);

    Page<RestrictedInstrument> getAllRestrictedInstruments(Specification<RestrictedInstrument> spec, Pageable pageable);

	ResponseEntity<RestrictedInstrumentPageDTO> getRestrictedInstruments(RestrictedInstrumentSearchDTO restrictedInstrumentSearchDTO);
	
	List<RestrictedInstrumentDTO> convertRestrictedInstrumentsToRestrictedInstrumentDTOs(List<RestrictedInstrument> restrictedInstruments, RestrictedInstrumentConvertCriteriaDTO convertCriteria);

	RestrictedInstrumentDTO getRestrictedInstrumentDTOById(Integer restrictedInstrumentId);



	
}
