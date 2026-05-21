package btvn.it211_ss7_ex1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/payment")
    public String makePayment(@RequestParam String accountNumber, @RequestParam double amount) {
        boolean result = transactionService.processPayment(accountNumber, amount);

        if (result) {
            return "Thanh toán thành công cho tài khoản: " + accountNumber;
        }
        return "Thanh toán thất bại";
    }
}
