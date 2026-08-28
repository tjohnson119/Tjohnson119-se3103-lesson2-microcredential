package test;

import java.util.ArrayList;
import java.util.Stack;

public class ArrayListStackDemo {

	public static void main(String[] args) {
		ArrayList<Integer> array = new ArrayList<>();
		array.add(3);
		array.add(5);
		array.add(7);
		array.add(9);
		array.add(11);
		System.out.println("ArrayList elements: " + array);
		System.out.println("Size of ArrayList: " + array.size());
		System.out.println("Element at index 2: " + array.get(2));

		for (int i = 0; i < array.size(); i++) {
			System.out.println("Element at index: " + i + ": " + array.get(i));
		}
		array.remove(2); // remove

		// enhanced for loop
		for (var num : array) {
			System.out.println("Element: " + num);
		}

		// stack demonstration
		Stack<String> stack = new Stack<>();
		stack.push("First");
		stack.push("Second");
		stack.push("Third");
		System.out.println("Stack elements: " + stack);
		stack.pop();
		System.out.println("Stack elements: " + stack);


	}
}
