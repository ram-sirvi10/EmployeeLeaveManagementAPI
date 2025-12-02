package com.adda.leaveapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adda.leaveapi.dto.requestDTO.EmployeeRequestDTO;
import com.adda.leaveapi.dto.responseDTO.EmployeeResponseDTO;
import com.adda.leaveapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {


	@Autowired
	private EmployeeService employeeService;

	@PostMapping
	public ResponseEntity<String> addEmployee(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO) {
		if (employeeService.add(employeeRequestDTO))
			return new ResponseEntity<>("Employee added successfull", HttpStatus.CREATED);
		else
			return new ResponseEntity<>("Employee not added", HttpStatus.BAD_REQUEST);
	}

	@GetMapping
	public ResponseEntity<List<EmployeeResponseDTO>> viewAll() {
		List<EmployeeResponseDTO> responseDTOs = employeeService.viewAll();

		return new ResponseEntity<>(responseDTOs, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id) {
		EmployeeResponseDTO responseDTO = employeeService.getById(id);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@PutMapping("/{id}")
	public ResponseEntity<String> updateCourse(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO,
			@PathVariable Long id) {
		if (employeeService.update(id, employeeRequestDTO))
			return new ResponseEntity<>("Employee update successfull", HttpStatus.OK);
		else
			return new ResponseEntity<>("Employee not update", HttpStatus.BAD_REQUEST);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		if (employeeService.delete(id))
			return new ResponseEntity<>("Employee delete successfull", HttpStatus.OK);
		else
			return new ResponseEntity<>("Employee not deleted", HttpStatus.BAD_REQUEST);
	}


}
