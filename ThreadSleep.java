package Exp8;

class MyThread4 extends Thread {
	static int turn=0;
	int id;
	MyThread4(String name,int id){
		super(name);
		this.id=id;
	}
	public void run() {
		for(int i=0;i<5;i++) {
			synchronized(MyThread4.class) {
				while(turn!=id) {
					try {
						MyThread4.class.wait();
					}catch(InterruptedException e) {
						return;
					}
				}
				System.out.println(getName());
				turn=1-id;
				MyThread4.class.notifyAll();
			}
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				return;
			}
		}
	}
}
public class ThreadSleep {
	public static void main(String[] args) {
		new MyThread4("Thread A",0).start();
		new MyThread4("Thread B",1).start();
	} 
}
