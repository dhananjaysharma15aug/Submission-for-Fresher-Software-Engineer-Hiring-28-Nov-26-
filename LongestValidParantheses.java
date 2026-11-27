// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.print("enter your input:");
        String input = sc.nextLine();

        //L - R
        int open=0;
        int close =0;
        int count = 0;
        
        for(int i=0;i<input.length();i++){
            if(input.charAt(i) == '('){
                open++;
            }else{
                close++;
            }
            if(open == close){
                count = Math.max(count,(open+close));
            }else if(close > open){
                open = close = 0;
            }
        }

          //R - L
        open =close = 0;
         for(int i=input.length()-1;i>=0;i--){
            if(input.charAt(i) == '('){
                open++;
            }else{
                close++;
            }
            if(open == close){
                count = Math.max(count,(open+close));
            }else if(close < open){
                open = close = 0;
            }
        }

      System.out.print(count);
    }
}
