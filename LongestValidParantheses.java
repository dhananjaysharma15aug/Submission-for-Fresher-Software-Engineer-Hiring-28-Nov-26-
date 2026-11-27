import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int count = 0;
        boolean trigger = false;

        System.out.println("enter your input");
       String input = sc.nextLine();
        
      for (int i = 0; i < input.length(); i++) {
    if (input.charAt(i) == '(') {
        trigger = true;
    } else if (input.charAt(i) == ')' && trigger) {
        count++;
        trigger = false;
    } else {
        trigger = false;
    }
}
     System.out.print(count);
    }
}
