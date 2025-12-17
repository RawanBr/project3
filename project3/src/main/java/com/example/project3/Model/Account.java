package com.example.project3.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String accountNumber;

    @Column(nullable = false)
    @NotNull(message = "Balance cannot be empty")
    @PositiveOrZero(message = "Balance must be positive or zere")
    private Integer balance;

    @Column(nullable = false)
    private Boolean isActive = false;

    @ManyToOne
    @JsonIgnore
    private Customer customer;
}
