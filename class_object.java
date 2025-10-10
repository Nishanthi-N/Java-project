package string;
class Student {
    int id;
    String name;

   void display()
   {
       System.out.println("ID: " + id);
       System.out.println("Name: " + name);
   }
}
class class_object
{
   public static void main(String[] args)
{
Student ram=new Student();

      
       ram.id = 101;
       ram.name = "Ram kumar";

       ram.display();  
   }
}

