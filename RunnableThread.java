package Exp8;

class Task1 implements Runnable {
	public void run() {
		for (int i=0;i<3;i++) {
			System.out.println("Runnable Thread 1");
			synchronized(RunnableThread.lock) {
				RunnableThread.lock.notifyAll();
				try {
					if(i<2) {
						RunnableThread.lock.wait();
					}
				}catch(InterruptedException e) {
					return;
					}
				}
			}
		}
	}
class Task2 implements Runnable {
	public void run() {
		for (int i=0;i<3;i++) {
			synchronized(RunnableThread.lock) {
				System.out.println("Runnable Thread 2");
				RunnableThread.lock.notifyAll();
				try {
					if(i<2) {
						RunnableThread.lock.wait();
					}
				}catch (InterruptedException e) {
					return;
				}
			}
		}
	}
}
public class RunnableThread {
	static final Object lock=new Object();
	public static void main(String[] args) {
		new Thread(new Task1()).start();
		new Thread(new Task2()).start();
	}
}
