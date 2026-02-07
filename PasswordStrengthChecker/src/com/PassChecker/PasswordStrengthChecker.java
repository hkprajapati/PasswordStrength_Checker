package com.PassChecker;
import java.util.Scanner;
public class PasswordStrengthChecker {
	   //Function for password strength check
	public static String checkPasswordStrength(String password) {
		int strength = 0;
		StringBuilder feedback = new StringBuilder();
		   //Length check
		if(password.length()>= 9) {
			strength++;
		}
		else {
			feedback.append("Password should be at lease 9 characters long.\n");
		}
		   //uppercase letter check
		if(password.matches(".*[A-Z].*")) {
			strength++;
		}
		else {
			feedback.append("Password should be contain at least one uppercase letter.\n");
		}
		
		   //Lowercase letter check
		if(password.matches(".*[a-z].*")) {
			strength++;
		}
		else {
			feedback.append("Password should be contain at least ane lowercase letter.\n");
		}
		   //Digit check
		if(password.matches(".*[0-9].*")) {
			strength++;
		}
		else {
			feedback.append("Password should be contain at lease one Digit.\n");
		}
		   //Special character check
		if(password.matches(".*[!@#$%^&*()\\-+].*")) {
			strength++;
		}
		else {
			feedback.append("Password should contain at least one special character.\n");
		}
			
			//Final Strength Evaluation
			if(strength==5) {
				return"Strong Password";
			}else if (strength>=3) {
					return "Moderate Password\n" +feedback.toString();
			}else {
						return "Week Password\n" +feedback.toString();
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Password: ");
		String userPassword = sc.nextLine();
		String result = checkPasswordStrength(userPassword);
		System.out.println(result);
		sc.close();
		// TODO Auto-generated method stub
		}

}
