package ex2;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Nhập số lượng phần tử: ");
        int n;
        do {
            n = sc.nextInt();
            if (n<=0){
                System.out.println("Số lượng phần tử không hợp lệ. Vui lòng nhập lại.");
            }
        }while (n <= 0);

        int[] arr = new int[n];
        System.out.println("Nhập các phần tử số nguyên: ");
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        Map<Integer, Integer> map = new TreeMap<>();
        int count;
        for (int value: arr){
            count = 0;
            for (int i=0; i<n; i++){
                if (value == arr[i]){
                    count++;
                }
            }
            if (!map.containsKey(value)){
                map.put(value, count);
            }
        }
        int maxV = 0;
        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            System.out.println(entry.getKey() + " xuất hiện: " + entry.getValue() + " lần");
            if (entry.getValue() > maxV) {
                maxV = entry.getValue();
            }
        }

        System.out.print("Số xuất hiện nhiều nhất: ");
        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            if (entry.getValue() == maxV){
                System.out.print(entry.getKey() + "(" + entry.getValue() + " lần) " );
            }
        }
    }
}
