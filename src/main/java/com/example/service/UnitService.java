package com.example.service;

import com.example.entity.UnitsOfMeasure;
import com.example.repository.UnitsOfMeasureRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnitService {
    private UnitsOfMeasureRepo unitsOfMeasureRepo;

    public UnitService(UnitsOfMeasureRepo unitsOfMeasureRepo) {
        this.unitsOfMeasureRepo = unitsOfMeasureRepo;
    }

    public List<UnitsOfMeasure> findAll() {
        return unitsOfMeasureRepo.findAll();
    }
}
