package jp.co.sss.crud.application.service;

public class LoginBean {
	
	private Integer employeeId;
	
	private String password;
	
	private Integer authentification;

	public Integer getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Integer employeeId) {
		this.employeeId = employeeId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Integer getAuthentification() {
		return authentification;
	}

	public void setAuthentification(Integer authentification) {
		this.authentification = authentification;
	}

	@Override
	public String toString() {
		return "LoginBean [employeeId=" + employeeId + ", password=" + password + ", authentification="
				+ authentification + "]";
	}
	
}
