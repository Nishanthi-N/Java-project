package data_structure;

import java.util.Stack;

public class search {

	public static void main(String[] args) {
		Stack<String>stack= new Stack<>();
		stack.push("apple");
		stack.push("banana");
		stack.push("mango");
		stack.push("orange");
		String searchElement="orange";
		int position=stack.search(searchElement);
		if(position !=-1){
			System.out.println(searchElement +" found at top:"+position);
		}else{
			System.out.println(searchElement+"not found in stack");
		}

	}

}
