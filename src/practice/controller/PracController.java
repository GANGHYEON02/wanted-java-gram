package practice.controller;

import java.sql.SQLOutput;
import java.util.Scanner;

public class PracController {
    public void practice1() {

        Scanner sc = new Scanner(System.in);
        System.out.print("이름을 입력하세요 : ");
        String str1 = sc.nextLine();
        System.out.print("나이를 입력하세요 : ");
        String age = sc.nextLine();
        System.out.print("성별을 입력하세요(남/여) : ");
        String str2 = sc.nextLine();
        System.out.print("키를 입력하세요(cm) : ");
        String str3 = sc.nextLine();

        System.out.println("키 "+ str3 + "인 "+age+"살 "+str2+" "+str1+"님 반갑습니다.");

    }
    public void practice2() {

        Scanner sc = new Scanner(System.in);

        System.out.print("문자열을 입력하세요 : ");
        String str = sc.nextLine();

        System.out.println("첫 번째 문자 : " + str.charAt(0));
        System.out.println("두 번째 문자 : " + str.charAt(1));
        System.out.println("세 번째 문자 : " + str.charAt(2));

    }

    public void practice3() {

        Scanner sc = new Scanner(System.in);

        System.out.print("이름 : "); String name = sc.next();
        System.out.print("학년(숫자만) : "); int g = sc.nextInt();
        System.out.print("반(숫자만) : "); int num1 = sc.nextInt();
        System.out.print("번호(숫자만) : "); int num2 = sc.nextInt();
        System.out.print("성별(M/F) : "); char g2 = sc.next().toUpperCase().charAt(0);
        System.out.print("성적(소수점 아래 둘째 자리까지) : "); double s = sc.nextDouble();

        String g3 = (g2=='M' || g2=='m') ? "남학생" : "여학생";

        System.out.println(g+"학년 "+num1+"반 "+num2+"번 "+name+" "+g3+"의 성적은 "+s+"입니다.");
    }

    public void practice4() {

            Scanner sc = new Scanner(System.in);
            System.out.print("주민번호를 입력하세요(- 포함, 공백 없이) : ");
            char genderNum = sc.next().charAt(7);

            String gender = (genderNum == '1' || genderNum == '3') ? "남자" : "여자";
            System.out.println(gender);
    }
    public void practice5() {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수1 : ");
        int num1 = sc.nextInt();
        System.out.print("정수2 : ");
        int num2 = sc.nextInt();
        System.out.print("비교값 : ");
        int num3 = sc.nextInt();

        if(num3 <= num1 && num3 > num2) {
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
    public void practice6() {
        Scanner sc = new Scanner(System.in);
        System.out.print("정수1 : ");
        int num1 = sc.nextInt();
        System.out.print("정수2 : ");
        int num2 = sc.nextInt();
        System.out.print("정수3 : ");
        int num3 = sc.nextInt();

        String str = (num1 == num2 && num2 == num3) ? "true" : "false";
        System.out.println(str);
    }

    public void practice7() {

        Scanner sc = new Scanner(System.in);
        System.out.print("점수 : ");
        int num1 = sc.nextInt();

        String str = (num1 >= 90 && num1 < 100) ? "축하합니" : "분발하세요";
        System.out.println(str);
    }
}
