package com.example.demo.Validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class GmailValidator implements ConstraintValidator<GmailOnly,String>{

	@Override
	public boolean isValid(String email, ConstraintValidatorContext cvc)
	{
		if (email == null) return false;
		return email.toLowerCase().endsWith("@gmail.com");
	}
}
