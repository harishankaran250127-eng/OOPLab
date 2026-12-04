package Exp8;

class MyThread3 extends Thread {
	static int turn=0;
	int id;
	MyThread3(String name,int id) {
		super(name);
		this.id=id; 
	}
	public void run() {
		for(int i=0;i<5;i++) {
			synchronized(MyThread3.class) {
				while(turn!=id) {
					try {
						MyThread3.class.wait();
					}catch(InterruptedException e) {
						return;
					}
				}
				System.out.println(getName());
				turn=1-id;
				MyThread3.class.notifyAll();
			}
		}
	}
}
public class MultipleThread {
	public static void main(String[] args) {
		new MyThread3("Thread A",0).start();
		new MyThread3("Thread B",1).start();
	}
}
