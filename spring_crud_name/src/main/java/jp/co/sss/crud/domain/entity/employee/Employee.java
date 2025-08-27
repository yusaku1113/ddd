package jp.co.sss.crud.domain.entity.employee;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jp.co.sss.crud.domain.entity.user.Authority;
import jp.co.sss.crud.domain.entity.user.Password;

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
	private Date birthday;

	@Column
	private Authority authority;

}
