package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.EmployeeDTO;
import com.example.project3.Model.Account;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Repository.AccountRepository;
import com.example.project3.Repository.AuthRepository;
import com.example.project3.Repository.CustomerRepository;
import com.example.project3.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final AuthRepository authRepository;
    private final EmployeeRepository employeeRepository;
    private final AccountRepository accountRepository;


    public List<Employee> getEmployees (Integer userId) {
        User user = authRepository.findUserById(userId);
        if (user == null) {
            throw new ApiException("User not found");
        }
        if (employeeRepository.findAll().isEmpty()) {
            throw new ApiException("No Employee found");
        }
        return employeeRepository.findAll();
    }


    public void addEmployee (EmployeeDTO employeeDTO) {

        Employee employee = new Employee();
        User user = new User();

        employeeDTO.setRole("EMPLOYEE");
        employee.setPosition(employeeDTO.getPosition());
        employee.setSalary(employeeDTO.getSalary());

        user.setRole(employeeDTO.getRole());
        user.setName(employeeDTO.getName());
        user.setUsername(employeeDTO.getUsername());
        user.setEmail(employeeDTO.getEmail());

        String hash = new BCryptPasswordEncoder().encode(employeeDTO.getPassword());
        user.setPassword(hash);

        employee.setUser(user);
        user.setEmployee(employee);

        authRepository.save(user);
        employeeRepository.save(employee);
    }


    public void updateEmployee (Integer employeeId, EmployeeDTO employeeDTO) {
        Employee oldEmployee = employeeRepository.findEmployeeById(employeeId);
        if (oldEmployee == null) {
            throw new ApiException("Employee not found");
        }

        oldEmployee.setPosition(employeeDTO.getPosition());
        oldEmployee.setSalary(employeeDTO.getSalary());

        User user = new User();
        user.setName(employeeDTO.getName());
        user.setUsername(employeeDTO.getUsername());
        user.setEmail(employeeDTO.getEmail());

        String hash = new BCryptPasswordEncoder().encode(employeeDTO.getPassword());
        user.setPassword(hash);

        oldEmployee.setUser(user);
        user.setEmployee(oldEmployee);

        authRepository.save(user);
        employeeRepository.save(oldEmployee);

    }


    public void deleteEmployee (Integer employeeId) {
        Employee employee = employeeRepository.findEmployeeById(employeeId);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }
        employeeRepository.delete(employee);
    }


    public void activeAccount (Integer employeeId, Integer accountId) {
        Employee employee = employeeRepository.findEmployeeById(employeeId);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }

        Account account = accountRepository.findAccountById(accountId);
        if (account == null) {
            throw new ApiException("Account not found");
        }

        if (account.getIsActive().equals(true)) {
            throw new ApiException("Account is already active");
        }

        account.setIsActive(true);
        accountRepository.save(account);
    }


    public void blockAccount (Integer employeeId, Integer accountId) {
        Employee employee = employeeRepository.findEmployeeById(employeeId);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }

        Account account = accountRepository.findAccountById(accountId);
        if (account == null) {
            throw new ApiException("Account not found");
        }

        account.setIsActive(false);
        accountRepository.save(account);
    }

}
