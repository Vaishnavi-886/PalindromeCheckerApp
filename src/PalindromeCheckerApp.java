import java.util.*;

public class PalindromeCheckerApp {

    // 🔹 UC1 - Welcome Message
    public static void welcomeMessage() {
        System.out.println("Welcome to Palindrome Checker App");
    }

    // 🔹 UC2 - Hardcoded Palindrome
    public static void hardcodedCheck() {
        String str = "madam";
        if (str.equals(new StringBuilder(str).reverse().toString())) {
            System.out.println(str + " is a Palindrome");
        } else {
            System.out.println(str + " is NOT a Palindrome");
        }
    }

    // 🔹 UC3 - Using String Reverse
    public static boolean checkUsingReverse(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        return str.equals(reversed);
    }

    // 🔹 UC4 - Character Array Method
    public static boolean checkUsingCharArray(String str) {
        char[] arr = str.toCharArray();
        int start = 0, end = arr.length - 1;

        while (start < end) {
            if (arr[start] != arr[end]) return false;
            start++;
            end--;
        }
        return true;
    }

    // 🔹 UC5 - Stack Based
    public static boolean checkUsingStack(String str) {
        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            stack.push(c);
        }

        for (char c : str.toCharArray()) {
            if (c != stack.pop()) return false;
        }
        return true;
    }

    // 🔹 UC6 - Queue + Stack
    public static boolean checkUsingQueueStack(String str) {
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            queue.add(c);
            stack.push(c);
        }

        while (!queue.isEmpty()) {
            if (!queue.poll().equals(stack.pop())) return false;
        }
        return true;
    }

    // 🔹 UC7 - Deque Optimized
    public static boolean checkUsingDeque(String str) {
        Deque<Character> deque = new LinkedList<>();

        for (char c : str.toCharArray()) {
            deque.add(c);
        }

        while (deque.size() > 1) {
            if (deque.pollFirst() != deque.pollLast()) return false;
        }
        return true;
    }

    // 🔹 UC8 - Linked List Based
    public static boolean checkUsingLinkedList(String str) {
        LinkedList<Character> list = new LinkedList<>();

        for (char c : str.toCharArray()) {
            list.add(c);
        }

        while (list.size() > 1) {
            if (!list.removeFirst().equals(list.removeLast())) return false;
        }
        return true;
    }

    // 🔹 UC9 - Recursive Method
    public static boolean checkRecursive(String str, int start, int end) {
        if (start >= end) return true;
        if (str.charAt(start) != str.charAt(end)) return false;
        return checkRecursive(str, start + 1, end - 1);
    }

    // 🔹 UC10 - Ignore Case & Spaces
    public static boolean checkIgnoreCaseSpaces(String str) {
        str = str.replaceAll("\\s+", "").toLowerCase();
        return checkUsingCharArray(str);
    }

    // 🔹 UC11 - Object-Oriented Service
    static class PalindromeService {
        public boolean isPalindrome(String str) {
            return checkUsingCharArray(str);
        }
    }

    // 🔹 UC12 - Strategy Pattern
    interface PalindromeStrategy {
        boolean check(String str);
    }

    static class ReverseStrategy implements PalindromeStrategy {
        public boolean check(String str) {
            return checkUsingReverse(str);
        }
    }

    static class StackStrategy implements PalindromeStrategy {
        public boolean check(String str) {
            return checkUsingStack(str);
        }
    }

    // 🔹 UC13 - Performance Comparison
    public static void performanceTest(String str) {
        long start, end;

        start = System.nanoTime();
        checkUsingReverse(str);
        end = System.nanoTime();
        System.out.println("Reverse Time: " + (end - start));

        start = System.nanoTime();
        checkUsingCharArray(str);
        end = System.nanoTime();
        System.out.println("CharArray Time: " + (end - start));

        start = System.nanoTime();
        checkUsingStack(str);
        end = System.nanoTime();
        System.out.println("Stack Time: " + (end - start));
    }

    // 🔥 MAIN METHOD (Test all UCs)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        welcomeMessage();

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.println("UC3: " + checkUsingReverse(input));
        System.out.println("UC4: " + checkUsingCharArray(input));
        System.out.println("UC5: " + checkUsingStack(input));
        System.out.println("UC6: " + checkUsingQueueStack(input));
        System.out.println("UC7: " + checkUsingDeque(input));
        System.out.println("UC8: " + checkUsingLinkedList(input));
        System.out.println("UC9: " + checkRecursive(input, 0, input.length() - 1));
        System.out.println("UC10: " + checkIgnoreCaseSpaces(input));

        PalindromeService service = new PalindromeService();
        System.out.println("UC11 (OOP): " + service.isPalindrome(input));

        PalindromeStrategy strategy = new ReverseStrategy();
        System.out.println("UC12 (Strategy): " + strategy.check(input));

        System.out.println("UC13 Performance:");
        performanceTest(input);

        sc.close();
    }
}