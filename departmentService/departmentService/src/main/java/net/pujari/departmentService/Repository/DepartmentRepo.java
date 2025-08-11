package net.pujari.departmentService.Repository;

import net.pujari.departmentService.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepo extends JpaRepository<Department, Long> {

    Department findByDepartmentCode(String departmentCode);
}
