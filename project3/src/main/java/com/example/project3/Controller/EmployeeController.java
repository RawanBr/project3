package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTO.CustomerDTO;
import com.example.project3.DTO.EmployeeDTO;
import com.example.project3.Model.Customer;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;


    @GetMapping("/get")
    public ResponseEntity<?> getEmployees (@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(employeeService.getEmployees(user.getId()));
    }


    @PostMapping("/add")
    public ResponseEntity<?> addEmployee (@RequestBody @Valid EmployeeDTO employeeDTO) {
        employeeService.addEmployee(employeeDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Employee registered successfully"));
    }


    @PutMapping("/update")
    public ResponseEntity<?> updateEmployee (@AuthenticationPrincipal User user, @RequestBody @Valid EmployeeDTO employeeDTO) {
        employeeService.updateEmployee(user.getId(), employeeDTO);
        return ResponseEntity.status(200).body(new ApiResponse("Employee updated successfully"));
    }


    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteEmployee (@AuthenticationPrincipal User user) {
        employeeService.deleteEmployee(user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));
    }


    @PutMapping("/active-account/{accountId}")
    public ResponseEntity<?> activeAccount (@AuthenticationPrincipal User user, @PathVariable Integer accountId) {
        employeeService.activeAccount(user.getId(), accountId);
        return ResponseEntity.status(200).body(new ApiResponse("Account activated successfully"));
    }

    @PutMapping("/block-account/{accountId}")
    public ResponseEntity<?> blockAccount (@AuthenticationPrincipal User user, @PathVariable Integer accountId) {
        employeeService.blockAccount(user.getId(), accountId);
        return ResponseEntity.status(200).body(new ApiResponse("Account blocked successfully"));
    }
}
