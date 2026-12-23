package ExpenseTracker.Expense.Repository;

import ExpenseTracker.Expense.Entity.Transaction;
import ExpenseTracker.Expense.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUser(User user);

    List<Transaction> findByUser_UserIdAndTransactionDate(Long userId, LocalDate transactionDate);

    Optional<Transaction> findByTransactionIdAndUser(Long transactionId, User user);

    @Query("""
        SELECT t.type, SUM(t.amount)
        FROM Transaction t
        WHERE t.user.userId = :userId
        GROUP BY t.type
    """)
    List<Object[]> getTransactionSummary(@Param("userId") Long userId);

}
