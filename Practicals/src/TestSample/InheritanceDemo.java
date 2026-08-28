package TestSample;
interface A{
	void methodA();	
}
interface B{
	void methodB();	
}
class Multipleinhetitence implements A,B{

	@Override
	public void methodB() {
		// TODO Auto-generated method stub
		System.out.println("Method B from Interface B");
	}

	@Override
	public void methodA() {
		// TODO Auto-generated method stub
		System.out.println("Method A from Interface A");
	}
	
}
public class InheritanceDemo {
	public static void main(String[]a) {
		Multipleinhetitence mb = new Multipleinhetitence();
		mb.methodA();
		mb.methodB();
	}

}
