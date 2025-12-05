package com.workforceapp.model;

import jakarta.persistence.*;
import lombok.*; // genereaza automat metodele necesare

@Builder
@Data
@Entity // marcheaza clasa Employees ca si entitate JPA
@Table(name = "employees") // seteaza numele tabelului din DB
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // primary key auto-generat
    private Long id;
    private String fullName;
    @Column(unique = true) // email-ul trebuie sa fie unic
    private String email;
    private String role;
    private boolean active = true; // in caz ca angajatul este activ va fi true
}
