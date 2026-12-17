package ExpenseTracker.Expense.Controller;

import ExpenseTracker.Expense.Request.ExpenseRequest;
import ExpenseTracker.Expense.Response.ExpenseResponse;
import ExpenseTracker.Expense.Service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")
@Tag(name = "Expense REST API Endpoints", description = "Operations CRUD for expense")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @Operation(summary = "create new transaction", description = "create new transaction")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(value = "/createTransaction")
    public ExpenseResponse create(@Valid @RequestBody ExpenseRequest request){
        return expenseService.addExpense(request);
    }

    @Operation(summary = "Delete Transaction", description = "delete current transaction")
    @DeleteMapping(value = "/deleteTransaction/{id}")
    public ResponseEntity<Void>delete(@Valid @PathVariable long id){
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Update transaction", description = "update existing transaction")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @PutMapping(value = "/updateTransaction/{id}")
    public ExpenseResponse updateTransaction(@PathVariable long id, @Valid @RequestBody ExpenseRequest request){
        return expenseService.updateExpense(id, request);
    }

    @Operation(summary = "Get all transaction", description = "Get all transaction")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @GetMapping(value = "/getAll")
    public List<ExpenseResponse> getAllTransaction(){
        return expenseService.getAllExpense();
    }


}
