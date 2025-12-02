package com.adda.leaveapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.adda.leaveapi.dto.requestDTO.EmployeeRequestDTO;
import com.adda.leaveapi.dto.responseDTO.EmployeeResponseDTO;

@Service
public interface EmployeeService {

	public Boolean add(EmployeeRequestDTO dto);
	public Boolean update(Long id,EmployeeRequestDTO dto);
	public Boolean delete(Long id);
	public EmployeeResponseDTO getById(Long id);
	public List<EmployeeResponseDTO> viewAll();
	
}
