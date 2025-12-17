package com.example.project3.DTO;

import com.example.project3.Model.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class CustomerDTO {


    @Column(nullable = false, length = 10)
    @NotNull(message = "Username Cannot be empty")
    @Size(min = 4, max = 10, message = "Username length must be between 4 and 10")
    private String username;

    @Column(nullable = false, length = 20)
    @NotNull(message = "Password cannot be empty")
    @Size(min = 6, message = "Password length must be at lest 6")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$", message = "Password must be at least 6 characters and contain letters and numbers")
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

    @Column(nullable = false, length = 15)
    @NotNull(message = "Phone number cannot be empty")
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must start with 05 and be 10 digits")
    private String phoneNumber;


}
