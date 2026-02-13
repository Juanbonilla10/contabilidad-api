package com.contabilidad.backend.repository;

import com.contabilidad.backend.model.FixedExpense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FixedExpenseReposiroty extends JpaRepository<FixedExpense,Long> {
}
