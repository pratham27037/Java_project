package Gib.Thread.producerConsumer;

public class ProducerConsumer {

    public static void main(String[] args) {

        SharedResources sharedResources = new SharedResources(3);

        Thread produce = new Thread(() -> {
            for (int i = 0; i <= 6; i++) {
                try {
                    sharedResources.Producer(i);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread consume = new Thread(()->{
            for(int i=0;i<=6;i++){
                try {
                    sharedResources.Consumer();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        });

        produce.start();
        consume.start();
    }
}
