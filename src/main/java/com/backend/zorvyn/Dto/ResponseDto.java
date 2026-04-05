package com.backend.zorvyn.Dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto {
    private double totalIncome;
    private double totalExpense;
    private double netBalance;
}