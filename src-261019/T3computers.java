// 父类：电脑
class Computer{
    public String brand;
    public double price;

    public Computer(String brand,double price){
        this.brand=brand;
        this.price=price;
    }

    public void showInfo(){
        System.out.println("品牌："+brand+"，价格"+price);
    }
}

// 子类：台式机
class Desktop extends Computer{
    int monitorSize;
    public Desktop(String brand,double price,int monitorSize){
        super(brand,price);  // 调用父类构造方法
        this.monitorSize=monitorSize;
    }

    @Override //子类写一个和父类签名完全一样的方法，覆盖父类原来的实现
    public void showInfo(){
        super.showInfo();
        System.out.println("类型：台式机，显示器："+monitorSize+"英寸");
    }
    public void playGame(){
        System.out.println(brand+"台式机正在打游戏...");
    }
}

// 子类：笔记本 
class Laptop extends Computer{
    double weight;
    public Laptop(String brand,double price,double weight){
        super(brand,price);
        this.weight=weight;
    }

    @Override
    public void showInfo(){
        super.showInfo(); // 调用父类的方法
        System.out.println("类型：笔记本，重量："+weight+"kg");
    }

    public void carry(){
        System.out.println(brand+"笔记本方便携带...");
    }
} 


// 测试主类
public class T3computers {
    public static void main(String[] args){
        Computer c=new Computer("联想",10000);
        Desktop d=new Desktop("苹果",16999,32);
        Laptop l=new Laptop("华为",5399,1.68);

        System.out.println("电脑");
        c.showInfo();
        System.out.println("台式机");
        d.showInfo();
        d.playGame();
        System.out.println("笔记本");
        l.showInfo();
        l.carry();
    }
}
