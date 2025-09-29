package com.multi.b_conditional;

import java.util.Scanner;

public class Exec04 {

    public void method01() {
        /* switch문을 이용한 간단한 자판기 */
        System.out.println("=== Uni vending machine ===");
        System.out.println("  사이다   콜라   환타   바카스  생수  핫식스  ");
        System.out.println("==============================");
        System.out.print("음료를 선택해주세요 : ");

        /* 원하는 음료를 문자열로 입력받음 */

        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        int price = 0;
        switch(input) {
            case "사이다" :
                price = 1000;
                break;
            case "콜라" :
                price = 5000;
                break;
            case "바카스" :
                price = 200;
                break;
            case "생수" :
                price = 2000;
                break;
            default:
                System.out.println("잘못 선택했습니다.");
                break;
        }

        System.out.println(input+"을 선택 했습니다.");
        System.out.println(price+"을 투입하세요.");

        sc.close();
    }

    public void method02() {
        //method2()

//계절
//12 - 2 겨울
//3 - 5 봄
//6 - 8 여름
//9 - 11 가을
        String month = "12";
        String season = switch (month) {
            case "12","1","2" -> "겨울";
            case "3","4","5" -> "봄";
            case "6","7", "8" -> "여름";
            case "9","10","11" -> "겨울";
            default -> "오류";
        };
        System.out.println("The " + month + " is : " + season);
        System.out.println("=== Uni vending machine ===");
        System.out.println("  사이다   콜라   환타   바카스  생수  핫식스  ");
        System.out.println("==============================");
        System.out.print("음료를 선택해주세요 : ");
        Scanner sc = new Scanner(System.in);
        String input = sc.next();

        int price = switch(input) {
            case "사이다" -> 1000;
            case "콜라" -> 5000;
            case "바카스" -> 200;
            case "생수" -> 250;
            default -> 0;
        };



    }
}
