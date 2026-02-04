package com.company.hrms.repository;

import com.company.hrms.entity.AttendancePunch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
@Repository
public interface AttendancePunchRepository extends JpaRepository<AttendancePunch, Long> {
    @Query("select p from AttendancePunch p where date(p.punchTime) = :date")
    List<AttendancePunch> findByDate(LocalDate date);
    List<AttendancePunch> findAllByOrderByIdAsc();

    boolean existsByEmpCodeAndPunchTime(String empCode, LocalDateTime punchTime);


    List<AttendancePunch> findByEmpCode(String empCode);
}
