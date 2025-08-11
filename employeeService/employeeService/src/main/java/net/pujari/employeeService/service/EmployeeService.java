package net.pujari.employeeService.service;

import net.pujari.employeeService.dto.APIResponseDto;
import net.pujari.employeeService.dto.EmployeeDto;

public interface EmployeeService {

    EmployeeDto saveEmp(EmployeeDto employeeDto);

    APIResponseDto getEmp(Long id);
}
