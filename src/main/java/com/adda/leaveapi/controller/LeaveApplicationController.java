package com.adda.leaveapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adda.leaveapi.dto.requestDTO.LeaveApplicationRequestDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveApplicationResponseDTO;
import com.adda.leaveapi.service.LeaveApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/leaves")
public class LeaveApplicationController {
	@Autowired
	LeaveApplicationService applicationService;

	@PostMapping
	public ResponseEntity<String> apply(@Valid @RequestBody LeaveApplicationRequestDTO dto) {

		if (applicationService.apply(dto))
			return new ResponseEntity<>("Leave Application submit successfull", HttpStatus.CREATED);
		else
			return new ResponseEntity<>("Leave Application  not added", HttpStatus.BAD_REQUEST);
	}

	@GetMapping
	public ResponseEntity<List<LeaveApplicationResponseDTO>> viewAll() {
		List<LeaveApplicationResponseDTO> responseDTOs = applicationService.viewAll();

		return new ResponseEntity<>(responseDTOs, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<LeaveApplicationResponseDTO> getById(@PathVariable Long id) {
		LeaveApplicationResponseDTO responseDTO = applicationService.getById(id);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PutMapping("/{id}/approve")
	public ResponseEntity<String> approve(@PathVariable Long id) {
		if (applicationService.approve(id))
			return new ResponseEntity<>("Leave Application Approve successfull", HttpStatus.CREATED);
		else
			return new ResponseEntity<>("Leave Application  not approved", HttpStatus.BAD_REQUEST);
	}

	@PutMapping("/{id}/reject")
	public ResponseEntity<String> reject(@PathVariable Long id) {
		if (applicationService.reject(id))
			return new ResponseEntity<>("Leave Application reject successfull", HttpStatus.CREATED);
		else
			return new ResponseEntity<>("Leave Application  not rejected", HttpStatus.BAD_REQUEST);
	}
}
