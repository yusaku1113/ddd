package jp.co.sss.crud.domain.entity.employee;

import java.util.Objects;

public class EmployeeName {
	
	private final String name;
	
	public EmployeeName(String name) {
		if(name.isBlank())
			throw new IllegalArgumentException("名前は必須です。");
		this.name=name;
	}

	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployeeName other = (EmployeeName) obj;
		return Objects.equals(name, other.name);
	}
}
