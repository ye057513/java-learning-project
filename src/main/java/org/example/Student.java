package org.example;


import java.io.Serial;
import java.io.Serializable;

public class Student extends Person implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private int score;
    public Student(String name,int age, int score) {
        super(name, age);
        this.score = score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public int getScore() {
        return score;
    }
    public String getGrade() {
        if (score >= 90) {
            return "优秀";
        }else if (score >= 70) {
            return "良好";
        }else if (score >= 60) {
            return "及格";
        }else {
            return "不及格";
        }
    }
    @Override
    public void introduce() {
        System.out.printf("我叫%s，我今年%d岁，我的成绩是%d，我的评级是%s%n",getName(),getAge(),getScore(),getGrade());
    }
    public static String schoolName = "辽宁科技学院";
    public static void printSchoolName() {
        System.out.println("学校："+schoolName);
    }
    @Override
    public String toString() {
        return super.getName()+"，我今年"+super.getAge()+"岁，我的成绩是"+getScore()+"，我的评级是"+getGrade();
    }
    public Student(){
        super("匿名",0);
        this.score = 0;
    }
}
