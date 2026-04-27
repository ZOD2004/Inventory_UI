package com.example.repository;

import com.example.entity.UnitsOfMeasure;
import com.vaadin.copilot.shaded.checkerframework.common.util.count.report.qual.ReportCreation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnitsOfMeasureRepo extends JpaRepository<UnitsOfMeasure,Long> {
}
