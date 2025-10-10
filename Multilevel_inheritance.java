package string;
class grandfather
{
	void land(){
		System.out.println("have own 5 acres land");
	}
}
class mother extends grandfather
{
	void house(){
		System.out.println("have an 2bhk house ");
	}
}
class daughter extends mother
{
	void car(){
		System.out.println("have own audi car");
	}
}


		
public class Multilevel_inheritance {

	public static void main(String[] args) {
		daughter o=new daughter();
		o.car();
		o.house();
		o.land();

	}

}
