package btvn.it211_ss7_ex1;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public boolean processPayment(String accountNumber, double amount) {
        // Chỉ còn lại logic nghiệp vụ cốt lõi
        System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản " + accountNumber);

        // Giả lập thời gian xử lý giao dịch
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return true;
    }
}
