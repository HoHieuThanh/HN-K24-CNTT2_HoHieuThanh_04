package ex1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Nhập số lượng sinh viên: ");
        int n;
        do {
            n = sc.nextInt();
            sc.nextLine();
            if (n<=0){
                System.out.println("Số lượng sinh viên không hợp lệ. Vui lòng nhập lại.");
            }
        }while (n <= 0);

        String input;
        List<String> list = new ArrayList<>();
        System.out.println("Nhập tên các sinh viên: ");
        for (int i=0; i<n; i++){
            input = sc.nextLine();
            if(!list.contains(input)){
                list.add(input);
            }
        }

        int maxLength = 0;
        String nameMaxLength = "";
        for (String name: list){
            if(name.length() > maxLength){
                maxLength = name.length();
                nameMaxLength = name;
            }
        }
        System.out.println("Longest name: "+nameMaxLength);

        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).compareToIgnoreCase(list.get(j + 1)) > 0) {
                    String temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        System.out.println("Sorted list: " + list);


        int count =0;
        for (String name: list){
            if (!name.isEmpty() && name.toLowerCase().charAt(0) == 'a') {
                count++;
            }
        }
        System.out.println("Number of name starting with A: "+ count);

    }
}
