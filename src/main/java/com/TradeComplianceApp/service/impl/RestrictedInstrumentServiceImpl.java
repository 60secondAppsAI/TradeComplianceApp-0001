package com.TradeComplianceApp.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.TradeComplianceApp.dao.GenericDAO;
import com.TradeComplianceApp.service.GenericService;
import com.TradeComplianceApp.service.impl.GenericServiceImpl;
import com.TradeComplianceApp.dao.RestrictedInstrumentDAO;
import com.TradeComplianceApp.domain.RestrictedInstrument;
import com.TradeComplianceApp.dto.RestrictedInstrumentDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentSearchDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentPageDTO;
import com.TradeComplianceApp.dto.RestrictedInstrumentConvertCriteriaDTO;
import com.TradeComplianceApp.dto.common.RequestDTO;
import com.TradeComplianceApp.dto.common.ResultDTO;
import com.TradeComplianceApp.service.RestrictedInstrumentService;
import com.TradeComplianceApp.util.ControllerUtils;


@Service
public class RestrictedInstrumentServiceImpl extends GenericServiceImpl<RestrictedInstrument, Integer> implements RestrictedInstrumentService {

    private final static Logger logger = LoggerFactory.getLogger(RestrictedInstrumentServiceImpl.class);

	@Autowired
	RestrictedInstrumentDAO restrictedInstrumentDao;

	

	@Override
	public GenericDAO<RestrictedInstrument, Integer> getDAO() {
		return (GenericDAO<RestrictedInstrument, Integer>) restrictedInstrumentDao;
	}
	
	public List<RestrictedInstrument> findAll () {
		List<RestrictedInstrument> restrictedInstruments = restrictedInstrumentDao.findAll();
		
		return restrictedInstruments;	
		
	}

	public ResultDTO addRestrictedInstrument(RestrictedInstrumentDTO restrictedInstrumentDTO, RequestDTO requestDTO) {

		RestrictedInstrument restrictedInstrument = new RestrictedInstrument();

		restrictedInstrument.setRestrictedInstrumentId(restrictedInstrumentDTO.getRestrictedInstrumentId());

		restrictedInstrument.setInstrumentId(restrictedInstrumentDTO.getInstrumentId());

		restrictedInstrument.setRestrictionType(restrictedInstrumentDTO.getRestrictionType());

		restrictedInstrument.setReason(restrictedInstrumentDTO.getReason());

		restrictedInstrument.setEffectiveDate(restrictedInstrumentDTO.getEffectiveDate());

		restrictedInstrument.setExpirationDate(restrictedInstrumentDTO.getExpirationDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		restrictedInstrument = restrictedInstrumentDao.save(restrictedInstrument);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<RestrictedInstrument> getAllRestrictedInstruments(Pageable pageable) {
		return restrictedInstrumentDao.findAll(pageable);
	}

	public Page<RestrictedInstrument> getAllRestrictedInstruments(Specification<RestrictedInstrument> spec, Pageable pageable) {
		return restrictedInstrumentDao.findAll(spec, pageable);
	}

	public ResponseEntity<RestrictedInstrumentPageDTO> getRestrictedInstruments(RestrictedInstrumentSearchDTO restrictedInstrumentSearchDTO) {
	
			Integer restrictedInstrumentId = restrictedInstrumentSearchDTO.getRestrictedInstrumentId(); 
 			Integer instrumentId = restrictedInstrumentSearchDTO.getInstrumentId(); 
 			String restrictionType = restrictedInstrumentSearchDTO.getRestrictionType(); 
 			String reason = restrictedInstrumentSearchDTO.getReason(); 
 			Date effectiveDate = restrictedInstrumentSearchDTO.getEffectiveDate();
 			Date expirationDate = restrictedInstrumentSearchDTO.getExpirationDate();
 			String sortBy = restrictedInstrumentSearchDTO.getSortBy();
			String sortOrder = restrictedInstrumentSearchDTO.getSortOrder();
			String searchQuery = restrictedInstrumentSearchDTO.getSearchQuery();
			Integer page = restrictedInstrumentSearchDTO.getPage();
			Integer size = restrictedInstrumentSearchDTO.getSize();

	        Specification<RestrictedInstrument> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, restrictedInstrumentId, "restrictedInstrumentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, instrumentId, "instrumentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, restrictionType, "restrictionType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, reason, "reason"); 
			
			spec = ControllerUtils.andIfNecessary(spec, effectiveDate, "effectiveDate");
			
			spec = ControllerUtils.andIfNecessary(spec, expirationDate, "expirationDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("restrictionType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("reason")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<RestrictedInstrument> restrictedInstruments = this.getAllRestrictedInstruments(spec, pageable);
		
		//System.out.println(String.valueOf(restrictedInstruments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(restrictedInstruments.getTotalPages()));
		
		List<RestrictedInstrument> restrictedInstrumentsList = restrictedInstruments.getContent();
		
		RestrictedInstrumentConvertCriteriaDTO convertCriteria = new RestrictedInstrumentConvertCriteriaDTO();
		List<RestrictedInstrumentDTO> restrictedInstrumentDTOs = this.convertRestrictedInstrumentsToRestrictedInstrumentDTOs(restrictedInstrumentsList,convertCriteria);
		
		RestrictedInstrumentPageDTO restrictedInstrumentPageDTO = new RestrictedInstrumentPageDTO();
		restrictedInstrumentPageDTO.setRestrictedInstruments(restrictedInstrumentDTOs);
		restrictedInstrumentPageDTO.setTotalElements(restrictedInstruments.getTotalElements());
		return ResponseEntity.ok(restrictedInstrumentPageDTO);
	}

	public List<RestrictedInstrumentDTO> convertRestrictedInstrumentsToRestrictedInstrumentDTOs(List<RestrictedInstrument> restrictedInstruments, RestrictedInstrumentConvertCriteriaDTO convertCriteria) {
		
		List<RestrictedInstrumentDTO> restrictedInstrumentDTOs = new ArrayList<RestrictedInstrumentDTO>();
		
		for (RestrictedInstrument restrictedInstrument : restrictedInstruments) {
			restrictedInstrumentDTOs.add(convertRestrictedInstrumentToRestrictedInstrumentDTO(restrictedInstrument,convertCriteria));
		}
		
		return restrictedInstrumentDTOs;

	}
	
	public RestrictedInstrumentDTO convertRestrictedInstrumentToRestrictedInstrumentDTO(RestrictedInstrument restrictedInstrument, RestrictedInstrumentConvertCriteriaDTO convertCriteria) {
		
		RestrictedInstrumentDTO restrictedInstrumentDTO = new RestrictedInstrumentDTO();

		restrictedInstrumentDTO.setRestrictedInstrumentId(restrictedInstrument.getRestrictedInstrumentId());

		restrictedInstrumentDTO.setInstrumentId(restrictedInstrument.getInstrumentId());

		restrictedInstrumentDTO.setRestrictionType(restrictedInstrument.getRestrictionType());

		restrictedInstrumentDTO.setReason(restrictedInstrument.getReason());

		restrictedInstrumentDTO.setEffectiveDate(restrictedInstrument.getEffectiveDate());

		restrictedInstrumentDTO.setExpirationDate(restrictedInstrument.getExpirationDate());
		
		return restrictedInstrumentDTO;
	}

	public ResultDTO updateRestrictedInstrument(RestrictedInstrumentDTO restrictedInstrumentDTO, RequestDTO requestDTO) {
		
		RestrictedInstrument restrictedInstrument = restrictedInstrumentDao.getById(restrictedInstrumentDTO.getRestrictedInstrumentId());
		
		restrictedInstrument.setRestrictedInstrumentId(ControllerUtils.setValue(restrictedInstrument.getRestrictedInstrumentId(), restrictedInstrumentDTO.getRestrictedInstrumentId()));
		
		restrictedInstrument.setInstrumentId(ControllerUtils.setValue(restrictedInstrument.getInstrumentId(), restrictedInstrumentDTO.getInstrumentId()));
		
		restrictedInstrument.setRestrictionType(ControllerUtils.setValue(restrictedInstrument.getRestrictionType(), restrictedInstrumentDTO.getRestrictionType()));
		
		restrictedInstrument.setReason(ControllerUtils.setValue(restrictedInstrument.getReason(), restrictedInstrumentDTO.getReason()));
		
		restrictedInstrument.setEffectiveDate(ControllerUtils.setValue(restrictedInstrument.getEffectiveDate(), restrictedInstrumentDTO.getEffectiveDate()));
		
		restrictedInstrument.setExpirationDate(ControllerUtils.setValue(restrictedInstrument.getExpirationDate(), restrictedInstrumentDTO.getExpirationDate()));

        restrictedInstrument = restrictedInstrumentDao.save(restrictedInstrument);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public RestrictedInstrumentDTO getRestrictedInstrumentDTOById(Integer restrictedInstrumentId) {
	
		RestrictedInstrument restrictedInstrument = restrictedInstrumentDao.getById(restrictedInstrumentId);
		
		RestrictedInstrumentConvertCriteriaDTO convertCriteria = new RestrictedInstrumentConvertCriteriaDTO();
		return(this.convertRestrictedInstrumentToRestrictedInstrumentDTO(restrictedInstrument,convertCriteria));
	}

}
