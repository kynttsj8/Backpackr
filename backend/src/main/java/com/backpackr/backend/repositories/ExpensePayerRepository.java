package com.backpackr.backend.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.backpackr.backend.entities.ExpensePayer;

@Repository
public interface ExpensePayerRepository extends JpaRepository<ExpensePayer, UUID> {
    // lấy chi tiết ai nợ ai trả trong 1 bill
    List<ExpensePayer> findByExpenseId(UUID expenseId);
}
