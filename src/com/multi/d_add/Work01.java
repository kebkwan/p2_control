package com.multi.d_add;

import java.util.Scanner;

public class Work01 {
    public static void main(String[] args) {

        System.out.println("====== 첫번째 과제 ========");
        for (int i=0 ; i < 8 ; i++) {
            for (int j=0 ; j < 4 ; j++) {
                System.out.print("@");
            }
            System.out.println();
        }

        System.out.println("====== 두번째 과제 ========");
        for (int i=0 ; i < 8 ; i++) {
            for (int j=0 ; j < i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("====== 세번째 과제 ========");
        System.out.println("첫번째 값 입력:");
        Scanner sc = new Scanner(System.in);
        int str = Integer.parseInt(sc.nextLine());
        System.out.println("두번째 값 입력:");
        Scanner sc1 = new Scanner(System.in);
        int end = Integer.parseInt(sc1.nextLine());
        int sum = 0;
        for (int i=str ; i <= end ; i++) {
            sum += i;
        }
        System.out.println(str +"부터" + end + "의 합은 " + sum);

        System.out.println("====== 네번째 과제 ========");
        System.out.println("첫번째 값 입력:");
        Scanner sc3 = new Scanner(System.in);
        int str1 = Integer.parseInt(sc3.nextLine());
        System.out.println("두번째 값 입력:");
        Scanner sc4 = new Scanner(System.in);
        int end1 = Integer.parseInt(sc3.nextLine());
        System.out.println("점프할 값 입력:");
        Scanner sc5 = new Scanner(System.in);
        int jump = Integer.parseInt(sc5.nextLine());

        int sum1 = 0;
        for (int i=str ; i <= end ; ) {
            sum1 += i;
            i += jump;
        }
        System.out.println(str1 +"부터" + end1 + "까지 " + jump + " 점프후 합은" + sum1);

    }
}
