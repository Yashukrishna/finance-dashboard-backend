package com.financeapp.financedashboard.model;



import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private double amount;

    @Enumerated(EnumType.STRING)
    private RecordType type;

    @NotBlank
    private String category;

    private LocalDate date;

    private String note;
}