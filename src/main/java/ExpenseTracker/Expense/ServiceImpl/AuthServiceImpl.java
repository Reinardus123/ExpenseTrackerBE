package ExpenseTracker.Expense.ServiceImpl;

import ExpenseTracker.Expense.Entity.User;
import ExpenseTracker.Expense.Repository.UserRepository;
import ExpenseTracker.Expense.Request.AuthRequest;
import ExpenseTracker.Expense.Response.AuthResponse;
import ExpenseTracker.Expense.Service.AuthService;
import ExpenseTracker.Expense.Service.JwtService;
import io.jsonwebtoken.security.Password;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    public void register(AuthRequest input) throws Exception {
        if(userRepository.existsByUsername(input.getUsername())){
            throw new RuntimeException("Username already exists");
        }
        User user = new User();
        user.setUsername(input.getUsername());
        user.setPassword(passwordEncoder.encode(input.getPassword()));

        userRepository.save(user);
    }

    @Override
    @Transactional
    public AuthResponse login(AuthRequest input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(input.getUsername(), input.getPassword())
        );

        User user = userRepository.findByUsername(input.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Username or password incorrect"));
        String jwtToken = jwtService.generateToken(new HashMap<>(), user);

        return new AuthResponse(user.getUsername(), jwtToken);
    }


}
