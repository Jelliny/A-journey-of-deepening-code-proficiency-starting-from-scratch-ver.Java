import java.util.Arrays;

public class T2ArraySort {
    public static void main(String[] args){
        int[] arr={23,29,3,20,98,47,52};                              
        System.out.println("排序前的数组："+Arrays.toString(arr));    
        Arrays.sort(arr);                                             
        System.out.println("升序排序后的数组："+Arrays.toString(arr));
    }
}
