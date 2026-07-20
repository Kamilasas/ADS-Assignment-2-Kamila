import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int op = sc.nextInt();
            if (op == 1) {
                int disk = sc.nextInt();
                deque.addFirst(disk);
            } else if (op == 2) {
                int disk = sc.nextInt();
                deque.addLast(disk);
            } else if (op == 3) {
                System.out.println(deque.pollFirst());
            } else if (op == 4) {
                System.out.println(deque.pollLast());
            }
        }
    }
}