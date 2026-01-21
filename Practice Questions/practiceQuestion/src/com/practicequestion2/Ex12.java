package com.practicequestion2;

public class Ex12 {
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Thread t1=new Thread(()->{
			for(int i=1;i<5;i++) {
				System.out.println("Thread-1 exicute");
				try {
					Thread.sleep(5000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		}
				);
		Thread t2=new Thread(()->{
			for(int i=1;i<5;i++) {
				System.out.println("Thread-2 exicute");
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		});
		t1.start();
		t2.start();
		
		
		

	}

}
