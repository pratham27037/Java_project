package Gib.Thread;

class threadclass implements Runnable{

    @Override
    public void run() {
        System.out.println("thread is called");
    }
}

public class Thread2 {

    public static void main(String[] args) {
        threadclass thread = new threadclass();

        Thread t1 = new Thread(thread);
        System.out.println(t1.getName());
         t1.start();
    }
}
