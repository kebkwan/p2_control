package com.multi.d_add;

import java.util.Scanner;

public class Work03 {
    public static void main(String[] args) {
        System.out.println("숫자1 입력>>");
        Scanner sc1 = new Scanner(System.in);
        int num1 = sc1.nextInt();

        System.out.println("숫자2 입력>>");
        Scanner sc2 = new Scanner(System.in);
        int num2 = sc2.nextInt();

        if (num1 > num2) {
            System.out.println("앞 숫자가 크다");
        }
        else {
            System.out.println("뒷 숫자가 크다");
        }
        System.out.println("n1 :" + num1 + " n2 :" + num2);

        System.out.println("당신이 좋아하는 과목은>>");
        Scanner sc3 = new Scanner(System.in);
        String srt = sc3.next();

        switch (srt) {
            case "자바" : {
                System.out.println("JSP로 점프");
                break;
            }
            case "파이썬" : {
                System.out.println("장고로 점프");
                break;
            }
            default:
                System.out.println("무조건 열심히!!");
        }

    }
}
