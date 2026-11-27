// Online Java Compiler (Editor)
// Write and run Java online using this editor.


import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your input: ");
        String input = sc.nextLine();

        int answer = longestValidParentheses(input);

        System.out.println("Answer: " + answer);

        sc.close();
    }

    public static int longestValidParentheses(String input) {

        int open = 0;
        int close= 0;
        int count =  0;

        // L - R
        for (int i=0; i<input.length(); i++) {

            if (input.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                count = Math.max(count, open + close);
            } 
            else if (close > open) {
                open = 0;
                close = 0;
            }
        }

        // R - L
        open=0;   
        close=0;

        for (int i = input.length()-1; i>=0; i--) {

            if (input.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }

            if (open == close) {
                count = Math.max(count, open + close);
            } 
            else if (open > close) {
                open = 0;
                close = 0;
            }
        }

        return count;
    }
}
