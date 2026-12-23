package ExpenseTracker.Expense.ServiceImpl;

import ExpenseTracker.Expense.Enum.TransactionType;
import ExpenseTracker.Expense.Repository.TransactionRepository;
import ExpenseTracker.Expense.Response.DashboardSummaryResponse;
import ExpenseTracker.Expense.Service.DashboardService;
import ExpenseTracker.Expense.Util.FindAuthenticationUser;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final TransactionRepository transactionRepository;


    public DashboardServiceImpl(TransactionRepository transactionRepository, FindAuthenticationUser findAuthenticationUser) {
        this.transactionRepository = transactionRepository;

    }

    @Override
    public DashboardSummaryResponse DashboardSummary(Long userId) {

        List<Object[]> transactions = transactionRepository.getTransactionSummary(userId);

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpense = BigDecimal.ZERO;

        for(Object[] transaction : transactions){

            TransactionType type = (TransactionType) transaction[0];

            if(type == TransactionType.INCOME){
                BigDecimal income = (BigDecimal) transaction[1];
                totalIncome = totalIncome.add(income);
            }

            else if(type == TransactionType.EXPENSE){
                BigDecimal expense = (BigDecimal) transaction[1];
                totalExpense = totalExpense.add(expense);
            }
        }

        BigDecimal currentBalance = calculateBalance(totalIncome, totalExpense);

        return new DashboardSummaryResponse(
                currentBalance,
                totalIncome,
                totalExpense
        );
    }

    private BigDecimal calculateBalance(BigDecimal totalIncome, BigDecimal totalExpense){

        return totalIncome.subtract(totalExpense);
    }
}
