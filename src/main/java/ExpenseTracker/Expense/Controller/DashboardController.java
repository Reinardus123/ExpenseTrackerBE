package ExpenseTracker.Expense.Controller;

import ExpenseTracker.Expense.Entity.User;
import ExpenseTracker.Expense.Response.DashboardSummaryResponse;
import ExpenseTracker.Expense.Service.DashboardService;
import ExpenseTracker.Expense.Util.FindAuthenticationUser;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name="Expense summary REST API Endpoints",description = "Calculate remaining balance")
public class DashboardController {

    private final DashboardService dashboardService;
    private final FindAuthenticationUser findAuthenticationUser;

    public DashboardController(DashboardService dashboardService, FindAuthenticationUser findAuthenticationUser) {
        this.dashboardService = dashboardService;
        this.findAuthenticationUser = findAuthenticationUser;
    }

    public ResponseEntity<DashboardSummaryResponse> getDashboardSummary(){
        User user = findAuthenticationUser.getAuthentication();

        Long userId = user.getUserId();

        DashboardSummaryResponse response = dashboardService.DashboardSummary(userId);

        return ResponseEntity.ok(response);
    }
}
