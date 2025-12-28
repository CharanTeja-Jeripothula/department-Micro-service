package com.charanjeri.departments.dto;

import com.charanjeri.departments.annotations.PasswordInput;
import com.charanjeri.departments.annotations.PrimeNumberInput;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {

    private Long id;

    @NotBlank(message = "Department title cannot be blank")
    @Size(min=3, max=100, message = "Department title must be between 3 and 100 characters")
    private String title;

    @AssertTrue(message = "Department cannot be created as inActive")
    private Boolean isActive;

    @PastOrPresent(message = "Creation time cannot be in the future")
    private LocalDateTime createdAt;

    @NotBlank(message = "Department email cannot be blank")
    @Email(message = "Please provide a valid email address for the department")
    private String deptEmail;

    @PositiveOrZero(message = "Employee count cannot be negative")
    @NotNull(message = "Employee count must be provided")
    @Max(value = 1000, message = "Employee count cannot exceed 1,000")
    private Long employeeCount;

    @URL(message = "Please provide a valid URL for the department site")
    @NotEmpty(message = "Department site URL cannot be empty")
    private String deptSite;

    @DecimalMin(value = "0.0", message = "Budget must be non-negative")
    @DecimalMax(value = "1000000000.0", message = "Budget cannot exceed 1,000,000,000")
    @Digits(integer = 10, fraction = 2, message = "Budget must be a valid monetary amount with up to 10 digits and 2 decimal places")
    private BigDecimal budget;

    @NotNull(message = "Representative prime number must be provided")
    @PrimeNumberInput(message = "Representative prime number must be a prime number")
    private Integer RepresentativePrimeNumber;

    @NotBlank(message = "Password cannot be blank")
    @PasswordInput
    private String password; // For demonstration only!


}
