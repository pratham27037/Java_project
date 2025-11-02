package Gib.Thread;

class mythread extends Thread{
    @Override
    public void run() {
        System.out.println("thread is called");
    }
}

public class Thread1 {

    public static void main(String[] args) {
        Thread thread = new mythread();
        thread.start();

        Thread thread2 = new Thread(()->{
            System.out.println("thread 2 is running");
        });

        thread2.start();
    }
}
