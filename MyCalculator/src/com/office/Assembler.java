package com.office;

public class Assembler {

	AddCal addCal;
	SubCal subCal;
	MulCal mulCal;
	DivCal divCal;
	Calculator calculator;
	
	public Assembler() {
		addCal = new AddCal();
		subCal = new SubCal();
		mulCal = new MulCal();
		divCal = new DivCal();
		calculator = new Calculator();
	}
	
	public void execute() {
		calculator.doOperate(20, 10, addCal);
		calculator.doOperate(20, 10, subCal);
		calculator.doOperate(20, 10, mulCal);
		calculator.doOperate(20, 10, divCal);
	}
	
	
}
