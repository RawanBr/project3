package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTO.CustomerDTO;
import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/get")
    public ResponseEntity<?> getAccounts (@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(accountService.getAccounts(user.getId()));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAccount (@AuthenticationPrincipal User user, @RequestBody @Valid Account account) {
        accountService.addAccount(user.getId(), account);
        return ResponseEntity.status(200).body(new ApiResponse("Account added successfully"));
    }


    @PutMapping("/update/{accountId}")
    public ResponseEntity<?> updateAccount (@AuthenticationPrincipal User user, @PathVariable Integer accountId,@RequestBody @Valid Account account) {
        accountService.updatedAccount(user.getId(), accountId, account);
        return ResponseEntity.status(200).body(new ApiResponse("Account updated successfully"));
    }


    @DeleteMapping("/delete/{accountId}")
    public ResponseEntity<?> deleteAccount (@AuthenticationPrincipal User user, @PathVariable Integer accountId) {
        accountService.deleteAccount(user.getId(), accountId);
        return ResponseEntity.status(200).body(new ApiResponse("Account deleted successfully"));
    }


    @GetMapping("/get-my-account")
    public ResponseEntity<?> getAccountById (@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(accountService.getAccountByCustomer(user.getId()));
    }
}

