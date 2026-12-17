package ExpenseTracker.Expense.Service;

import ExpenseTracker.Expense.Request.ExpenseRequest;
import ExpenseTracker.Expense.Response.ExpenseResponse;

import java.util.List;

public interface ExpenseService {

    ExpenseResponse addExpense(ExpenseRequest request);
    void deleteExpense(long id);
    List<ExpenseResponse> getAllExpense();
    ExpenseResponse updateExpense(long id, ExpenseRequest request);
}
