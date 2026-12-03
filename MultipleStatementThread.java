package Exp8;

class MyThread2 extends Thread {
	public void run() {
		System.out.println("Thread:");
		for(int i=1;i<=5;i++) {
			System.out.println(i);
		}
	}
}
public class MultipleStatementThread {
	public static void main(String[] args) {
		MyThread2 t=new MyThread2();
		t.start();
	}
}
