package com.multi.d_add;

import javax.swing.*;
import java.util.Scanner;

public class Work02 {
    public static void main(String[] args) {

        System.out.println("암호를 대시오");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        if((str.equals("PASS")) || str.equals("pass")) {
            System.out.println("들어오세요");
        }else{
            System.out.println("나가세요");
        }
        System.out.println("당신이 먹고 싶은 저녁 메뉴는");
        Scanner sc1 = new Scanner(System.in);
        String str1 = sc.nextLine();

        if (str1.equals("짜장면")){
            System.out.println("중국집으로 가세요");
        }else if(str1.equals("라면")) {
            System.out.println("분식집으로 가세요");
        }else if(str1.equals("회")) {
            System.out.println("횟집으로 가세요");
        }else{
            System.out.println("그냥 안먹어요");
        }

        String data1 = JOptionPane.showInputDialog("첫번째 숫자를 입력하세요");
        int num1 = Integer.parseInt(data1);

        String data2 = JOptionPane.showInputDialog("두번째 숫자를 입력하세요");
        int num2 = Integer.parseInt(data2);

        if (num1 > num2) {
            System.out.println(num1 +"가"+ num2 + "보다 큽니다.");
            JOptionPane.showMessageDialog(null,data1 +"가"+ data2 + "보다 큽니다.");
        }else if(num1 < num2) {
            System.out.println(num2 +"가"+ num1 + "보다 큽니다.");
            JOptionPane.showMessageDialog(null,data2 +"가"+ data1 + "보다 큽니다.");
        }else {
            System.out.println(num2 +"와"+ num1 + "는 같습니다.");
            JOptionPane.showMessageDialog(null,data1 +"와"+ data2 + "는 같습니다.");
        }

        System.out.println();
        String data = JOptionPane.showInputDialog("사원번호를 입력하세요");
        if(data.charAt(0) == 'A' || data.charAt(0) == 'a') {
            System.out.println("기획부 프린트");
            JOptionPane.showMessageDialog(null,"기획부 프린트");
        } else if(data.charAt(0) == 'B' || data.charAt(0) == 'b') {
            System.out.println("총무부 프린트");
            JOptionPane.showMessageDialog(null,"총무부 프린트");
        } else if(data.charAt(0) == 'C' || data.charAt(0) == 'c') {
            System.out.println("개발부 프린트");
            JOptionPane.showMessageDialog(null,"개발부 프린트");
        } else {
            System.out.println("직원이 아닙니다.");
            JOptionPane.showMessageDialog(null,"직원이 아닙니다.");
        }

        
    }
}
