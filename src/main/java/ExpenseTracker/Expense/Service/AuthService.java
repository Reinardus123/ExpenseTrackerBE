package ExpenseTracker.Expense.Service;

import ExpenseTracker.Expense.Request.AuthRequest;
import ExpenseTracker.Expense.Response.AuthResponse;

public interface AuthService {

    void register(AuthRequest input) throws Exception;
    AuthResponse login(AuthRequest input);
}
