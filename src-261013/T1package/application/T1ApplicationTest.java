package T1package.application;

import T1package.arithmetic.T1arithmetic;
import T1package.geometry.T1geometry;

public class T1ApplicationTest {
    public static void main(String[] args){
        double tri1 = T1geometry.triangleArea(10, 5);
        double tri2 = T1geometry.triangleArea(8, 6);
        double rec1 = T1geometry.rectangleArea(6, 5);
        double rec2 = T1geometry.rectangleArea(8, 4);

        System.out.println("三角形面积1：" + tri1);
        System.out.println("三角形面积2：" + tri2);
        System.out.println("矩形面积1：" + rec1);
        System.out.println("矩形面积2：" + rec2);

        double[] arr = {tri1, tri2, rec1, rec2};
        double avg = T1arithmetic.avg(arr);
        System.out.println("面积平均值：" + avg);
    }
}