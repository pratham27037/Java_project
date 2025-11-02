package Gib.Thread.producerConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResources {
    private Queue<Integer> sharedbuffer;
    private int buffersize;

    SharedResources(int bufferSize){
        sharedbuffer = new LinkedList<>();
        this.buffersize = bufferSize;
    }

    public synchronized void Producer(int i) throws Exception{
        if(sharedbuffer.size()==buffersize){
            System.out.println("shared resource full waiting for consumer");
            wait();
        }
        sharedbuffer.add(i);
        System.out.println("item produced: " + i);
        notify();
    }

    public synchronized void Consumer() throws Exception{
        if(sharedbuffer.isEmpty()){
            System.out.println("shared resources empty waiting for producer");
            wait();
        }
        int item = sharedbuffer.poll();
        System.out.println("item consumed: "+ item);
        notify();
    }
}
