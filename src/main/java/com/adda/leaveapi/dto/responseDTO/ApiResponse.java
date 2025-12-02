package com.adda.leaveapi.dto.responseDTO;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
@Component
public class ApiResponse {
	private LocalDateTime dateTime;
	private String massage;

}
