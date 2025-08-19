package jp.co.sss.crud.presentation.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jp.co.sss.crud.infrastructure.repository.EmployeeRepository;
import jp.co.sss.crud.presentation.form.LoginForm;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Controller
public class IndexController {
	
	
	private final EmployeeRepository employeeRepository;

	
	private final HttpSession session;

	@GetMapping("/")
	public String index(@ModelAttribute LoginForm loginForm) {
		session.invalidate();
		return "index";
	}
	
	@PostMapping("/login")
	public String login(@Validated LoginForm loginForm) {
		
	}

}
