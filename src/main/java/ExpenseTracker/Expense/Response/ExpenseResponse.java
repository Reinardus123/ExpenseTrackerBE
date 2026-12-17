package ExpenseTracker.Expense.Response;


import ExpenseTracker.Expense.Enum.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class ExpenseResponse {

    private Long transactionId;

    private BigDecimal amount;

    private String description;

    private LocalDate transactionDate;

    private String categoryName;

    private TransactionType type;
}
