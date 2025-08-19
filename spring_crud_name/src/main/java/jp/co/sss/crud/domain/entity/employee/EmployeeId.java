package jp.co.sss.crud.domain.entity.employee;

import java.util.Objects;

public class EmployeeId {
	
	private final Integer employeeId;
	
	public EmployeeId(Integer employeeId) {
		if(employeeId==null) throw new IllegalArgumentException("IDは必須");
		this.employeeId = employeeId;
	}
	
	public Integer getEmployeeId() {
		return employeeId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(employeeId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeId other = (EmployeeId) obj;
		return Objects.equals(employeeId, other.employeeId);
	}
	
	
}
