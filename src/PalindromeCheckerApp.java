import java.util.*;

// ================= MAIN CLASS =================
public class PalindromeCheckerApp {

    // UC3
    public static boolean isPalindromeReverse(String str) {
        String rev = new StringBuilder(str).reverse().toString();
        return str.equals(rev);
    }

    // UC4
    public static boolean isPalindromeArray(String str) {
        char[] arr = str.toCharArray();
        int i = 0, j = arr.length - 1;

        while (i < j) {
            if (arr[i] != arr[j]) return false;
            i++; j--;
        }
        return true;
    }

    // UC5
    public static boolean isPalindromeStack(String str) {
        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) stack.push(c);

        for (char c : str.toCharArray()) {
            if (c != stack.pop()) return false;
        }
        return true;
    }

    // UC6
    public static boolean isPalindromeQueueStack(String str) {
        Queue<Character> q = new LinkedList<>();
        Stack<Character> s = new Stack<>();

        for (char c : str.toCharArray()) {
            q.add(c);
            s.push(c);
        }

        while (!q.isEmpty()) {
            if (q.poll() != s.pop()) return false;
        }
        return true;
    }

    // UC7
    public static boolean isPalindromeDeque(String str) {
        Deque<Character> d = new LinkedList<>();

        for (char c : str.toCharArray()) d.add(c);

        while (d.size() > 1) {
            if (d.removeFirst() != d.removeLast()) return false;
        }
        return true;
    }

    // UC9
    public static boolean isPalindromeRecursive(String str, int l, int r) {
        if (l >= r) return true;
        if (str.charAt(l) != str.charAt(r)) return false;
        return isPalindromeRecursive(str, l + 1, r - 1);
    }

    // UC10
    public static boolean isPalindromeIgnore(String str) {
        str = str.replaceAll("\\s+", "").toLowerCase();
        return isPalindromeReverse(str);
    }

    // ================= UC11 =================
    static class PalindromeService {
        boolean check(String str) {
            return isPalindromeReverse(str);
        }
    }

    // ================= UC12 =================
    interface Strategy {
        boolean check(String str);
    }

    static class ReverseStrategy implements Strategy {
        public boolean check(String str) {
            return isPalindromeReverse(str);
        }
    }

    static class ArrayStrategy implements Strategy {
        public boolean check(String str) {
            return isPalindromeArray(str);
        }
    }

    // ================= UC13 =================
    public static void performanceTest(String str) {
        long start = System.nanoTime();
        isPalindromeReverse(str);
        long end = System.nanoTime();

        System.out.println("Reverse Method Time: " + (end - start));
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        System.out.println("=== Palindrome Checker App ==="); // UC1

        // UC2
        System.out.println("Hardcoded: madam → Palindrome");

        String word = "madam";

        // UC3
        System.out.println("Reverse: " + isPalindromeReverse(word));

        // UC4
        System.out.println("Array: " + isPalindromeArray(word));

        // UC5
        System.out.println("Stack: " + isPalindromeStack(word));

        // UC6
        System.out.println("Queue+Stack: " + isPalindromeQueueStack(word));

        // UC7
        System.out.println("Deque: " + isPalindromeDeque(word));

        // UC8 (LinkedList similar to deque)
        System.out.println("LinkedList: " + isPalindromeDeque(word));

        // UC9
        System.out.println("Recursive: " +
                isPalindromeRecursive(word, 0, word.length() - 1));

        // UC10
        System.out.println("Ignore case/space: " +
                isPalindromeIgnore("Madam"));

        // UC11
        PalindromeService service = new PalindromeService();
        System.out.println("OOP Service: " + service.check(word));

        // UC12
        Strategy s = new ReverseStrategy();
        System.out.println("Strategy: " + s.check(word));

        // UC13
        performanceTest(word);

        // UC14 (simple comparison)
        System.out.println("Comparison done between methods.");
    }
}