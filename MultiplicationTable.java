package Projects.Day6;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int no=sc.nextInt();
        for (int i=1;i<=10;i++){
            System.out.println(no + " x " + i + " = " + (no * i));
        }
    }
}
