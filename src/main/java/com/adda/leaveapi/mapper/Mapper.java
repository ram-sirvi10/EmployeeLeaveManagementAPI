package com.adda.leaveapi.mapper;

import com.adda.leaveapi.dto.requestDTO.EmployeeRequestDTO;
import com.adda.leaveapi.dto.requestDTO.LeaveApplicationRequestDTO;
import com.adda.leaveapi.dto.requestDTO.LeaveTypeRequestDTO;
import com.adda.leaveapi.dto.responseDTO.EmployeeResponseDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveApplicationResponseDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveTypeResponseDTO;
import com.adda.leaveapi.enums.ApplicationStatus;
import com.adda.leaveapi.model.Employee;
import com.adda.leaveapi.model.LeaveApplication;
import com.adda.leaveapi.model.LeaveType;

public class Mapper {

	public static Employee mapDTOToModel(EmployeeRequestDTO requestDTO) {
		Employee employee = new Employee();
		employee.setEmpName(requestDTO.getEmpName());
		employee.setEmail(requestDTO.getEmail());
		employee.setDepartment(requestDTO.getDepartment());
		employee.setJoiningDate(requestDTO.getJoiningDate());
		return employee;
	}

	public static LeaveType mapDTOToModel(LeaveTypeRequestDTO requestDTO) {
		LeaveType leave = new LeaveType();
		leave.setLeaveName(requestDTO.getLeaveName());
		leave.setMaxDays(requestDTO.getMaxDays());

		return leave;
	}
//	public static LeaveApplication mapDTOToModel(LeaveApplicationRequestDTO requestDTO) {
//		LeaveApplication leaveApplication = new LeaveApplication();
//		leaveApplication.setApplicationStatus(ApplicationStatus.valueOf(requestDTO.getApplicationStatus()));
//		leaveApplication.setEmployee(requestDTO.getEmployee());
//		return leaveApplication;
//	}

	public static EmployeeResponseDTO mapModeltoResponseDto(Employee employee) {
		EmployeeResponseDTO responseDTO = new EmployeeResponseDTO();

		responseDTO.setEmpName(employee.getEmpName());
		responseDTO.setEmail(employee.getEmail());
		responseDTO.setDepartment(employee.getDepartment());
		responseDTO.setJoiningDate(employee.getJoiningDate());
		responseDTO.setEmpId(employee.getEmpId());

		return responseDTO;
	}

	public static LeaveTypeResponseDTO mapModeltoResponseDto(LeaveType leave) {
		LeaveTypeResponseDTO responseDTO = new LeaveTypeResponseDTO();
		responseDTO.setLeaveName(leave.getLeaveName());
		responseDTO.setMaxDays(leave.getMaxDays());
		responseDTO.setLeaveTypeId(leave.getLeaveTypeId());

		return responseDTO;
	}

	public static LeaveApplicationResponseDTO mapModeltoResponseDto(LeaveApplication application) {
		LeaveApplicationResponseDTO responseDTO = new LeaveApplicationResponseDTO();
		responseDTO.setApplicationId(application.getApplicationId());
		responseDTO.setApplicationStatus(application.getApplicationStatus().name());
		responseDTO.setEmployee(mapModeltoResponseDto(application.getEmployee()));
		responseDTO.setLeaveType(mapModeltoResponseDto(application.getLeaveType()));
		responseDTO.setStartDate(application.getStartDate());
		responseDTO.setEndDate(application.getEndDate());
		responseDTO.setReason(application.getReason());

		return responseDTO;
	}

	public static LeaveApplication mapDTOToModel(LeaveApplicationRequestDTO dto) {
		LeaveApplication application = new LeaveApplication();
		application.setApplicationStatus(ApplicationStatus.PENDING);
		application.setEndDate(dto.getEndDate());
		application.setReason(dto.getReason());
		application.setStartDate(dto.getStartDate());
		return application;
	}

}
