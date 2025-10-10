package string;
class Student1 {
	   static int id;
	   static String name;

	    static void display() {
	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	    }
	}

	// Main class
public class static_class	 {
	    public static void main(String[] args) {
	       Student1.id=101;
	       Student1.name="Anitha";
	       Student1.display();
	    }
	}

 


