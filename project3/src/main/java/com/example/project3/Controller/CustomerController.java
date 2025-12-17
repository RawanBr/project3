package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTO.CustomerDTO;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/get")
    public ResponseEntity<?> getCustomers (@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(customerService.getCustomers(user.getId()));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCustomer (@RequestBody @Valid CustomerDTO customerDTO) {
        customerService.addCustomer(customerDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Customer registered successfully"));
    }


    @PutMapping("/update")
    public ResponseEntity<?> updateCustomer (@AuthenticationPrincipal User user, @RequestBody @Valid CustomerDTO customerDTO) {
        customerService.updateCustomer(user.getId(), customerDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Customer updated successfully"));
    }


    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCustomer (@AuthenticationPrincipal User user) {
        customerService.deleteCustomer(user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("Customer deleted successfully"));
    }


    @PutMapping("/deposit/{accountId}/{amount}")
    public ResponseEntity<?> deposit (@AuthenticationPrincipal User user, @PathVariable Integer accountId, @PathVariable Integer amount) {
        customerService.deposit(user.getId(), accountId, amount);
        return ResponseEntity.status(200).body(new ApiResponse("Deposit made successfully"));
    }

    @PutMapping("/withdraw/{accountId}/{amount}")
    public ResponseEntity<?> withdraw (@AuthenticationPrincipal User user, @PathVariable Integer accountId, @PathVariable Integer amount) {
        customerService.withdraw(user.getId(), accountId, amount);
        return ResponseEntity.status(200).body(new ApiResponse("withdraw made successfully"));
    }

@PutMapping("/transfer/{senderAccountId}/{receiverAccountId}/{amount}")
    public ResponseEntity<?> transfer (@AuthenticationPrincipal User user, @PathVariable Integer senderAccountId, @PathVariable Integer receiverAccountId, @PathVariable Integer amount) {
        customerService.transfer(user.getId(), senderAccountId, receiverAccountId, amount);
        return ResponseEntity.status(200).body(new ApiResponse("Transfer made successfully"));
    }
}
