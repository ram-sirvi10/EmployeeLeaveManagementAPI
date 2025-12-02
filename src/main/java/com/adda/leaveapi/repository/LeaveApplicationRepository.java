package com.adda.leaveapi.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.adda.leaveapi.model.LeaveApplication;

@Repository
public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication, Long> {

	@Query("SELECT LA FROM LeaveApplication LA WHERE LA.employee.empId = :empId "
			+ "AND LA.applicationStatus != 'REJECTED' AND (:start <= LA.endDate AND :end >= LA.startDate)")
	List<LeaveApplication> findOverlappingApplications(@Param("empId") Long empId, @Param("start") LocalDate start,
			@Param("end") LocalDate end);

	@Query("SELECT LA FROM LeaveApplication LA WHERE LA.employee.empId = :empId "
			+ "AND LA.applicationStatus = 'APPROVED' AND EXTRACT(YEAR FROM LA.startDate) = :year")
	List<LeaveApplication> findApprovedLeavesOfYear(@Param("empId") Long empId, @Param("year") int year);

	@Query("SELECT LA FROM LeaveApplication LA WHERE LA.employee.empId = :empId "
			+ "AND LA.applicationStatus = 'PENDING' AND  LA.startDate >= CURDATE()")
	List<LeaveApplication> findPandingLeave(@Param("empId") Long empId);

}
