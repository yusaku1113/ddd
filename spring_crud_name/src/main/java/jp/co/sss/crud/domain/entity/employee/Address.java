package jp.co.sss.crud.domain.entity.employee;

import java.util.Objects;

public class Address {
	
	private final String address;
	
	public Address(String address) {
		if(address.isBlank())
			throw new IllegalArgumentException("Addressは必須です");
		this.address=address;
	}

	@Override
	public int hashCode() {
		return Objects.hash(address);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Address other = (Address) obj;
		return Objects.equals(address, other.address);
	}
}
