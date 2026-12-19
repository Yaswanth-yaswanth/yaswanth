package yaswanthh;

	class AA{
		void run() {
			System.out.println("running");
		}
	}
	class BB extends AA{
		void stop() {
			System.out.println("stopped");
		}
	}
	class C extends BB{
		void dance() {
			System.out.println("dancing");
		}
	}
	public class multilevel{
		public static void main(String[] args) {
		C c=new C();
		c.run();
		c.stop();
		c.dance();
		
		}
	}


