package com.multi.c_loop;

import javax.swing.*;

public class Exec02 {
    public static void main(String[] args) {
        while(true) {
            String choice  = JOptionPane.showInputDialog("계속 하실껀가요 ? y) yes   , n) no");

            if(choice.equals("n")|| choice.equals("no")){
                System.out.println("프로그램을 종료합니다.");
                break;
            }
        }
    }
}
