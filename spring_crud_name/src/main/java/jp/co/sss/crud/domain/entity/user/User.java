package jp.co.sss.crud.domain.entity.user;

import jp.co.sss.crud.domain.entity.employee.EmployeeId;

public class User {
	
	private final UserId userId;
	private final EmailAddress emailAddreess;
	private final Password password;
	private final Authority authority;
	private final EmployeeId employeeId;
	
	public boolean login(EmailAddress emailAddress, Password password) {
		
	}
	
}
