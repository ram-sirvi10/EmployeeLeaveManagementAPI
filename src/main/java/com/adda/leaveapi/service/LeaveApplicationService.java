package com.adda.leaveapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.adda.leaveapi.dto.requestDTO.LeaveApplicationRequestDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveApplicationResponseDTO;

@Service
public interface LeaveApplicationService {

	public Boolean apply(LeaveApplicationRequestDTO dto);

	public List<LeaveApplicationResponseDTO> viewAll();

	public LeaveApplicationResponseDTO getById(Long id);

	public Boolean approve(Long id);

	public Boolean reject(Long id);
}
