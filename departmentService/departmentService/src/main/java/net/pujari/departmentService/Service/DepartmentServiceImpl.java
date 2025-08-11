package net.pujari.departmentService.Service;

import lombok.AllArgsConstructor;
import net.pujari.departmentService.Dto.DepartmentDto;
import net.pujari.departmentService.Dto.DepartmentMapper;
import net.pujari.departmentService.Entity.Department;
import net.pujari.departmentService.Repository.DepartmentRepo;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepo departmentRepo;

    @Override
    public DepartmentDto saveDept(DepartmentDto departmentDto) {
        Department Dept = DepartmentMapper.MAPPER.toDepartment(departmentDto);
        Department savedDept = departmentRepo.save(Dept);
        return DepartmentMapper.MAPPER.toDepartmentDto(savedDept);
    }

    @Override
    public DepartmentDto getDept(String departmentCode) {
        Department dept = departmentRepo.findByDepartmentCode(departmentCode);
        return DepartmentMapper.MAPPER.toDepartmentDto(dept);
    }
}
