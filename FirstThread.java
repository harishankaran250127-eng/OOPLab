package Exp8;

class MyThread1 extends Thread {
	public void run() {
		System.out.println("Thread is running");
	}
}
public class FirstThread {
	public static void main(String[] args) {
		MyThread1 t=new MyThread1();
		t.start();
	}
}
