package retos;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ParentesisBalanceados {

    public static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        boolean balanced = true;

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty() || stack.pop() != '(') {
                    balanced = false;
                    break;
                } 
            } else if (c == ']') {
                if (stack.isEmpty() || stack.pop() != '[') {
                    balanced = false;
                    break;
                }
            } else if (c == '}'){
                if (stack.isEmpty() || stack.pop() != '{') {
                    balanced = false;
                    break;
                }
            }
        }
        if (!stack.isEmpty())
            balanced = false;

        return balanced;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String s = sc.nextLine();

            System.out.println(isBalanced(s) ? "YES" : "NO");
        }
        sc.close();
    }
}
