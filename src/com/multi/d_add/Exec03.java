package com.multi.d_add;

import java.util.Scanner;

public class Exec03 {
    public static void main(String[] args) {
        // 인기투표만들기 - 반복문 사용, 그만 입력해서 종료

//    투표할 후보 이름을 입력하세요 (제니, 사나, 카리나, 안유진 중 선택) 또는 '그만'을 입력해 종료:
//    제니
//    제니에게 투표했습니다!
//    투표할 후보 이름을 입력하세요 (제니, 사나, 카리나, 안유진 중 선택) 또는 '그만'을 입력해 종료:
//    사나
//    사나에게 투표했습니다!
//    투표할 후보 이름을 입력하세요 (제니, 사나, 카리나, 안유진 중 선택) 또는 '그만'을 입력해 종료:
//    제니
//    제니에게 투표했습니다!
//    투표할 후보 이름을 입력하세요 (제니, 사나, 카리나, 안유진 중 선택) 또는 '그만'을 입력해 종료:
//    그만
//

//    출력결과
//    최종 득표 결과:
//    제니: 2표
//    사나: 1표
//    카리나: 0표
//    안유진: 0표
//    총 득표수: 3표
//    가장 많은 표를 받은 후보: 제니
//
        int jenny = 0;
        int sara = 0;
        int karyna = 0;
        int aneujin = 0;
        int count = 0;
        int max = 0;
        String maxName = "";

        while(true){
            System.out.println("투표할 후보 이름을 입력하세요 (제니, 사나, 카리나, 안유진 중 선택)");
            System.out.println("또는 '그만'을 입력해 종료");
            Scanner sc = new Scanner(System.in);
            String str = sc.nextLine();

            if (str.equals("그만")) break;

            if(str.equals("제니")) {
                jenny++;
                count++;
                System.out.println(" 제니에게 투표했습니다 :" + jenny);
                if(max < jenny) {
                    max = jenny;
                    maxName = str;
                }
            }else if(str.equals("사나")) {
                sara++;
                count++;
                System.out.println("사라에게 투표했습니다  :" + sara);
                if(max < sara) {
                    max = sara;
                    maxName = str;
                }
            }else if(str.equals("카리나")) {
                karyna++;
                count++;
                System.out.println("카리나에게 투표했습니다 :" + karyna);
                if(max < karyna) {
                    max = karyna;
                    maxName = str;
                }
            }else if(str.equals("안유진")) {
                aneujin++;
                count++;
                System.out.println("안유진에게 투표했습니다. :" + aneujin);
                if(max < aneujin) {
                    max = aneujin;
                    maxName = str;
                }
            }else System.out.println("다시 입력하세요 (제니, 사나, 카리나, 안유진 중 선택)");

        };
        System.out.println("총 득표수는 :" + count);
        System.out.println("최종 제니 득표수는 :" + jenny);
        System.out.println("최종 사나 득표수는 :" + sara);
        System.out.println("최종 카리나 득표수는 :" + karyna);
        System.out.println("최종 안유진 득표수는 :" + aneujin);
        System.out.println("최종 우승자는 :" + maxName);
    }
}
