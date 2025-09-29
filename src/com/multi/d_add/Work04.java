package com.multi.d_add;

import java.util.Date;

public class Work04 {
    public static void main(String[] args) {

        // 현재 시각(Date 기본 생성) : 컴퓨터의 시간
        Date today = new Date();
        System.out.println(today);
        System.out.println(today.getHours());
        if (today.getHours() < 11) {
            System.out.println("굿 모닝");
        }else if (today.getHours() < 15) {
            System.out.println("굿 애프터눈");
        }else if (today.getHours() < 19) {
            System.out.println("굿 이브닝");
        }else {
            System.out.println("굿 나이트");
        }

        int month = today.getMonth() + 1;
        switch (month) {
            case 2: {
                System.out.println("28일까지");
                break;
            }
            case 4:
            case 6:
            case 9:
            case 11: {
                System.out.println("30일 까지");
                break;
            }
            default: {
                System.out.println("31일 까지");
            }
        }
        
        int day = today.getDate();
        
        if (day == 0 || day == 6) {
            System.out.println("토, 일은 쉬~~~~~~~자");
        } else {
            System.out.println("열~~심히 공부하자"); 
        }



    }

}
