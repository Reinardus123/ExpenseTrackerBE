package ExpenseTracker.Expense.Controller;

import ExpenseTracker.Expense.Entity.User;
import ExpenseTracker.Expense.Request.AuthRequest;
import ExpenseTracker.Expense.Response.AuthResponse;
import ExpenseTracker.Expense.Service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication REST API Endpoints", description = "Operations register and login")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(summary = "Register a user", description = "Create a new user")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public void register(@Valid @RequestBody AuthRequest authRequest) throws Exception {
        authService.register(authRequest);
    }

    @Operation(summary = "User login", description = "User login")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest authRequest) {
        return authService.login(authRequest);
    }
}
