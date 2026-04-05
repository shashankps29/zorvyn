package com.backend.zorvyn.service;

import com.backend.zorvyn.en.RecordType;
import com.backend.zorvyn.en.Role;
import com.backend.zorvyn.entity.Finance;
import com.backend.zorvyn.repo.FinanceRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinanceService {

    private final FinanceRepo financeRepo;

    public FinanceService(FinanceRepo financeRepo){
        this.financeRepo = financeRepo;
    }

    public Finance create(Finance record, Role role) {
        if (role == Role.VIEWER) {
            throw new RuntimeException("Viewer cannot create records");
        }
        return financeRepo.save(record);
    }

    public List<Finance> getAll() {
        return financeRepo.findAll();
    }

    public Finance update(Long id, Finance updated, Role role) {
        if (role == Role.VIEWER) {
            throw new RuntimeException("Viewer cannot update");
        }

        Finance record = financeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("RecordType not found"));

        record.setAmount(updated.getAmount());
        record.setCategory(updated.getCategory());
        record.setType(updated.getType());
        record.setDate(updated.getDate());
        record.setDescription(updated.getDescription());

        return financeRepo.save(record);
    }

    public void delete(Long id, Role role) {
        if (role != Role.ADMIN) {
            throw new RuntimeException("Only admin can delete");
        }
        financeRepo.deleteById(id);
    }

    public List<Finance> getByType(RecordType type){
        return financeRepo.findByType(type);
    }
}