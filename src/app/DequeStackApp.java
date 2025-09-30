package app;

import java.util.Deque;
import java.util.LinkedList;

public class DequeStackApp {
    public static void main(String[] args) {
        Deque<String> stack = new LinkedList<>();

        // Penggunaan offerfirst akan menambahkan ke depannya terus
        stack.offerFirst("Dandi");
        // memasukkan data paling belakang
        stack.offerLast("Cimi");
        stack.offerFirst("Java");

        //  for (var value : stack) {
        //      System.out.println(value);
        //  }

        // mengeluarkan dari belakang
        System.out.println(stack.pollLast());
        System.out.println(stack.pollLast());
        System.out.println(stack.pollLast());

        // kalo antrian
        Deque<String> queue = new LinkedList<>();

        queue.offerLast("Dand");
        queue.offerLast("Cimo");
        queue.offerLast("Moci");

        /**
        * Perbedaan antara antrian dan stack, jika stack menggunakan pollLast, sedangkan antrian menggunakan pollFirst
        **/

        System.out.println(queue.pollFirst());
        System.out.println(queue.pollFirst());
        System.out.println(queue.pollFirst());
    }
}
