package com.session14_btth1.service;

import com.session14_btth1.entity.Account;
import com.session14_btth1.entity.TransactionLog;
import com.session14_btth1.repository.AccountRepository;
import com.session14_btth1.repository.TransactionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BankingService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Transactional
    public void transferMoney(Long fromId, Long toId, double amount) {
        // 1. Kiểm tra tài khoản tồn tại
        Account fromAccount = accountRepository.findById(fromId);
        Account toAccount = accountRepository.findById(toId);

        if (fromAccount == null || toAccount == null) {
            throw new RuntimeException("One or both accounts do not exist");
        }

        // 2. Kiểm tra balance đủ tiền
        if (fromAccount.getBalance() < amount) {
            saveLog(fromId, toId, amount, TransactionLog.TransactionStatus.FAILED);
            throw new RuntimeException("Insufficient balance");
        }

        // 3. Trừ tiền from
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        accountRepository.update(fromAccount);

        // 4. Giả lập lỗi để thử nghiệm rollback (Bước 4)
        if (amount == 9999) { // Ước lệ giá trị này để gây lỗi
            throw new RuntimeException("Simulated error for rollback testing!");
        }

        // 5. Cộng tiền to
        toAccount.setBalance(toAccount.getBalance() + amount);
        accountRepository.update(toAccount);

        // 6. Lưu log transaction thành công
        saveLog(fromId, toId, amount, TransactionLog.TransactionStatus.SUCCESS);
    }

    private void saveLog(Long fromId, Long toId, double amount, TransactionLog.TransactionStatus status) {
        TransactionLog log = TransactionLog.builder()
                .fromAccountId(fromId)
                .toAccountId(toId)
                .amount(amount)
                .status(status)
                .createdAt(LocalDateTime.now())
                .build();
        transactionLogRepository.save(log);
    }

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<TransactionLog> getAllLogs() {
        return transactionLogRepository.findAll();
    }

    @Transactional
    public void createAccount(String name, double balance) {
        Account account = Account.builder()
                .ownerName(name)
                .balance(balance)
                .build();
        accountRepository.save(account);
    }

    @Transactional
    public void testFirstLevelCache(Long id) {
        System.out.println("--- Testing First-Level Cache ---");
        System.out.println("First call findById(" + id + "):");
        Account a1 = accountRepository.findById(id);
        
        System.out.println("Second call findById(" + id + "):");
        Account a2 = accountRepository.findById(id);
        
        System.out.println("a1 == a2: " + (a1 == a2));
        System.out.println("--- End Test ---");
    }
}
