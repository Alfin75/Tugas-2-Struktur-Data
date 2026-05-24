import java.util.Stack;

public class StackLIFO {
    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        // Push 8 data integer
        System.out.println("Proses PUSH:");
        int[] data = {10, 20, 30, 40, 50, 60, 70, 80};

        for (int nilai : data) {
            stack.push(nilai);
            System.out.println("Push : " + nilai);
        }

        // Isi stack sebelum pop
        System.out.println("\nIsi Stack Sebelum POP:");
        System.out.println(stack);

        // Proses pop
        System.out.println("\nProses POP:");
        int pop1 = stack.pop();
        System.out.println("Data keluar : " + pop1);

        int pop2 = stack.pop();
        System.out.println("Data keluar : " + pop2);

        // Isi stack sesudah pop
        System.out.println("\nIsi Stack Sesudah POP:");
        System.out.println(stack);
    }
}
