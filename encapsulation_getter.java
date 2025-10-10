package string;
class Bankcanara
{
private int MinimumBalance=2500;
public int getMinimumBalance()
{
return MinimumBalance;  
}
}
class encapsulation_getter {
public static void main(String[] args){
Bankcanara bb=new Bankcanara();
int min=bb.getMinimumBalance();
System.out.println(min);
}
}
