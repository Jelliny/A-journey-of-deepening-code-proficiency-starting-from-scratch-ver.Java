import java.util.Scanner;

class Student{
    String sid;
    String sname;
    int age; 
    void show(){
        System.out.println("学号："+sid);
        System.out.println("姓名："+sname);
        System.out.println("年龄："+age);
    }
}

public class Test{
    public static void main(String[] args){
        Student s1;
        s1=new Student();
        s1.sid="1001";
        s1.sname="Tom";
        s1.age=19;
        s1.show();
    }
}