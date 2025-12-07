package com.workforceapp.service;

import com.workforceapp.dto.EmployeeRequestDTO;
import com.workforceapp.dto.EmployeeResponseDTO;
import com.workforceapp.exception.EmployeeNotFoundException;
import com.workforceapp.mapper.EmployeeMapper;
import com.workforceapp.model.Employee;
import com.workforceapp.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {
        Employee employee = employeeMapper.toEntity(dto);
        employee.setActive(true);
        employeeRepository.save(employee);

        return employeeMapper.toDTO(employee);
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toDTO)
                .toList();
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        return employeeMapper.toDTO(employee);
    }


    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // MapStruct face update elegant (MAPSTRUCT MERGE)
        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());

        employeeRepository.save(employee);

        return employeeMapper.toDTO(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
