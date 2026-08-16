package homework;

import java.util.Scanner;

public class HwSchedule1 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        
        if (minute < 0 || minute > 59) {
            System.out.println("잘못된 시간입니다.");
            return;
        }
        
        
        //03:00 ~ 05:00 프로그램 1
        if (hour == 3 && minute >= 0 || hour >= 4 && hour < 5) {
            System.out.println("프로그램 1");
        }
        //05:01 ~ 06:30 프로그램 2
        else if (hour == 5 || (hour == 6 && minute <= 30)) {
            System.out.println("프로그램 2");
        }
        //06:31 ~ 08:00 프로그램 3
        else if ((hour == 6 && minute >= 31) || hour == 7) {
            System.out.println("프로그램 3");
        }
        //08:01 ~ 09:00 프로그램 4
        else if (hour == 8 || (hour == 9 && minute == 0)) {
            System.out.println("프로그램 4");
        }
        //09:01 ~ 10:00 프로그램 5
        else if (hour == 9 && minute >= 1 || hour == 10 && minute == 0) {
            System.out.println("프로그램 5");
        }
        //10:01 ~ 12:00 프로그램 6
        else if (hour == 10 && minute >= 1 || hour == 11) {
            System.out.println("프로그램 6");
        }
        //12:01 ~ 13:30 프로그램 7
        else if (hour == 12 || (hour == 13 && minute <= 30)) {
            System.out.println("프로그램 7");
        }
        //13:31 ~ 15:00 프로그램 8
        else if ((hour == 13 && minute >= 31) || hour == 14) {
            System.out.println("프로그램 8");
        }
        //15:01 ~ 17:00 프로그램 9
        else if (hour == 15 || hour == 16 || (hour == 17 && minute == 0)) {
            System.out.println("프로그램 9");
        }
        //17:01 ~ 18:00 프로그램 10
        else if (hour == 17 && minute >= 1 || hour == 18 && minute == 0) {
            System.out.println("프로그램 10");
        }
        //18:01 ~ 21:00 프로그램 11
        else if (hour == 18 && minute >= 1 || hour == 19 || hour == 20 || hour == 21 && minute == 0) {
            System.out.println("프로그램 11");
        }
        //21:01 ~ 23:00 프로그램 12
        else if (hour == 21 && minute >= 1 || hour == 22 || hour == 23 && minute == 0) {
            System.out.println("프로그램 12");
        }
        //23:01 ~ 23:59 프로그램 13
        else if (hour == 23 && minute >= 1 && minute <= 59) {
            System.out.println("프로그램 13");
        }
        else {
            System.out.println("방영중인 시간이 아닙니다.");
        }
    }

}
