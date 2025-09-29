package com.multi.c_loop;

public class Exec01 {
    public static void main(String[] args) {
        // 0부터 9까지 출력하기
        // 시작값, 조건식, 증감식
        System.out.println("============ 문제 1 =======================");
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
        System.out.println("============ 문제 2 =======================");
        // [문제2] 별 ★ 을 3번 출력하기 (가로로)
        for (int i = 0; i < 3; i++) {
            System.out.print("*");
        }
        // while(조건식)  조건식 이 true 일때 반복함,

//        while (true){
//            System.out.println("반값습니다");
//        }
        System.out.println("============ 문제 3 =======================");
//      [문제3] while문으로 1부터 5까지 출력하기
        int j = 1;
        while (j > 5) {
            System.out.println(j + " 값 출력");
        }
        System.out.println("============ 문제 4 =======================");
        // [문제4] 3부터 11까지 홀수만 더하기 (for문 이용)
// 더한값 출력
        int sum = 0;
        for (int s = 3; s <= 11; s++) {
            if (s % 2 != 0) {
                sum = sum + s;
            }
        }
        System.out.println("3부터 11까지 홀수만 더하기 (for문 이용)" + sum);
        System.out.println("============ 문제 5 =======================");
// [문제5] 3부터 11까지 홀수만 더하기 (+= 연산자 활용)
        int sum1 = 0;
        for (int a = 3; a <= 11; a++) {
            if(a%2 != 0){
                sum1 +=  a;
            }
        }
        System.out.println("3부터 11까지 홀수만 더하기 (+= 연산자 활용)" + sum1);
// [문제6] while문으로 3부터 11까지 홀수만 더하기
        int jj = 3;
        int sum2 = 0;
        while( jj > 11){
            if(j%2 != 0){
                sum2 += j;
            }
        }
        System.out.println("while문으로 3부터 11까지 홀수만 더하기" + sum1);
// [문제7] 0부터 100 미만까지 짝수 출력하고, 짝수 개수 세기

        int count = 0;
        for( int i = 0 ; i < 100 ; i++){
            if (i % 2 == 0){
                System.out.println(i);
                count++;
            }
        }
        System.out.println("0부터 100 미만까지 짝수 출력하고, 짝수 개수 세기" + count);
// [문제8] 0부터 99까지 출력하되, 3의 배수는 건너뛰기


// [문제9] 1부터 숫자를 더하다가 합계가 100 이상이 되면 멈추기
// 단, 5의 배수는 제외하고 더한다.

        int sum3 = 0;
        int w = 0;
        while(true){
            ++w;
            System.out.println("1부터 카운트" + w);
            if (w % 5 == 0) continue;
            sum3 += w;
            if (sum3 > 100) break;

        }
        System.out.println("1부터 숫자를 더하다가 합계가 100 이상이 되면 멈추기" + sum3);
// [문제10] 100부터 1까지 프린트!
        for (int z=100 ; z < 0 ; z--) {
            System.out.println(z);
        }
// [문제11] 1부터 100까지 중 2씩 증가하면서 프린트!
        for (int q = 1 ; q < 100 ;  ) {
            System.out.println(q);
            q= q*2;
        }
    }
}
