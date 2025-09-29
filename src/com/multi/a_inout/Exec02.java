package com.multi.a_inout;

import javax.swing.*;

public class Exec02 {
    public static void main(String[] args) {

        String hour = JOptionPane.showInputDialog("지금 몇시인가요?");

        System.out.println( hour);

        JOptionPane.showMessageDialog(null,hour+"시 입니다");

        int hour2 = Integer.parseInt(hour);

    }
}
