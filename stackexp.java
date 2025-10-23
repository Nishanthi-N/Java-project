package data_structure;
import java.util.*;
public class stackexp {

	public static void main(String[] args) {
		Stack<String>stack= new Stack<>();
		stack.push("apple");
		stack.push("banana");
		stack.push("mango");
		stack.push("orange");
		System.out.println("stack:"+stack);
		System.out.println("top element(peek):"+stack.peek());
		System.out.println("popped element:"+stack.pop());
		System.out.println("is stack empty?"+stack.isEmpty());
		System.out.println("final stack:"+stack);

	}

}
