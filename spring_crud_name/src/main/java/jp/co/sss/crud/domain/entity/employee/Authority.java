package jp.co.sss.crud.domain.entity.employee;

import java.util.Objects;

public class Authority {
	
	private final String authority;
	
	public Authority(String authority) {
		if(!isValid(authority)) {
			throw new IllegalArgumentException("権限は「一般」または、「管理者」です。");
		}
		this.authority=authority;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(authority);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Authority other = (Authority) obj;
		return Objects.equals(authority, other.authority);
	}

	public boolean isValid(String authority) {
		if(authority.equals("一般")||authority.equals("管理者"))
			return true;
		return false;
	}
}
