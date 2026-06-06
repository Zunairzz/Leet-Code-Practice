package leetcodebasic;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter the number = " + i);
            int n = sc.nextInt();
            numbers.add(n);
        }

        System.out.println("Numbers list:" + numbers);

    }
}
