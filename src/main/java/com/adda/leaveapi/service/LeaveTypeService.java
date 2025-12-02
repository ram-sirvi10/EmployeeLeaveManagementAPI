package com.adda.leaveapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.adda.leaveapi.dto.requestDTO.LeaveTypeRequestDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveTypeResponseDTO;

@Service
public interface LeaveTypeService {
	public Boolean create(LeaveTypeRequestDTO dto);

	public List<LeaveTypeResponseDTO> viewAll();
}
