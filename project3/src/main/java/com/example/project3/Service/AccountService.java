package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import com.example.project3.Model.Employee;
import com.example.project3.Repository.AccountRepository;
import com.example.project3.Repository.CustomerRepository;
import com.example.project3.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;


    public List<Account> getAccounts (Integer employeeId) {
        Employee employee = employeeRepository.findEmployeeById(employeeId);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }
        if (accountRepository.findAll().isEmpty()) {
            throw new ApiException("No accounts found");
        }
        return accountRepository.findAll();
    }


    public void addAccount (Integer customerId, Account account) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }

        account.setIsActive(false);
        account.setCustomer(customer);
        accountRepository.save(account);
    }


    public void updatedAccount (Integer customerId, Integer accountId, Account account) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }

        Account oldAccount = accountRepository.findAccountById(accountId);
        if (oldAccount == null) {
            throw new ApiException("Account not found");
        }

        if (!oldAccount.getCustomer().getId().equals(customerId)) {
            throw new ApiException("The account doesn't belong to this customers");
        }

        oldAccount.setAccountNumber(account.getAccountNumber());
        oldAccount.setBalance(account.getBalance());

        accountRepository.save(oldAccount);
    }


    public void deleteAccount (Integer customerId, Integer accountId) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountById(accountId);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        accountRepository.delete(account);
    }


    public List<Account> getAccountByCustomer (Integer customerId) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }

        List<Account> account = accountRepository.findAllByCustomer(customer);
        if (account == null) {
            throw new ApiException("No accounts found");
        }

        return account;
    }
}
