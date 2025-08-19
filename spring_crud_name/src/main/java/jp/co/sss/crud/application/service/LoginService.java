package jp.co.sss.crud.application.service;

import org.springframework.stereotype.Service;

import jp.co.sss.crud.domain.entity.Employee;
import jp.co.sss.crud.infrastructure.repository.EmployeeRepository;

@Service
public class LoginService {
	
	private final EmployeeRepository employeeRepository;
	
	
	LoginService(EmployeeRepository employeeRepository){
		this.employeeRepository=employeeRepository;
	}
	
	public Employee login(LoginBean loginBean) {
		
	}
}
