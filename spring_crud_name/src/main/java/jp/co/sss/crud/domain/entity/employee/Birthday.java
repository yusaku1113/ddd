package jp.co.sss.crud.domain.entity.employee;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public class Birthday {
	
	private final LocalDate birthday;
	
	public Birthday(LocalDate birthday) {
		this.birthday=birthday;
	}
	
	public int getAge(LocalDate birthday) {
		int age;
		
		LocalDate today=LocalDate.now();
		age=Period.between(birthday,today).getYears();
		
		return age;
	}

	@Override
	public int hashCode() {
		return Objects.hash(birthday);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Birthday other = (Birthday) obj;
		return Objects.equals(birthday, other.birthday);
	}
}
