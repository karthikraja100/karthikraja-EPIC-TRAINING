package TestSample;
interface camera{
	void capture();
}
interface musicplayer{
	void playmusic();
}
class Smartphone implements camera,musicplayer{

	@Override
	public void playmusic() {
		// TODO Auto-generated method stub
		System.out.println("Photo Captured");
	}

	@Override
	public void capture() {
		// TODO Auto-generated method stub
		System.out.println("Music plays");
	}
	
}
public class MultipleInheritanceDemo {
	public static void main(String[]args) {
	Smartphone s =new Smartphone();
	s.playmusic();
	s.capture();
	}
}
