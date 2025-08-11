package net.pujari.departmentService.Service;

import net.pujari.departmentService.Dto.DepartmentDto;

public interface DepartmentService {

    DepartmentDto saveDept(DepartmentDto departmentDto);

    DepartmentDto getDept(String departmentCode);
}
