package com.ai.wk4.lab2;

public class Interest {

	private double principal;
	private double rate;
	private int time;
	
	// Constructor
	public Interest(double principal, double rate, int time) {
		// Validate principal, rate, and time in one line
		if (principal <= 0 || rate <= 0 || time <= 0) {
			throw new IllegalArgumentException("Principal, rate, and time must be positive values.");
			}
		//Double values for principal and rate, int for time validation
		if (!(principal == (int) principal) && !(rate == (int) rate) && !(
				 time == (int) time)) {
			throw new IllegalArgumentException("Principal and rate must be double values, time must be an integer value.");
		}
		
		// Validate rate range
		if (rate < 0 || rate > 100) {
			throw new IllegalArgumentException("Rate must be between 0 and 100.");
		}
		
		// Don't allow string values
		if (Double.isNaN(principal) || Double.isNaN(rate) || Integer.toString(time).matches(".*[a-zA-Z]+.*")) {
			throw new IllegalArgumentException("Principal and rate must be numeric values, time must be an integer value.");
		}
		
		// If all validations pass, initialize
		this.principal = principal;
		this.rate = rate;
		this.time = time;
		
	}
	
	// Method to calculate simple interest
	public double calculateSimpleInterest() {
		return (principal * rate * time) / 100;
	}
	
	// Method to calculate compound interest
	public double calculateCompoundInterest(int n) {
		return principal * Math.pow((1 + (rate / (n * 100))), n * time) - principal;
	}
	
	//method overloading with double and Big Decimal values
	public double calculateCompoundInterest(double n) {
		return principal * Math.pow((1 + (rate / (n * 100))), n * time) - principal;
	}
	
	// Getters
	public double getPrincipal() {
		return principal;
	}
	
	public double getRate() {
		return rate;
	}
	public int getTime() {
		return time;
	}
	
}
