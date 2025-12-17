package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.CustomerDTO;
import com.example.project3.Model.Account;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Repository.AccountRepository;
import com.example.project3.Repository.AuthRepository;
import com.example.project3.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AuthRepository authRepository;
    private final AccountRepository accountRepository;

    public List<Customer> getCustomers (Integer userId) {
       User user = authRepository.findUserById(userId);
       if (user == null) {
            throw new ApiException("Customer not found");
       }

       if (customerRepository.findAll().isEmpty()) {
            throw new ApiException("No customers found");
       }
       return customerRepository.findAll();
    }


    public void addCustomer (CustomerDTO customerDTO) {

        Customer customer = new Customer();
        User user = new User();

        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        customerDTO.setRole("CUSTOMER");

        user.setRole(customerDTO.getRole());
        user.setName(customerDTO.getName());
        user.setUsername(customerDTO.getUsername());
        user.setEmail(customerDTO.getEmail());

        String hash = new BCryptPasswordEncoder().encode(customerDTO.getPassword());
        user.setPassword(hash);

        user.setCustomer(customer);
        customer.setUser(user);

        authRepository.save(user);
        customerRepository.save(customer);
    }


    public void updateCustomer (Integer customerId, CustomerDTO customerDTO) {
        Customer oldCustomer = customerRepository.findCustomerById(customerId);
        if (oldCustomer == null) {
            throw new ApiException("Customer not found");
        }

        oldCustomer.setPhoneNumber(customerDTO.getPhoneNumber());
        customerDTO.setRole("CUSTOMER");


        User user = new User();
        user.setName(customerDTO.getName());
        user.setUsername(customerDTO.getUsername());
        user.setEmail(customerDTO.getEmail());

        String hash = new BCryptPasswordEncoder().encode(customerDTO.getPassword());
        user.setPassword(hash);

        authRepository.save(user);

        customerRepository.save(oldCustomer);
    }


    public void deleteCustomer (Integer customerId) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        customerRepository.delete(customer);
    }


    public void deposit (Integer customerId, Integer accountId, Integer amount) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountById(accountId);
        if (account == null) {
            throw new ApiException("Account not found");
        }

        if (!account.getCustomer().equals(customer)) {
            throw new ApiException("The account doesn't belong to this user");
        }

        if (account.getIsActive().equals(false)) {
            throw new ApiException("Account must be active to deposit");
        }

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }


    public void withdraw (Integer customerId, Integer accountId, Integer amount) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        Account account = accountRepository.findAccountById(accountId);
        if (account == null) {
            throw new ApiException("Account not found");
        }

        if (!account.getCustomer().equals(customer)) {
            throw new ApiException("The account doesn't belong to this user");
        }

        if (account.getIsActive().equals(false)) {
            throw new ApiException("Account must be active to deposit");
        }

        if (amount > account.getBalance()) {
            throw new ApiException("Customer doesn't have enough money to withdraw");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }


    public void transfer (Integer customerId, Integer senderAccountId, Integer receiverAccountId, Integer amount) {
        Customer customer = customerRepository.findCustomerById(customerId);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        //check sender account
        Account sender = accountRepository.findAccountById(senderAccountId);
        if (sender == null) {
            throw new ApiException("Account not found");
        }
        //check if sender account belong to customer
        if (!sender.getCustomer().equals(customer)) {
            throw new ApiException("Sender account doesn't belong to this customer");
        }
        //check receiver account
        Account receiver = accountRepository.findAccountById(receiverAccountId);
        if (receiver == null) {
            throw new ApiException("Account not found");
        }
        //check if the accounts are active
        if (sender.getIsActive().equals(false)) {
            throw new ApiException("Sender account must be active to deposit");
        }
        if (receiver.getIsActive().equals(false)) {
            throw new ApiException("Receiver account must be active to deposit");
        }
        if (amount < 0) {
            throw new ApiException("Amount must be more than 0");
        }
        //check sender balance
        if (amount > sender.getBalance()) {
            throw new ApiException("Customer doesn't have enough money to withdraw");
        }

        sender.setBalance(sender.getBalance() - amount);
        accountRepository.save(sender);

        receiver.setBalance(receiver.getBalance() + amount);
        accountRepository.save(receiver);

    }

}
