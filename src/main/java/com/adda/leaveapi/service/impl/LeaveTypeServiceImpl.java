package com.adda.leaveapi.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adda.leaveapi.dto.requestDTO.LeaveTypeRequestDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveTypeResponseDTO;
import com.adda.leaveapi.exception.customException.AlreadyExistException;
import com.adda.leaveapi.exception.customException.LeaveTypeNotFoundException;
import com.adda.leaveapi.mapper.Mapper;
import com.adda.leaveapi.model.LeaveType;
import com.adda.leaveapi.repository.LeaveTypeRepository;
import com.adda.leaveapi.service.LeaveTypeService;


@Service
public class LeaveTypeServiceImpl implements LeaveTypeService {
	@Autowired
 private LeaveTypeRepository leaveTypeRepo;
	@Override
	public Boolean create(LeaveTypeRequestDTO dto) {

		LeaveType leaveType = Mapper.mapDTOToModel(dto);
		if (leaveTypeRepo.existsByLeaveName(leaveType.getLeaveName())) {
			throw new AlreadyExistException("Leave Type Name Already exist ");
		} else {
			LeaveType addedLeaveType = leaveTypeRepo.save(leaveType);
			if (addedLeaveType != null)
				return true;
		}
		return false;
	
	}

	@Override
	public List<LeaveTypeResponseDTO> viewAll() {

		List<LeaveType> leaveType = leaveTypeRepo.findAll();
		if (leaveType == null || leaveType.isEmpty()) {
			throw new LeaveTypeNotFoundException("Leave Type not available");
		}
		List<LeaveTypeResponseDTO> leaveTypeResponses = new ArrayList<>();
		for (LeaveType lt : leaveType) {
			leaveTypeResponses.add(Mapper.mapModeltoResponseDto(lt));
		}
		return leaveTypeResponses;
	
	}
	
//	responsedto.setApplicationStaus(entity.getApplicationStatus().name())
//	entity.setApplicationStaus(ApplicationStatus.valueOf(request.getApplicationStatus()))

}
