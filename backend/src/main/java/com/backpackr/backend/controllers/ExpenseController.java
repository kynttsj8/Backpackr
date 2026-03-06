package com.backpackr.backend.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backpackr.backend.dtos.ExpenseDetailDTO;
import com.backpackr.backend.dtos.ExpenseRequestDTO;
import com.backpackr.backend.entities.Expense;
import com.backpackr.backend.services.ExpenseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses(){
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody Expense expense){
        return ResponseEntity.status(HttpStatus.CREATED).body(expenseService.createExpense(expense));
    }

    @PostMapping("/split")
    public ResponseEntity<ExpenseDetailDTO> createSplitExpense(@RequestBody ExpenseRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(expenseService.createExpenseWithPayers(requestDTO));
    }
}
