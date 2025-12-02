package com.adda.leaveapi.service.impl;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adda.leaveapi.dto.requestDTO.LeaveApplicationRequestDTO;
import com.adda.leaveapi.dto.responseDTO.LeaveApplicationResponseDTO;
import com.adda.leaveapi.enums.ApplicationStatus;
import com.adda.leaveapi.exception.customException.BadRequestException;
import com.adda.leaveapi.exception.customException.EmployeeNotFoundException;
import com.adda.leaveapi.exception.customException.LeaveApplicationNotFoundException;
import com.adda.leaveapi.exception.customException.LeaveTypeNotFoundException;
import com.adda.leaveapi.mapper.Mapper;
import com.adda.leaveapi.model.Employee;
import com.adda.leaveapi.model.LeaveApplication;
import com.adda.leaveapi.model.LeaveType;
import com.adda.leaveapi.repository.EmployeeRepository;
import com.adda.leaveapi.repository.LeaveApplicationRepository;
import com.adda.leaveapi.repository.LeaveTypeRepository;
import com.adda.leaveapi.service.LeaveApplicationService;

@Service
public class LeaveApplicationServiceImpl implements LeaveApplicationService {

	@Autowired
	private LeaveApplicationRepository applicationRepo;
	@Autowired
	private EmployeeRepository employeeRepo;
	@Autowired
	private LeaveTypeRepository leaveTypeRepo;

	@Override
	public Boolean apply(LeaveApplicationRequestDTO dto) {
		Employee employee = employeeRepo.findById(dto.getEmpId())
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
		if (employee.getIsDelete()) {
			throw new EmployeeNotFoundException("Employee not found");
		}
		LeaveType leaveType = leaveTypeRepo.findById(dto.getLeaveTypeId())
				.orElseThrow(() -> new LeaveTypeNotFoundException("Leave Type not found"));
		if (dto.getEndDate().isBefore(dto.getStartDate())) {
			throw new BadRequestException("Start date is must be before end date");
		}
		
		List<LeaveApplication> alreadyPandingLeaves = applicationRepo.findPandingLeave(dto.getEmpId());
		System.err.println("Already panding leaves ==== "+ alreadyPandingLeaves);
		if(alreadyPandingLeaves!=null&&!alreadyPandingLeaves.isEmpty()) {
			throw new BadRequestException("Already panding application found you cannot submit another application");
		}
		
		int totalMaxAllowedLeaveDays = leaveType.getMaxDays();
		int totalRequestLeaveDays =(int) ChronoUnit.DAYS.between(dto.getStartDate(), dto.getEndDate());
		int totalApprovedLeaveDaysInYear = 0;
		if(totalRequestLeaveDays>totalMaxAllowedLeaveDays) {
			throw new BadRequestException("Leave Days limit exceeded");
		}
		List<LeaveApplication> overLappingApplication = applicationRepo.findOverlappingApplications(dto.getEmpId(),
				dto.getStartDate(), dto.getEndDate());
		System.err.println(overLappingApplication);
		if(overLappingApplication!=null&&!overLappingApplication.isEmpty())
			throw new BadRequestException("Overlapping date leave application ");
		List<LeaveApplication> approvedLeaves = applicationRepo.findApprovedLeavesOfYear(dto.getEmpId(), LocalDate.now().getYear());
		
		for(LeaveApplication la : approvedLeaves) {
			totalApprovedLeaveDaysInYear=(int) ChronoUnit.DAYS.between(la.getStartDate(), la.getEndDate());
		}
		if((totalApprovedLeaveDaysInYear+totalRequestLeaveDays)>totalMaxAllowedLeaveDays) {
			throw new BadRequestException("Leave Days limit exceeded");
		}
		LeaveApplication leaveApplication = Mapper.mapDTOToModel(dto);
		leaveApplication.setEmployee(employee);
		leaveApplication.setLeaveType(leaveType);
		
		if(applicationRepo.save(leaveApplication)!=null)
			return true;
		return false;
	}

	@Override
	public Boolean approve(Long id) {
		LeaveApplication leaveApplication = applicationRepo.findById(id)
				.orElseThrow(() -> new LeaveApplicationNotFoundException("Leave Application not found"));
		if (!leaveApplication.getApplicationStatus().equals(ApplicationStatus.PENDING)) {
			throw new BadRequestException("Application status is already " + leaveApplication.getApplicationStatus().name());
		}
		if (leaveApplication.getStartDate().isBefore(LocalDate.now()))
			throw new BadRequestException("Application is Already Expired ");
		leaveApplication.setApplicationStatus(ApplicationStatus.APPROVED);
		leaveApplication.setApplicationId(id);
		LeaveApplication approvedApplication = applicationRepo.save(leaveApplication);
		if (approvedApplication != null)
			return true;
		return false;
	}

	@Override
	public Boolean reject(Long id) {
		LeaveApplication leaveApplication = applicationRepo.findById(id)
				.orElseThrow(() -> new LeaveApplicationNotFoundException("Leave Application not found"));
		if (!leaveApplication.getApplicationStatus().equals(ApplicationStatus.PENDING)) {
			throw new BadRequestException(
					"Application status is already " + leaveApplication.getApplicationStatus().name());
		}
		if (leaveApplication.getStartDate().isBefore(LocalDate.now()))
			throw new BadRequestException("Application Already Expired ");
		leaveApplication.setApplicationStatus(ApplicationStatus.REJECTED);
		leaveApplication.setApplicationId(id);
		LeaveApplication rejectedApplication = applicationRepo.save(leaveApplication);
		if (rejectedApplication != null)
			return true;
		return false;
	}

	@Override
	public List<LeaveApplicationResponseDTO> viewAll() {
		List<LeaveApplication> applications = applicationRepo.findAll();
		if (applications == null || applications.isEmpty()) {
			throw new LeaveApplicationNotFoundException("Leave Application not found");
		}
		List<LeaveApplicationResponseDTO> leaveApplicationResponses = new ArrayList<>();
		for (LeaveApplication la : applications) {
			leaveApplicationResponses.add(Mapper.mapModeltoResponseDto(la));
		}
		return leaveApplicationResponses;
	}

	@Override
	public LeaveApplicationResponseDTO getById(Long id) {
		LeaveApplication emp = applicationRepo.findById(id)
				.orElseThrow(() -> new LeaveApplicationNotFoundException("Leave Application not found"));
		return Mapper.mapModeltoResponseDto(emp);
	}

}
