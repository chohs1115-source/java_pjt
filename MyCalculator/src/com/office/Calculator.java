package com.office;

public class Calculator {
	
	// DI 방식
	public void doOperate(int n1, int n2, IOperator iOperator) {
		iOperator.operate(n1, n2);
	}	
	
	/* 내가 객체 직접 생성
	public void AddCal(int n1, int n2) {
		
		IOperator operator = new AddCal();
		operator.operate(n1, n2);
	}
	
	public void SubCal(int n1, int n2) {
		
		IOperator operator = new SubCal();
		operator.operate(n1, n2);
	}

	public void MulCal(int n1, int n2) {
	
		IOperator operator = new MulCal();
		operator.operate(n1, n2);
	}

	public void DivCal(int n1, int n2) {
	
		IOperator operator = new DivCal();
		operator.operate(n1, n2);
	*/
	
}
