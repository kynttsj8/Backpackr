package com.backpackr.backend.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.backpackr.backend.dtos.ExpenseDetailDTO;
import com.backpackr.backend.dtos.ExpenseRequestDTO;
import com.backpackr.backend.entities.Expense;
import com.backpackr.backend.entities.ExpensePayer;
import com.backpackr.backend.entities.Trip;
import com.backpackr.backend.entities.TripMember;
import com.backpackr.backend.entities.User;
import com.backpackr.backend.repositories.ExpensePayerRepository;
import com.backpackr.backend.repositories.ExpenseRepository;
import com.backpackr.backend.repositories.TripMemberRepository;
import com.backpackr.backend.repositories.TripRepository;
// import com.backpackr.backend.repositories.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpensePayerRepository expensePayerRepository;
    private final TripRepository tripRepository;
    // private final UserRepository userRepository;
    private final TripMemberRepository tripMemberRepository;

    @Transactional
    public ExpenseDetailDTO createExpenseWithPayers(ExpenseRequestDTO dto) {
        Trip trip = tripRepository.findById(dto.getTripId())
            .orElseThrow(() -> new RuntimeException("Trip is not found!"));

        List<TripMember> allMembers = tripMemberRepository.findByTripId(dto.getTripId());
        if (allMembers.isEmpty()) {
            throw new RuntimeException("There is no member in this trip!");
        }
        
        BigDecimal splitAmount = dto.getAmount().divide(
                new BigDecimal(allMembers.size()), 
                2, 
                RoundingMode.HALF_UP
      
        );
        

        Expense expense = Expense.builder()
            .trip(trip)
            .amount(dto.getAmount())
            .currency(dto.getCurrency())
            .note(dto.getNote())
            .build();
        
        Expense savedExpense = expenseRepository.save(expense);

        Map<UUID, BigDecimal> payerMap = new HashMap<>();
        if (dto.getPayers() != null) {
            for (ExpenseRequestDTO.PayerInfo p : dto.getPayers()) {
                payerMap.put(p.getUserId(), p.getAmountPaid());
            }
        }

        java.util.List<ExpenseDetailDTO.PayerDetail> payerDetails = new java.util.ArrayList<>();

        // 6. Ghi sổ nợ cho TỪNG THÀNH VIÊN trong chuyến đi
        for (TripMember member : allMembers) {
            User user = member.getUser();
            
            // Nếu người này có trong danh sách trả tiền thì lấy số tiền đó, không thì là 0 đồng
            BigDecimal amountPaid = payerMap.getOrDefault(user.getId(), BigDecimal.ZERO);

            ExpensePayer payer = ExpensePayer.builder()
                    .expense(savedExpense)
                    .user(user)
                    .amountPaid(amountPaid)
                    .amountOwned(splitAmount) // Gánh nợ chia đều
                    .build();
            
            expensePayerRepository.save(payer);

            // GOM DỮ LIỆU VÀO DTO ĐỂ TÍNH ĐƯỜNG SHOW RA NGOÀI
            payerDetails.add(ExpenseDetailDTO.PayerDetail.builder()
                    .username(user.getUsername())
                    .amountPaid(amountPaid)
                    .amountOwned(splitAmount)
                    .build());
        }

        return ExpenseDetailDTO.builder()
                .id(savedExpense.getId())
                .amount(savedExpense.getAmount())
                .currency(savedExpense.getCurrency())
                .note(savedExpense.getNote())
                .createdAt(savedExpense.getCreatedAt())
                .payers(payerDetails) // Ném list chia tiền vào đây!
                .build();
    }
    
    public List<Expense> getAllExpenses(){
        return expenseRepository.findAll();
    }

    public Expense createExpense(Expense expense){
        return expenseRepository.save(expense);
    }
}
