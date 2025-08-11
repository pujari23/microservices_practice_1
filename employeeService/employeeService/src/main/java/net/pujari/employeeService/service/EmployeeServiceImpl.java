package net.pujari.employeeService.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;
import net.pujari.employeeService.dto.APIResponseDto;
import net.pujari.employeeService.dto.DepartmentDto;
import net.pujari.employeeService.dto.EmployeeDto;
import net.pujari.employeeService.dto.EmployeeMapper;
import net.pujari.employeeService.entity.Employee;
import net.pujari.employeeService.repository.EmployeeRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepo employeeRepo;

    //private WebClient webClient;

    private APIClient apiClient;

    @Override
    public EmployeeDto saveEmp(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.MAPPER.toEmployee(employeeDto);
        Employee savedEmp = employeeRepo.save(employee);
        return EmployeeMapper.MAPPER.toEmployeeDto(savedEmp);

        /*Employee employee = new Employee();
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName( employeeDto.getLastName() );
        employee.setEmail( employeeDto.getEmail() );
        employee.setDepartmentCode(employeeDto.getDepartmentCode());

        Employee savedEmp = employeeRepo.save(employee);

        EmployeeDto employeeDto1 = new EmployeeDto();
        employeeDto1.setId(employee.getId());
        employeeDto1.setFirstName( employee.getFirstName() );
        employeeDto1.setLastName( employee.getLastName() );
        employeeDto1.setEmail( employee.getEmail() );
        employeeDto1.setDepartmentCode(employee.getDepartmentCode());

        return employeeDto1;*/


    }

    @CircuitBreaker(name = "${spring.application.name}", fallbackMethod = "getDefaultMetod")
    @Override
    public APIResponseDto getEmp(Long id) {
        Employee employee = employeeRepo.findById(id).get();

        EmployeeDto employeeDto = EmployeeMapper.MAPPER.toEmployeeDto(employee);

       /* EmployeeDto employeeDto1 = new EmployeeDto();
        employeeDto1.setId(employee.getId());
        employeeDto1.setFirstName( employee.getFirstName() );
        employeeDto1.setLastName( employee.getLastName() );
        employeeDto1.setEmail( employee.getEmail() );
        employeeDto1.setDepartmentCode(employee.getDepartmentCode());*/

       /* DepartmentDto departmentDto = webClient.get()
                .uri("http://localhost:8080/api/department/" + employee.getDepartmentCode())
                .retrieve()
                .bodyToMono(DepartmentDto.class)
                .block();*/

        DepartmentDto departmentDto = apiClient.getDept(employee.getDepartmentCode());


        APIResponseDto apiResponseDto = new APIResponseDto();

        apiResponseDto.setEmployee(employeeDto);
        apiResponseDto.setDepartment(departmentDto);

        return apiResponseDto;
    }
}
