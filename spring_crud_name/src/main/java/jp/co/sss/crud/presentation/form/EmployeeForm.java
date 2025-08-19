package jp.co.sss.crud.presentation.form;

import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class EmployeeForm {
	/** 社員ID */
	private Integer empId;

	/** パスワード */
	@NotBlank
	@Size(min = 1, max = 16)
	private String empPass;

	/** 社員名 */
	@NotBlank
	@Size(min = 1, max = 30)
	private String empName;

	/** 性別 */
	private Integer gender;

	/** 住所 */
	@NotBlank
	@Size(min = 1, max = 60)
	private String address;

	/** 生年月日 */
	@NotNull
	private Date birthday;

	/** 権限 */
	private Integer authority;

	/** 部署ID */
	private Integer deptId;


}
