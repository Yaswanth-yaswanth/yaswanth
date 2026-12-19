  package yaswanthh;
class Animall{
	void sound() {
		System.out.println("Animal makes sounds");
	}
}
class Dogg extends Animall{
		@Override
		void sound() {
			System.out.println("Dog barked");
		}
	}
class Catt extends Animall{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}
public class runtime{
	public static void main(String[] args) {
		Animall a;
		a=new Dogg();
		a.sound();
		a=new Catt();
		a.sound();
	}
}
	
