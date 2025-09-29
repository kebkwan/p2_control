package com.multi.d_add;

import java.util.Scanner;

public class Exec02 {
    public static void main(String[] args) {
        //  -----------------------------
//        1.증속 | 2.감속 | 3.중지
//-----------------------------
//  선택: 1
//  현재 속도=1
//        -----------------------------
//        1.증속 | 2.감속 | 3.중지
//-----------------------------
//  선택: 1
//  현재 속도=2
//        -----------------------------
//        1.증속 | 2.감속 | 3.중지
//-----------------------------
//  선택: 2
//  현재 속도=1
//        -----------------------------
//        1.증속 | 2.감속 | 3.중지
//-----------------------------
//  선택: 2
//  현재 속도=0
//        -----------------------------
//        1.증속 | 2.감속 | 3.중지
//-----------------------------
//  선택: 3
//  프로그램 종료


        //scanner

        // 증속일때 1증가
        // 감속일때 1감속
        // 중지 반복문 빠져나감, 프로그램 종료 출력

        int speed = 0;

        System.out.println("선택 : ");
        do {
            System.out.println("1.증속 | 2.감속 | 3.중지");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    ++speed;
                    System.out.println("현재 속도는"+ speed);
                }
                case 2 -> {
                    --speed;
                    System.out.println("현재 속도는"+ speed);
                }
                case 3 -> speed = 0;
                default -> System.out.println("선택 : ");
            };
        }while(speed != 0);
    }
}
