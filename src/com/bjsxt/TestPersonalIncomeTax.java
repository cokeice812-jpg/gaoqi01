package com.bjsxt;

import java.util.Scanner;

public class TestPersonalIncomeTax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("请输入你的月薪： ");
            double monthSalary = scanner.nextInt();
            double jiao = monthSalary - 5000;
            double shui = 0;

            if (jiao < 0) {
                System.out.println("没有达到起征点，不需要交税");
            } else if (jiao <= 3000) {
                shui = jiao * 0.03;
                monthSalary = monthSalary - shui;
                System.out.println("你的月薪为：" + monthSalary);
            } else if (jiao <= 12000) {
                shui = jiao * 0.1;
                monthSalary = monthSalary - shui;
                System.out.println("你的月薪为：" + monthSalary);
            } else if (jiao <= 25000) {
                shui = jiao * 0.2;
                monthSalary = monthSalary - shui;
                System.out.println("你的月薪为：" + monthSalary);
            }
            //     直到键盘输入“88”，则退出程序（使用break退出循环）
            int comm = scanner.nextInt();
            if (comm == 88) {
                System.out.println("退出程序");
                break;
            }
        }


    }
}
