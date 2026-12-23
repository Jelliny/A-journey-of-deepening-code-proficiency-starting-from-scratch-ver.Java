import java.util.Locale;
import java.util.Random;

public class T1height{
    public static void main(String[] args){
        int[] classSize={4,5,4};
        double[][]heights=new double[classSize.length][];  // 班级同学二维数组

        Random random=new Random();
        
        double totalSum=0.0;
        int totalCount=0;
        double maxHeight=-Double.MAX_VALUE;
        double minHeight=Double.MAX_VALUE;

        int maxClass=-1,minClass=-1;  // 最高最矮同学所在班级
        int maxIndex=-1,minIndex=-1;  // 最高最矮同学在班级中的位置

        for(int i=0;i<classSize.length;i++){
            heights[i]=new double[classSize[i]];  // 初始化每个班级的数组
            double classSum=0.0;  // 班级i总身高

            for(int j=0;j<heights[i].length;j++){
                double h=1.5+random.nextDouble()*(1.9-1.5); // 生成1.5~1.9之间的随机身高

                h=Math.round(h*100.0)/100.0;  // 浮点数h四舍五入，保留2位小数
                heights[i][j]=h;
                classSum+=h;
                totalSum+=h;
                totalCount++;

                // 更新
                if(h>maxHeight){
                    maxHeight=h;
                    maxClass=i;
                    maxIndex=j;
                }
                if(h<minHeight){
                    minHeight=h;
                    minClass=i;
                    minIndex=j;
                }
            }

            System.out.printf("第%d班学生平均身高：%.2f 米\n",i+1,classSum/heights[i].length);
        }
        System.out.printf("全院平均身高：%.2f 米\n",totalSum/totalCount);
        System.out.printf("学院最高学生位置：第%d班第%d个，身高=%.2f 米\n",maxClass+1,maxIndex+1,maxHeight);
        System.out.printf("学院最矮学生位置：第%d班第%d个，身高=%.2f 米\n",minClass+1,minIndex+1,minHeight);
    }
}