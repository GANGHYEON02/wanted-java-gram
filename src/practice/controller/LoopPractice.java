package practice.controller;

import java.sql.SQLOutput;
import java.util.Scanner;

public class LoopPractice {

    public void practice1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자를 입력하세요 : ");
        int k = sc.nextInt();

        if (k >= 1) {
            for (int i = 1; i <= k; i++) {
                System.out.println(i);
            }
        }else{
            System.out.println("잘못 입력된 숫자입니다.");
        }
    }

    public void practice2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자를 입력하세요 : ");
        int k = sc.nextInt();

        if (k >= 1) {
            for (int i = 1; i <= k; i++) {
                System.out.println(i);
            }
        }else{
            System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
            practice2();
        }
    }
    public void practice3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자를 입력하세요 : ");
        int k = sc.nextInt();

        if (k >= 1) {
            for (int i = k; i > 0; i--) {
                System.out.println(i);
            }
        }else{
            System.out.println("잘못 입력된 숫자입니다.");
        }
    }
    public void practice4() {
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자를 입력하세요 : ");
        int k = sc.nextInt();

        if (k >= 1) {
            for (int i = k; i > 0; i--) {
                System.out.println(i);
            }
        }else{
            System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
            practice4();
        }
    }
    public void practice5() {
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자를 입력하세요 : ");
        int k = sc.nextInt();

            for (int i = 1; i <= k; i++) {
                sum = i + sum;
                if (k==i){
                    System.out.print(i + "=");
                }else{
                System.out.print(i + "+");
            }}
        System.out.println(sum);
    }
    public void practice6() {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번쨰 숫자를 입력해 주세요 : ");
        int num1 = sc.nextInt();
        System.out.print("두 번째 숫자를 입력해 주세요 : ");
        int num2 = sc.nextInt();

        if (num1 > 0 && num2 > 0 && num2 > num1) {
            for(int i = num1; i <= num2; i++){
                System.out.print(i + " ");
            }
        }else if (num2 > 0 && num1 > 0 && num1 > num2) {
            for (int i = num2; i <= num1; i++){
                System.out.print(i + " ");
            }
        }else {
            System.out.println("1이상의 숫자만을 입력해주세요.");
        }
    }
    public void practice7() {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번쨰 숫자를 입력해 주세요 : ");
        int num1 = sc.nextInt();
        System.out.print("두 번째 숫자를 입력해 주세요 : ");
        int num2 = sc.nextInt();

        if (num1 > 0 && num2 > 0 && num2 > num1) {
            for(int i = num1; i <= num2; i++){
                System.out.print(i + " ");
            }
        }else if (num2 > 0 && num1 > 0 && num1 > num2) {
            for (int i = num2; i <= num1; i++){
                System.out.print(i + " ");
            }
        }else {
            System.out.println("1이상의 숫자만을 입력해주세요.");
            practice6();
        }
    }
    public void practice8() {
        Scanner sc = new Scanner(System.in);
        System.out.print("구구단의 단을 입력해 주세요 : ");
        int num = sc.nextInt();
        for (int i = 1; i <= 9; i++) {
            int en = num * i;
            System.out.println(num + " * " + i + " = " + en );
        }
    }
    public void practice9() {
        Scanner sc = new Scanner(System.in);
        System.out.print("구구단의 단을 입력해 주세요 : ");
        int num = sc.nextInt();
        if (num >= 2 && num <= 9){
            for (int i = num; i <= 9; i++) {
                for (int k = 1; k <= 9; k++) {
                    int en = i * k;
                    System.out.println(i + " * " + k + " = " + en );
        }
            }
        }else{
            System.out.println("2~9 사이의 숫자만 입력해주세요.");
        }
    }
    public void practice10() {
        Scanner sc = new Scanner(System.in);
        System.out.print("구구단의 단을 입력해 주세요 : ");
        int num = sc.nextInt();
        if (num >= 2 && num <= 9){
            for (int i = num; i <= 9; i++) {
                for (int k = 1; k <= 9; k++) {
                    int en = i * k;
                    System.out.println(i + " * " + k + " = " + en );
                }
            }
        }else{
            System.out.println("2~9 사이의 숫자만 입력해주세요.");
            practice9();
        }
    }
    public void practice11() {
        Scanner sc = new Scanner(System.in);
        System.out.print("시작 숫자를 입력해 주세요 : ");
        int num = sc.nextInt();
        System.out.print("공차를 입력해 주세요 : ");
        int num2 = sc.nextInt();

        for (int i = 0; i <= 9; i++) {
            int en = num2 * i;
            int s = num + en;
            System.out.println(num+en);
        }

    }
    public void practice12() {
        Scanner sc = new Scanner(System.in);
        System.out.print("연산자(+, -, *, /, %) : ");
        String str = sc.nextLine();
        if(str.equals("exit")){
            System.out.println("프로그램을 종료합니다.");
            System.exit(0);
        }

        System.out.print("정수 1 : ");
        int num1 = sc.nextInt();
        System.out.print("정수 2 : ");
        int num2 = sc.nextInt();

        if(str.equals("/") && num2 == 0){
            System.out.println("0으로 나눌 수 없습니다. 다시 입력해 주세요.");
            practice12();
        }else {
            int s = 0;
            switch (str) {
                case "+":
                    s = num1 + num2;
                    break;
                case "-":
                    s = num1 - num2;
                    break;
                case "*":
                    s = num1 * num2;
                    break;
                case "/":
                    s = num1 / num2;
                    break;
                case "%":
                    int case5 = num1 % num2;
                    break;
                default:
                    System.out.println("없는 연산자입니다 다시 입력해 주세요");
                    practice12();
                    break;
            }
            System.out.println(num1 +" "+  str  +" "+ num2 + " = " + s);
        }
        practice12();
    }
    public void practice13() {
        Scanner sc = new Scanner(System.in);
        System.out.print("문자열 : ");
        String str = sc.nextLine();
        System.out.print("찾고자 하는 문자 : ");
        char str2 = sc.next().charAt(0);

        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == str2) {
                count++;
            }
        }
        System.out.println("포함된 갯수 : " + count);

    }
    public void practice14() {
        int money = 70;
        int max = 10000;
        int i;

        for (i = 1; (i-1) * money < max; i++) {
            int num = i * money;

            System.out.println(i + "회 모금액 : " + num);
        }
        System.out.println("총 모금횟수 : " + (i - 1) + "회");
    }

}
