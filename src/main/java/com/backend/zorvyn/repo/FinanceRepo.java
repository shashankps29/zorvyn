package com.backend.zorvyn.repo;
import com.backend.zorvyn.en.RecordType;
import com.backend.zorvyn.entity.Finance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FinanceRepo extends JpaRepository<Finance, Long> {
    List<Finance> findByType(RecordType type);
}