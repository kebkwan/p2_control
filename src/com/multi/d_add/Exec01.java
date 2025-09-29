package com.multi.d_add;

import javax.swing.*;
import java.util.Random;

public class Exec01 {
    public static void main(String[] args) {
         Random rand = new Random();
         int num = rand.nextInt(100) + 1;

         int noCnt = 0;
         int totCnt = 0;

         while(true) {

             String data = JOptionPane.showInputDialog("숫자를 입력하세요");
             int data2 = Integer.parseInt(data);

             totCnt++;
             if(data2 == num) {
                 System.out.println("정답입니다.");
                 break;
             }else{
                 System.out.println("정답이 아닙니다.");
                 noCnt++;

                 if(data2 > num) {
                     System.out.println("입력값이 크다");
                 }else {
                     System.out.println("입력값이 작다");
                 }
             }
         }

        System.out.println("전체횟수 : " + totCnt);
        System.out.println("틀린횟수 : " + noCnt);
    }
}
