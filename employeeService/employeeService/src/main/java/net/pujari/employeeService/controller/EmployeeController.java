package net.pujari.employeeService.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.pujari.employeeService.dto.APIResponseDto;
import net.pujari.employeeService.dto.EmployeeDto;
import net.pujari.employeeService.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    @PostMapping
    ResponseEntity<EmployeeDto> saveEmp(@RequestBody EmployeeDto employeeDto){
        EmployeeDto employeeDto1 = employeeService.saveEmp(employeeDto);
        return new ResponseEntity<>(employeeDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity<APIResponseDto> getEmp(@PathVariable Long id){
        APIResponseDto employeeDto = employeeService.getEmp(id);
        return ResponseEntity.ok(employeeDto);
    }
}
