package ExpenseTracker.Expense.Request;

import ExpenseTracker.Expense.Entity.Category;
import ExpenseTracker.Expense.Enum.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ExpenseRequest {

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    @NotNull(message = "description cannot be empty")
    private String description;

    @NotNull(message = "transaction date cannot be empty")
    private LocalDate transactionDate;

    @NotNull(message = "category cannot be empty")
    private String categoryName;

    @NotNull(message = "transaction type cannot be empty")
    private TransactionType type;


}
