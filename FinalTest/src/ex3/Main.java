package ex3;

import java.util.Scanner;
import java.util.Stack;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Nhập số nguyên không âm: ");
        int num;
        do {
            num = sc.nextInt();
            if (num<0){
                System.out.println("Số không hợp lệ. Vui lòng nhập lại.");
            }
        }while (num < 0);

        if (num == 0){
            System.out.println(0);
        }else {
            Stack<Integer> stack = new Stack<>();
            while (num != 0){
                stack.push(num%2);
                num = num/2;
            }
            StringBuilder result = new StringBuilder();
            int size = stack.size();
            for (int i=0; i<size; i++){
                result.append(stack.pop());
            }
            System.out.println(result);
        }
    }

}
