package com.office;

public class MainClass {

	public static void main(String[] args) {
		
		/*
		Calculator calculator = new Calculator();
		
		calculator.doOperate(20, 10, new AddCal()); //30
		calculator.doOperate(20, 10, new SubCal()); //10
		calculator.doOperate(20, 10, new MulCal()); //200
		calculator.doOperate(20, 10, new DivCal()); //2
		*/
		
		new Assembler().execute();
		
	}

}
