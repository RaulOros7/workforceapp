package com.workforceapp.mapper;

import ch.qos.logback.core.model.ComponentModel;
import com.workforceapp.dto.EmployeeRequestDTO;
import com.workforceapp.dto.EmployeeResponseDTO;
import com.workforceapp.model.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    Employee toEntity(EmployeeRequestDTO dto);
    EmployeeResponseDTO toDTO(Employee employee);

}
