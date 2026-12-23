package ExpenseTracker.Expense.Service;

import ExpenseTracker.Expense.Response.DashboardSummaryResponse;

public interface DashboardService {
    DashboardSummaryResponse DashboardSummary(Long userId);
}
