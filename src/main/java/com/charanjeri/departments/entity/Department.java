package com.charanjeri.departments.entity;

import com.charanjeri.departments.annotations.PasswordInput;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private Boolean isActive;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private String deptEmail;

    private Long employeeCount;

    private String deptSite;

    private java.math.BigDecimal budget;

    private Integer RepresentativePrimeNumber;

    private String password;

}
