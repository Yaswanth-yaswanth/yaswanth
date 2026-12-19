package yaswanthh;
//
//public class Demo1 {
//	static void display() {
//		System.out.println("Welcome to methods");
//	}
//	public static void main(String[] args) {
//		display();
//	}
//
//}
//public class Demo1 {
//	static void display(int a,int b) {
//		int sum=a+b;
//		System.out.println(sum);
//	}
//	public static void main(String[] args) {
//		display(10,20);
//	}
//}
//public class Demo1 {
//	static int display(int a,int b) {
//		int sum=a+b;
//		return sum;
//	}
//	public static void main(String[] args) {
//		int f=display(10,20);
//		System.out.println(f);
//		System.out.println(f);
//	}
//}
//public class Demo1{
//	static int display() {
//		int a=10;
//		int b=10;
//		int sum=a+b;
//		return sum;
//		
//	}
//	public static void main(String[] args) {
//		int f=display();
//		System.out.println(f);
//	}
//}
//class A{
//	void run() {
//		System.out.println("running");
//	}
//}
//class B extends A{
//	void stop() {
//		System.out.println("stopped");
//	}
//}
//class C extends B{
//	void dance() {
//		System.out.println("dancing");
//	}
//}
//public class Demo1{
//	public static void main(String[] args) {
//		C c=new C();
//		c.run();
//		c.stop();
//		c.dance();
//	}
//}
class Animal {
	void eat() {
		System.out.println("eating");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("barking");
	}
}
class Cat extends Animal{
	void sing() {
		System.out.println("singing");
	}
}
public class Demo1{
	public static void main(String[] args) {
		Dog d=new Dog();
		d.bark();
		Cat c=new Cat();
		c.sing();
		
		
		
		
		
		
	}
}