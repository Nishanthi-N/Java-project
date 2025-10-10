package string;
 
class father
{
	void house(){
		System.out.println("have own 2bhk house");
	}
}
class son extends father
{
	void car(){
		System.out.println("have own audi car");
	}
}

public class singleinteriytance {

	public static void main(String[] args) {
		son o=new son();
		o.car();
		o.house();

	}

}
