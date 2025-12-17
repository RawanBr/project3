package com.example.project3.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class EmployeeDTO {
    @Column(nullable = false, length = 10)
    @NotNull(message = "Username Cannot be empty")
    @Size(min = 4, max = 10, message = "Username length must be between 4 and 10")
    private String username;

    @Column(nullable = false, length = 20)
    @NotNull(message = "Password cannot be empty")
    @Size(min = 6, message = "Password length must be at lest 6")
    private String password;

    @Column(nullable = false, length = 20)
    @NotNull(message = "Name cannot be empty")
    @Size(min = 2, max = 20, message = "name length must be between 2 and 20")
    private String name;

    @Column(nullable = false, unique = true, length = 50)
    @NotNull(message = "Email cannot empty")
    @Email(message = "Email format must be right")
    private String email;

    @Column(nullable = false, length = 10)
    @Pattern(regexp = "^(CUSTOMER|EMPLOYEE|ADMIN)$")
    private String role;

    @Column(nullable = false, length = 50)
    @NotNull(message = "Position cannot be empty")
    private String position;

    @Column(nullable = false)
    @NotNull(message = "Salary cannot be empty")
    @Positive(message = "Salary must be a positive number")
    private Integer salary;
}
