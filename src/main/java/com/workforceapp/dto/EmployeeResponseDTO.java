package com.workforceapp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponseDTO {

    private Long id;
    private String fullName;
    private String email;
    private String  role;

}
