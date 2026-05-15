package com.canteen.service;


import com.canteen.entity.TransactionHistory;
import com.canteen.entity.Wallet;
import com.canteen.repository.TransactionHistoryRepository;
import com.canteen.repository.WalletRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Propagation;
import java.math.BigDecimal;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;

    @Transactional
    public void transferMoney (Long fromWalletId, Long toWalletId, BigDecimal amount) {
        Wallet fromWallet = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví gửi"));
        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));
        walletRepository.save(fromWallet);

        if(true) {
            throw new RuntimeException("Loi He Thong!");
        }

        Wallet toWallet = walletRepository.findById(toWalletId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ví nhận"));
        toWallet.setBalance(toWallet.getBalance().add(amount));
        walletRepository.save(toWallet);
    }

    public void saveTransaction(TransactionHistory history) {
        // ĐÚNG: TransactionHistory đi với transactionHistoryRepository
        transactionHistoryRepository.save(history);
    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("Lưu log vào DB: " + message);
        // Logic lưu vào bảng SystemLog
    }

}
