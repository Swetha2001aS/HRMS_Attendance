package com.company.hrms.repository;

import com.company.hrms.entity.AttendanceDaily;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface AttendanceDailyRepository extends JpaRepository<AttendanceDaily, Long> {
//    List<AttendanceDaily> findByEmpCodeAndAttendanceDateBetween(
//            String empCode, LocalDate from, LocalDate to);


    List<AttendanceDaily> findByEmpCodeAndAttendanceDateBetween(
            String empCode, LocalDate from, LocalDate to);

    List<AttendanceDaily> findByAttendanceDate(LocalDate date);

    // Custom query to search by name via join (if Employee entity exists)
    // Use JPQL
    @Query("SELECT a FROM AttendanceDaily a JOIN Employee e ON a.empCode = e.empCode " +
            "WHERE e.name LIKE %:name% AND a.attendanceDate BETWEEN :from AND :to")
    List<AttendanceDaily> findByEmployeeNameAndDateRange(@Param("name") String name,
                                                         @Param("from") LocalDate from,
                                                         @Param("to") LocalDate to);
    List<AttendanceDaily> findAllByOrderByIdAsc();

}
