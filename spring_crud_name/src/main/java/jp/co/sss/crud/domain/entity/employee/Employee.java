package jp.co.sss.crud.domain.entity.employeea;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee")
public class Employee {
	@Id
	private EmployeeId empId;

	@Column
	private Password empPass;

	@Column
	private EmployeeName empName;

	@Column
	private Gender gender;

	@Column
	private Address address;

	@Column
	private Birthday birthday;

	@Column
	private Authority authority;

}
