package ExpenseTracker.Expense.Response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class DashboardSummaryResponse {

    BigDecimal currentBalance;
    BigDecimal totalIncome;
    BigDecimal totalExpense;
}
