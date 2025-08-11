package net.pujari.departmentService.Controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.pujari.departmentService.Dto.DepartmentDto;
import net.pujari.departmentService.Service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/department")
public class DepartmentController {

    private DepartmentService departmentService;

    @PostMapping
    ResponseEntity<DepartmentDto> saveDept(@RequestBody DepartmentDto departmentDto){
        DepartmentDto saveDept = departmentService.saveDept(departmentDto);
        return new ResponseEntity<>(saveDept, HttpStatus.CREATED);
    }

    @GetMapping("/{department-code}")
    ResponseEntity<DepartmentDto> getDept(@PathVariable("department-code") String departmentCode){
        DepartmentDto dept = departmentService.getDept(departmentCode);
        return ResponseEntity.ok(dept);
    }
}
