package TestSample;
class TableThread extends Thread{
	private int num;
	public TableThread(int num) {
		this.num=num;
	}
	public void run() {
		for (int i=1;i<=10;i++) {
			System.out.println(num+"X"+i+"="+num*i);
		}
	}
}
public class MultiThread {
	public static void main(String[]a) {
		TableThread t1 = new TableThread(2);
		TableThread t2 = new TableThread(8);
		TableThread t3 = new TableThread(5);
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.MAX_PRIORITY);
		t3.setPriority(Thread.NORM_PRIORITY);
		t1.start();
		t2.start();
		t3.start();
	}

}


