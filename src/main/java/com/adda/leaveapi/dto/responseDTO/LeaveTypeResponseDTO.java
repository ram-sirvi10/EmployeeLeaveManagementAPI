package com.adda.leaveapi.dto.responseDTO;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class LeaveTypeResponseDTO {
	private Long leaveTypeId;
	private String leaveName;
	private Integer maxDays;
}
