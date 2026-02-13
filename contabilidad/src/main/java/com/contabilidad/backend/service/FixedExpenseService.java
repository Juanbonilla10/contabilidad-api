package com.contabilidad.backend.service;

import com.contabilidad.backend.model.FixedExpense;
import com.contabilidad.backend.repository.FixedExpenseReposiroty;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FixedExpenseService {

    private final FixedExpenseReposiroty fixedExpenseReposiroty;

    public FixedExpenseService(FixedExpenseReposiroty fixedExpenseReposiroty){
        this.fixedExpenseReposiroty = fixedExpenseReposiroty;
    }

    public List<FixedExpense> findAll(){
        return fixedExpenseReposiroty.findAll();
    }

}
