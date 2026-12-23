// 父类：电脑
class Computer{
    String brand;
    public Computer(String brand){
        this.brand=brand;
    }

    // 父类定义一个通用的杀毒方法，子类可以去覆盖 @Override 它
    public void antiVirus(){
        System.out.println(brand+"电脑正在杀毒");
    }
}

// 子类：台式机
class Desktop extends Computer{
    int monitorSize;

    public Desktop(String brand,int monitorSize){
        super(brand);
        this.monitorSize=monitorSize;
    }

    @Override 
    public void antiVirus(){
        System.out.println(brand+"台式机开始杀毒...");
    }
}

// 子类：笔记本
class Laptop extends Computer{
    double weight;
    public Laptop(String brand,double weight){
        super(brand);
        this.weight=weight;
    }

    @Override 
    public void antiVirus(){
        System.out.println(brand+"笔记本开始杀毒...");
    }
}


public class T1AntiVirus{
    public static void regularAntiVirus(Computer[] computers){
        System.out.println("定期杀毒任务已启动");
        for(int i=0;i<computers.length;i++){
            computers[i].antiVirus();
        }
        System.out.println("所有电脑杀毒完毕");
    }

    public static void main(String[] args){
        Computer c=new Computer("联想"); 
        Desktop d=new Desktop("苹果",32);
        Laptop l=new Laptop("华为",1.68);

        Computer[] myComputers={c,l,d};
        regularAntiVirus(myComputers);
    }
}