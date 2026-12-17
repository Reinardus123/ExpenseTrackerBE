package ExpenseTracker.Expense.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AuthRequest {

    @NotBlank(message = "Username cannot be empty")
    @Size(min = 5, max = 30, message ="Username must be at least 5 character")
    private String username;

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 5, max = 30, message = "Password must be at least 5 characters")
    private String password;


}
