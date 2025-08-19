package jp.co.sss.crud.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.crud.domain.entity.department.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}
