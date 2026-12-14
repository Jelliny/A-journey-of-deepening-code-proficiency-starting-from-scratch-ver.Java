import java.util.Random;     // 生成随机数
import java.util.Scanner;    // 获取输入

public class T2 {
    public static void main(String[] args){
        Random r=new Random();
        int number=r.nextInt(100)+1;  // 生成1-100的随机数(0-99)+1

        Scanner sc=new Scanner(System.in);
        int cnt=0;
        while(true){
            System.out.print("在1-100之间，请输入你猜的数字：");
            if(sc.hasNextInt()){
                int guess=sc.nextInt();
                cnt++;
                if(guess>number){
                    System.out.println("大了");
                }else if(guess<number){
                    System.out.println("小了");
                }else{
                    System.out.println("恭喜你猜对了！你一共猜了"+cnt+"次。");
                    break;
                }
            }else{
                sc.next();  // 清除错误输入
            }
        }
        sc.close();  // 关闭输入流
    }
}
