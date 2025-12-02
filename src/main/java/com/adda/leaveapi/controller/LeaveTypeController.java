package com.adda.leaveapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adda.leaveapi.dto.requestDTO.LeaveTypeRequestDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveTypeResponseDTO;
import com.adda.leaveapi.service.LeaveTypeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/leave-types")
public class LeaveTypeController {

	@Autowired
	private LeaveTypeService leaveTypeService;
	@PostMapping
	public ResponseEntity<String> addLeave(@Valid @RequestBody LeaveTypeRequestDTO leaveRequestDTO) {
		if (leaveTypeService.create(leaveRequestDTO))
			return new ResponseEntity<>("Leave Type added successfull", HttpStatus.CREATED);
		else
			return new ResponseEntity<>("Leave Type  not added", HttpStatus.BAD_REQUEST);
	}

	@GetMapping
	public ResponseEntity<List<LeaveTypeResponseDTO>> viewAll() {
		List<LeaveTypeResponseDTO> responseDTOs = leaveTypeService.viewAll();

		return new ResponseEntity<>(responseDTOs, HttpStatus.OK);
	}
	
}
