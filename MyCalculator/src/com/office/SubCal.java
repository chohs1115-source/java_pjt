package com.office;

public class SubCal implements IOperator {

	private void subCal(int n1, int n2) {
		int result = n1 - n2;
		System.out.println("result: " + result);
	}

	@Override
	public void operate(int n1, int n2) {
		subCal(n1, n2);
		
	}
	
}
