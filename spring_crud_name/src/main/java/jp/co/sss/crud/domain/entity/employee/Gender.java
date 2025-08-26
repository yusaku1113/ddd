package jp.co.sss.crud.domain.entity.employee;

import java.util.Objects;

public class Gender {
	private final String gender;
	
	public Gender(String gender) {
		if(!isValid(gender)) {
			throw new IllegalArgumentException("性別は「男性」または、「女性」のみです。");
		}
		this.gender=gender;
	}
	
	public boolean isValid(String gender) {
		if(gender.equals("男性")||gender.equals("女性"))
			return true;
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hash(gender);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Gender other = (Gender) obj;
		return Objects.equals(gender, other.gender);
	}
	
}
