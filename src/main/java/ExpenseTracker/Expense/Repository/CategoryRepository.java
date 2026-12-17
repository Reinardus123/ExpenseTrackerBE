package ExpenseTracker.Expense.Repository;

import ExpenseTracker.Expense.Entity.Category;
import ExpenseTracker.Expense.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {


    Optional<Category> findByCategoryNameAndUser(String categoryName, User user);
}
