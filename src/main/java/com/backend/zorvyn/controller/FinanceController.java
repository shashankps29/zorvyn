package com.backend.zorvyn.controller;

import com.backend.zorvyn.en.RecordType;
import com.backend.zorvyn.en.Role;
import com.backend.zorvyn.entity.Finance;
import com.backend.zorvyn.service.FinanceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class FinanceController{

    private final FinanceService financeService ;

    public FinanceController(FinanceService financeService) {
        this.financeService = financeService;
    }

    private Role getRole(String roleHeader) {
        return Role.valueOf(roleHeader.toUpperCase());
    }

    @PostMapping
    public Finance create(@Valid @RequestBody Finance record,
                          @RequestHeader("role") String role) {
        return financeService.create(record, getRole(role));
    }

    @GetMapping
    public List<Finance> getAll() {
        return financeService.getAll();
    }

    @GetMapping("/byType")
      List<Finance> getByType(@RequestParam RecordType type){

            return financeService.getByType(type);
        }


    @PutMapping("/{id}")
    public Finance update(@PathVariable Long id,
                                  @RequestBody Finance record,
                                  @RequestHeader("role") String role) {
        return financeService.update(id, record, getRole(role));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id,
                       @RequestHeader("role") String role) {
        financeService.delete(id, getRole(role));
    }
}