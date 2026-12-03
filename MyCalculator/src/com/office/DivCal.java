package com.office;

public class DivCal implements IOperator {

	private void divCal(int n1, int n2) {
		int result = n1 / n2;
		System.out.println("result: " + result);
	}

	@Override
	public void operate(int n1, int n2) {
		divCal(n1, n2);
		
	}
	
}
