package main;

import java.util.Scanner;

import Collection.*;
import tool.*;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== 学生管理系统 =====");
            System.out.println("1. 添加学生");
            System.out.println("2. 删除学生");
            System.out.println("3. 查找学生");
            System.out.println("4. 显示全部学生");
            System.out.println("5. 退出系统");
            System.out.print("请选择（1-5）：");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("输入学号：");
                    int id = sc.nextInt();
                    System.out.print("输入姓名：");
                    String name = sc.next();
                    System.out.print("输入年龄：");
                    int age = sc.nextInt();

                    Student stu = new Student(id, name, age);
                    manager.addStudent(stu);
                    break;

                case 2:
                    System.out.print("输入要删除的学生学号：");
                    int delId = sc.nextInt();
                    manager.deleteStudent(delId);
                    break;

                case 3:
                    System.out.print("输入要查找的学生学号：");
                    int findId = sc.nextInt();
                    manager.findStudent(findId);
                    break;

                case 4:
                    manager.showAll();
                    break;

                case 5:
                    System.out.println("系统退出，再见！");
                    return;

                default:
                    System.out.println("输入无效，请重新选择！\n");
            }
        }
    }
}
//test12