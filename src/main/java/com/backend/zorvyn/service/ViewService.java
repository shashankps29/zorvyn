package com.backend.zorvyn.service;

import com.backend.zorvyn.Dto.ResponseDto;
import com.backend.zorvyn.en.RecordType;
import com.backend.zorvyn.entity.Finance;
import com.backend.zorvyn.repo.FinanceRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ViewService {

    private final FinanceRepo financeRepo;

    public ViewService(FinanceRepo financeRepo) {
        this.financeRepo = financeRepo;
    }

    public ResponseDto getSummary() {

        List<Finance> records = financeRepo.findAll();

        double income = records.stream()
                .filter(r -> r.getType() == RecordType.INCOME)
                .mapToDouble(Finance::getAmount)
                .sum();

        double expense = records.stream()
                .filter(r -> r.getType() == RecordType.EXPENSE)
                .mapToDouble(Finance::getAmount)
                .sum();

        return new ResponseDto(income, expense, income - expense);
    }
}