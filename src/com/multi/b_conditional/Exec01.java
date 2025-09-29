package com.multi.b_conditional;

import java.util.Scanner;

public class Exec01 {

    public void method01() {
        // 사용자에게 키보드로 정수를 입력 받아 점수별로 등급을 나눠서 점수와 등급을 출력하는 메소드
//90점 이상은 A등급
//90점 미만 80점 이상은 B등급
//80점 미만 70점 이상은 C등급
//70점 미만 60점 이상은 D등급
//60점 미만은 F등급

        System.out.println(" 점수 입력 : ");
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if(score >= 90) {
            System.out.println(" A 등급입니다");
        }else if(score >= 80) {
            System.out.println(" B 등급입니다");
        }else if(score >= 70) {
            System.out.println(" C 등급입니다");
        }else if(score >= 60) {
            System.out.println(" D 등급입니다");
        }else {
            System.out.println(" F 등급입니다");
        }
    }

}
