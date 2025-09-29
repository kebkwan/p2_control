package com.multi.d_add;

import javax.swing.*;
import java.util.Scanner;

public class Work05 {
    public static void main(String[] args) {

        System.out.println("생년월일은 입력하세요?");
        Scanner sc = new Scanner(System.in);
        String days = sc.nextLine();
        String lastDay = days.substring(days.length()-1);

        switch (lastDay) {
            case "1" : System.out.println(" 할인 받는 날");
            default: System.out.println(" 정가 입니다.");
        }

        String number = JOptionPane.showInputDialog("당신의 검사 번호를 입력하세요?");

        String firstNum = number.substring(0,1);
        String secondNum = number.substring(1,2);

        switch (firstNum) {
            case "1" :
            case "2" :
            case "3" :
            case "4" : {
                System.out.println(" 1번 건물 ");
                break;
            }
            case "5" :
            case "6" :
            case "7" :
            case "8" : {
                System.out.println(" 2번 건물 ");
                break;
            }
            default: {
                System.out.println(" 첫번째 자리는 1 ~ 8 까지 유효합니다. ");
            }
        }

        switch (secondNum) {
            case "1" : {
                System.out.println(" 1번 검사실 ");
                break;
            }
            case "2" : {
                System.out.println(" 2번 검사실 ");
                break;
            }
            case "3" : {
                System.out.println(" 3번 검사실 ");
                break;
            }
            case "4" : {
                System.out.println(" 4번 건물 ");
                break;
            }
            default: {
                System.out.println(" 두번째 자리는 1 ~ 4 까지 유효합니다. ");
            }
        }

        String work = JOptionPane.showInputDialog("당신이 지금하지 싶은 일은?");

        System.out.println(switch (work) {
                    case "운동" -> "헬스장";
                    case "식사" -> "음식점";
                    case "휴식" -> "집으로";
                    case "공부" -> "학원";
                    default -> "Unknown";
                }
        );

    }
}
