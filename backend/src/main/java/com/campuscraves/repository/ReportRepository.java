package com.campuscraves.repository;

import com.campuscraves.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Integer> {
    List<Report> findByAdminID(Integer adminID);
    List<Report> findByCafeID(Integer cafeID);
    List<Report> findByReportType(String reportType);
}

