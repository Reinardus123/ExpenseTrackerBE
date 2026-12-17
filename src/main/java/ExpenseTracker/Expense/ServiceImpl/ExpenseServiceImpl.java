package ExpenseTracker.Expense.ServiceImpl;

import ExpenseTracker.Expense.Entity.Category;
import ExpenseTracker.Expense.Entity.Transaction;
import ExpenseTracker.Expense.Entity.User;
import ExpenseTracker.Expense.Repository.CategoryRepository;
import ExpenseTracker.Expense.Repository.TransactionRepository;
import ExpenseTracker.Expense.Repository.UserRepository;
import ExpenseTracker.Expense.Request.ExpenseRequest;
import ExpenseTracker.Expense.Response.ExpenseResponse;
import ExpenseTracker.Expense.Service.ExpenseService;
import ExpenseTracker.Expense.Util.FindAuthenticationUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final FindAuthenticationUser findAuthenticationUser;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseServiceImpl(FindAuthenticationUser findAuthenticationUser, TransactionRepository transactionRepository, UserRepository userRepository, CategoryRepository categoryRepository) {
        this.findAuthenticationUser = findAuthenticationUser;
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ExpenseResponse addExpense(ExpenseRequest request) {

        User currentUser = findAuthenticationUser.getAuthentication();

       Category category = categoryRepository.findByCategoryNameAndUser(
               request.getCategoryName(),
               currentUser
       ).orElseGet(() -> {
           Category newCategory = new Category();
           newCategory.setCategoryName(request.getCategoryName());
           newCategory.setUser(currentUser);

           return categoryRepository.save(newCategory);
       });
        Transaction transaction = new Transaction();
        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setCategory(category);
        transaction.setUser(currentUser);
        transaction.setType(request.getType());

        Transaction saveTransaction = transactionRepository.save(transaction);

        return new ExpenseResponse(
                saveTransaction.getTransactionId(),
                saveTransaction.getAmount(),
                saveTransaction.getDescription(),
                saveTransaction.getTransactionDate(),
                saveTransaction.getCategory().getCategoryName(),
                saveTransaction.getType()
        );
    }

    @Override
    public void deleteExpense(long id) {

       User currentUser = findAuthenticationUser.getAuthentication();
       Transaction transaction = transactionRepository
               .findByTransactionIdAndUser(id, currentUser)
               .orElseThrow(() -> new RuntimeException("Transaction not found"));

       transactionRepository.delete(transaction);

    }

    @Override
    public List<ExpenseResponse> getAllExpense() {

        User currentUser = findAuthenticationUser.getAuthentication();
        List<Transaction> userTransaction = transactionRepository.findByUser(currentUser);

        if(userTransaction.isEmpty()){
            return List.of();
        }
        return userTransaction.stream()
                .map(transaction -> new ExpenseResponse(
                        transaction.getTransactionId(),
                        transaction.getAmount(),
                        transaction.getDescription(),
                        transaction.getTransactionDate(),
                        transaction.getCategory().getCategoryName(),
                        transaction.getType()
                )).toList();
    }

    @Transactional
    @Override
    public ExpenseResponse updateExpense(long id, ExpenseRequest request) {

        User currentUser = findAuthenticationUser.getAuthentication();

        Transaction transaction = transactionRepository.findByTransactionIdAndUser(id, currentUser)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Transaction not found"
                        ));
        Category category = categoryRepository.findByCategoryNameAndUser(
                request.getCategoryName(),
                currentUser
        ).orElseGet(() -> {
            Category newCategory = new Category();
            newCategory.setCategoryName(request.getCategoryName());
            newCategory.setUser(currentUser);

            return categoryRepository.save(newCategory);
        });
        transaction.setCategory(category);
        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setType(request.getType());

        Transaction saveTransaction = transactionRepository.save(transaction);

        return new ExpenseResponse(
                saveTransaction.getTransactionId(),
                saveTransaction.getAmount(),
                saveTransaction.getDescription(),
                saveTransaction.getTransactionDate(),
                saveTransaction.getCategory().getCategoryName(),
                saveTransaction.getType()
        );
    }
}
