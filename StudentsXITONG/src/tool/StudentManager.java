package tool;

import Collection.Student;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    // 添加学生
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("添加成功！\n");
    }

    // 删除学生
    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("删除成功！\n");
                return;
            }
        }
        System.out.println("未找到该学生。\n");
    }

    // 查找学生
    public void findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("找到学生：");
                System.out.println(s + "\n");
                return;
            }
        }
        System.out.println("未找到该学生。\n");
    }

    // 显示全部学生
    public void showAll() {
        if (students.isEmpty()) {
            System.out.println("暂无学生信息。\n");
            return;
        }

        System.out.println("===== 学生列表 =====");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("===================\n");
    }
}
