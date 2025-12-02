package com.adda.leaveapi.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adda.leaveapi.dto.requestDTO.EmployeeRequestDTO;
import com.adda.leaveapi.dto.responseDTO.EmployeeResponseDTO;
import com.adda.leaveapi.exception.customException.AlreadyExistException;
import com.adda.leaveapi.exception.customException.EmployeeNotFoundException;
import com.adda.leaveapi.mapper.Mapper;
import com.adda.leaveapi.model.Employee;
import com.adda.leaveapi.repository.EmployeeRepository;
import com.adda.leaveapi.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepo;

	@Override
	public Boolean add(EmployeeRequestDTO dto) {
		System.err.println("EmployeeService add employee " + dto);
		Employee employee = Mapper.mapDTOToModel(dto);
		employee.setIsDelete(false);
		System.err.println(employeeRepo.findByEmail(dto.getEmail()));
		Optional<Employee> emp = employeeRepo.findByEmail(dto.getEmail());
		if (emp != null && !emp.isEmpty() && !emp.get().getIsDelete()) {
			throw new AlreadyExistException("Email Already exist ");
		} else {
			Employee addedEmployee = employeeRepo.save(employee);
			if (addedEmployee != null)
				return true;
		}
		return false;
	}

	@Override
	public Boolean update(Long id, EmployeeRequestDTO dto) {

		if (employeeRepo.existsById(id)) {
			Optional<Employee> existEmployee = employeeRepo.findByEmail(dto.getEmail());
			if (existEmployee.isPresent()) {
				if (existEmployee.get().getEmpId() == id) {
					Employee employee = Mapper.mapDTOToModel(dto);
					employee.setEmpId(id);
					employee.setIsDelete(false);
					if (employeeRepo.save(employee) != null) {
						return true;
					}

				} else
					throw new AlreadyExistException("Email already exist");
			} else {
				Employee employee = Mapper.mapDTOToModel(dto);
				employee.setEmpId(id);
				employee.setIsDelete(false);
				if (employeeRepo.save(employee) != null) {
					return true;
				}
			}
			;
		} else
			throw new EmployeeNotFoundException("Employee not found");
		return false;

	}

	@Override
	public Boolean delete(Long id) {
		Employee emp = employeeRepo.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
		if (emp.getIsDelete()) {
			throw new EmployeeNotFoundException("Employee not found");
		} else {
			emp.setIsDelete(true);
			emp.setEmpId(id);
			employeeRepo.save(emp);
			return true;
		}

//		if (employeeRepo.existsById(id)) {
//			employeeRepo.deleteById(id);
//			return true;
//		} else
//			throw new EmployeeNotFoundException("Employee not found");
	}

	@Override
	public EmployeeResponseDTO getById(Long id) {
		Employee emp = employeeRepo.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
		if (emp.getIsDelete()) {
			throw new EmployeeNotFoundException("Employee not found");
		}
		return Mapper.mapModeltoResponseDto(emp);
	}

	@Override
	public List<EmployeeResponseDTO> viewAll() {
		List<Employee> employees = employeeRepo.findAll();
		if (employees == null || employees.isEmpty()) {
			throw new EmployeeNotFoundException("Employee not found");
		}
		List<EmployeeResponseDTO> employeesResponse = new ArrayList<>();
		for (Employee employee : employees) {
			if (!employee.getIsDelete()) {
				employeesResponse.add(Mapper.mapModeltoResponseDto(employee));
			}
		}
		return employeesResponse;
	}

}
