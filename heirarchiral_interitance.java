package string;
class bankstate{
	void displaybankname(){
		System.out.println("welcome to SBI");
	}
}
class savingsaccount extends bankstate
{
	void savingfeatures(){
		{
			System.out.println("daily transaction allowed");
		}
	}
}
class currentaccount extends bankstate
{
	void currentfeatures(){
		{
			System.out.println("low interest rate");
		}
	}
}


public class heirarchiral_interitance {
public static void main(String[] args) {
		savingsaccount s=new savingsaccount();
		s.displaybankname();
		s.savingfeatures();
		currentaccount c=new currentaccount();
		c.displaybankname();
		c.currentfeatures();
		
	}

}
