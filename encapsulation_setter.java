package string;
class Bank
{
private int minimumBalance=2500;
public void setMinimumBalance(int value)
   {
   this.minimumBalance=value;
   System.out.println(minimumBalance);
   }
}
class encapsulation_setter {
public static void main(String[] args) {
Bank bb=new Bank();
bb.setMinimumBalance(10000);
}
}

