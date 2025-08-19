package jp.co.sss.crud.domain.entity.employee;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Objects;

public class Password {

	private final String hashedPassword;
	
	public Password(String rawPassword) {
		if(rawPassword==null||rawPassword.length()<8) {
			throw new IllegalArgumentException("パスワードは8文字以上必要です");
		}
		this.hashedPassword = hash(rawPassword);
	}
	
	private String hash(String raw) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			byte[] hashedBytes = md.digest(raw.getBytes());
			return Base64.getEncoder().encodeToString(hashedBytes);
		}catch(NoSuchAlgorithmException e) {
			throw new RuntimeException("ハッシュ化に失敗しました", e);
		}
	}
	
	public String getHashedPassword() {
		return hashedPassword;
	}

	@Override
	public int hashCode() {
		return Objects.hash(hashedPassword);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Password other = (Password) obj;
		return Objects.equals(hashedPassword, other.hashedPassword);
	}
	
	public boolean matches(String rawPassword) {
		return hashedPassword.equals(hash(rawPassword));
	}
}
