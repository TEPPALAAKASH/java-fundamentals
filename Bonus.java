package com.javafundamental;

public class Bonus {
	int eid;
	String ename;
	double esal;

	public static void main(String[] args) {
		System.out.println("******employeee1 details********");
		Bonus emp1= new Bonus();
		emp1.eid = 04;
		emp1.ename = "nivas";
		emp1.esal = 60000;
           emp1.emp();
           emp1.bonus();
          
           
           System.out.println("******employeee2 details********");
           Bonus emp2= new Bonus();
   		emp2.eid = 116;
   		emp2.ename = "sravya";
   		emp2.esal = 90000;
              emp2.emp();
              emp2.bonus();
	}
	

	public void emp() {
		 
		System.out.println("employee ID="+eid);
		System.out.println("employee name="+ename);
		System.out.println("employee salary="+esal);
		
		

	}
	void bonus() {
		double bonuss= esal + (esal*0.2);
		System.out.println("after bonus="+bonuss);
		
	}

}
