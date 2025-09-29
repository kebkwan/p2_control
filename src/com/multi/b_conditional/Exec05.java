package com.multi.b_conditional;

public class Exec05 {
    public static void main(String[] args) {
        /*Switch Expression (Java 12 이상)*/
//
//    값을 반환할 수 있다. (Switch Statement는 반환 불가)
//    break 문이 필요 없다. → case 끝에서 자동 종료됨
//    각 분기에서 값을 표현식으로 반환 가능
//    yield 키워드(Java 13부터) 를 이용해서 블록 안에서도 값을 반환 가능
//    case -> 값 형태로 간결하게 작성 가능 (람다 화살표 아님)

        String grade = "B";
//Java 12 이전 문법
        int score1 = 0;
        switch(grade) {
            case "A":
                score1 = 100;
                break;
            case "B":
                int result = 100 - 20;
                score1 = result;
                break;
            default:
                score1 = 60;
        }
        System.out.println("score1: " + score1);

        int score2 = switch(grade) {
            case "A" -> 100;
            case "B" -> {
               int result = 100 - 20;
               yield result;
            }
            default -> 60;
        };
        System.out.println("score2: " + score2);

        // case가 같은 코드를 공유하는 경우
//switch expression에서는 이를 간단히 쉼표(,)를 사용하여 하나의 case로 처리가능
// 값도 반환할수있다.
        switch(grade) {
            case "A", "a" -> System.out.println("우수 회원입니다.");
            case "B", "b" -> {
                System.out.println("일반 회원입니다.");
            }
            default -> {
                System.out.println("손님입니다.");
            }
        }

        String animal = "Dog";

        String sound2 = switch (animal) {
            case "Dog" -> "Bark";
            case "Cat" -> "Meow";
            case "Cow" -> "Moo";
            case "Duck" -> "Quack";
            default -> "Unknown sound";
        };
        System.out.println("The " + animal + " makes a sound: " + sound2);

        // 바로 출력가능
        System.out.println(switch (animal) {
                    case "Dog" -> "Bark";
                    case "Cat" -> "Meow";
                    case "Cow" -> "Moo";
                    case "Duck" -> "Quack";
                    default -> "Unknown sound";
                }
        );
    }

}
