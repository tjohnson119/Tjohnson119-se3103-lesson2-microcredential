package test;

public class InstanceVsStatic {
	
	public static void main(String[] args) {
		var sum = Something.add(3, 4); // Accessing static method without an instance
		System.out.println("Sum: " + sum);
		
		Something.value = 100; // Accessing static variable without an instance
		System.out.println("Static value: " + Something.value);
		Something o1 = new Something(5);
		var r1 = o1.getCountSquared();
		System.out.println("Count squared from o1: " + r1);
		Something o2 = new Something(10);
		var r2 = o2.getCountSquared();
		System.out.println("Count squared from o2: " + r2);

	}

}

class Something {
	int count; // instance variable
	static int value; // static variable

	public Something(int count) {
		this.count = count;
		value++;
	}

	public int getCountSquared() {
		return count * count;
	}

	public static int add(int n1, int n2) {
		return n1 + n2;
	}
}
