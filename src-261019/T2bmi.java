import java.util.Random;
 
class Student{  // 包级私有
    double height;
    double weight;
    double bmi;

    // 构造方法（方法名与类名一致，无返回值）
    public Student (double h,double w){
        this.height=h;   // this类似结构体指针p->height
        this.weight=w;
        this.bmi=w/(h*h);
    }
}

public class T2bmi {
    public static void main(String[] args){
        int n=5;
        Student[] students=new Student[n];
        Random rad=new Random();

        for(int i=0;i<n;i++){
            double h=1.5+rad.nextDouble()*0.4;  // nextDouble读取小数double
            double w=40+rad.nextDouble()*50;
            students[i]=new Student(h,w);
        }

        System.out.println("本班学生身体数据：");
        for(int i=0;i<n;i++){
            System.out.printf("第%d位学生：身高=%.2f米，体重=%.2f公斤，BMI%.2f\n",i+1,students[i].height,students[i].weight,students[i].bmi);
        }

        // 找最高的学生
        int maxHeightIndex=0;
        for(int i=1;i<n;i++){
            if(students[i].height>students[maxHeightIndex].height){
                maxHeightIndex=i;
            }
        }

        // 体重名次
        int rk=1;
        for(int i=0;i<n;i++){
            if(students[i].weight>students[maxHeightIndex].weight)rk++;
        }
        System.out.printf("身高最高的学生是：第%d位\n",maxHeightIndex+1);
        System.out.printf("该生身高：%.2f米，体重：%.2f公斤\n",students[maxHeightIndex].height,students[maxHeightIndex].weight);
        System.out.println("该生体重在全班体重降序排名：第"+rk+"名");
   }
}
