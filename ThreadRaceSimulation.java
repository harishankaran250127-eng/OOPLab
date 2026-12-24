package Exp8;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

class Runner implements Runnable {
	private final String name;
	private final int delay;
	private static final AtomicBoolean
	winnerDeclared=new AtomicBoolean(false);
	public Runner(String name,int delay) {
		this.name=name;
		this.delay=delay;
	}
	public static void resetRace() {
		winnerDeclared.set(false);
	}
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(name+" reaches step "+i);
			try {
				Thread.sleep(delay);
			}catch(InterruptedException e) {
				System.out.println(name+" was interrupted");
				Thread.currentThread().interrupt();
				return;
			}
		}
		System.out.println(name+" Finished");
		if(winnerDeclared.compareAndSet(false,true)) {
			System.out.println(name+" Wins the Race");
		}
	}
}
public abstract class ThreadRaceSimulation {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("--2117250020127--");
		System.out.println("V Harishankaran");
		System.out.print("Enter delay for Runner A (ms):");
		int delayA=sc.nextInt();
		System.out.print("Enter delay for Runner B (ms):");
		int delayB=sc.nextInt();
		System.out.print("Enter start delay for Runner B(ms 0 if together):");
		long startDelayB=sc.nextLong();
		Runner.resetRace();
		Thread runnerA=new Thread(new Runner("Runner A",delayA));
		Thread runnerB=new Thread(new Runner("Runner B",delayB));
		runnerA.start();
		if(startDelayB>0) {
			try {
				Thread.sleep(startDelayB);
			}catch(InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		runnerB.start();
		try {
			runnerA.join();
			runnerB.join();
		}catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
