package com.multi.b_conditional;

import javax.swing.*;

public class Exec02 {
    public void method01() {
        int okCount = 0;
        int noCount = 0;
        int etcCount = 0;
        for (int i = 0 ; i < 5 ; i++) {
            String data = JOptionPane.showInputDialog("ok)긍정,  no) 부정 , etc )기타 ");
            switch (data){
                case "ok" :
                    okCount++;
                    break;
                case "no" :
                    noCount++;
                    break;
                case "etc" :
                    etcCount++;
                    break;
            }
        }

        System.out.println(okCount);

    }
}
