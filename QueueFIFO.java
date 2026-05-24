import java.util.LinkedList;
import java.util.Queue;

public class QueueFIFO {
    public static void main (String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        //Enqueue 8 data integer
        System.out.println("Proses ENQUEUE:");
        int[] data = {10, 20, 30, 40, 50, 60, 70, 80};

        for (int nilai : data) {
            queue.offer(nilai);
            System.out.println("Enqueue : " + nilai);
        }

        // Isi queue sebelum dequeue
        System.out.println("\nIsi Queue Sebelum DEQUEUE:");
        System.out.println(queue);

        // Proses dequeue
        System.out.println("\nProses DEQUEUE:");
        int dequeue1 = queue.poll();
        System.out.println("Data keluar : " + dequeue1);

        int dequeue2 = queue.poll();
        System.out.println("Data keluar : " + dequeue2);

        // Isi queue sesudah dequeue
        System.out.println("\nIsi Queue Sesudah DEQUEUE:");
        System.out.println(queue);
    }
}