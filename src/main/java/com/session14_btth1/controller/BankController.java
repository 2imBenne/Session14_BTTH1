package com.session14_btth1.controller;

import com.session14_btth1.service.BankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BankController {

    @Autowired
    private BankingService bankingService;

    @GetMapping("/accounts")
    public String listAccounts(Model model) {
        model.addAttribute("accounts", bankingService.getAllAccounts());
        return "accounts";
    }

    @GetMapping("/transfer")
    public String transferForm(Model model) {
        model.addAttribute("accounts", bankingService.getAllAccounts());
        return "transfer";
    }

    @PostMapping("/transfer")
    public String handleTransfer(@RequestParam Long fromId, 
                                 @RequestParam Long toId, 
                                 @RequestParam double amount, 
                                 Model model) {
        try {
            bankingService.transferMoney(fromId, toId, amount);
            return "redirect:/accounts";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("accounts", bankingService.getAllAccounts());
            return "transfer";
        }
    }

    @GetMapping("/logs")
    public String listLogs(Model model) {
        model.addAttribute("logs", bankingService.getAllLogs());
        return "logs";
    }

    @GetMapping("/test-cache/{id}")
    @ResponseBody
    public String testCache(@PathVariable Long id) {
        bankingService.testFirstLevelCache(id);
        return "Check console for SQL logs. Hibernated should only query once.";
    }
}
