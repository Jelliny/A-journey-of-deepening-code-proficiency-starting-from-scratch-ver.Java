// 创建抽象动物类
abstract class Animal{
    public abstract void eat();
    public abstract void sleep();
    public abstract void think();
    public abstract void speak();
    public abstract void fly();
}


// 定义猫科类继承动物类
class Feline extends Animal{
    @Override 
    public void eat(){
        System.out.println("猫科动物在进食：喜欢吃鱼和肉类。");
    }
    @Override
    public void sleep() {
        System.out.println("猫科动物在睡觉：喜欢蜷缩着打盹。");
    }
    @Override
    public void think() {
        System.out.println("猫科动物在思考......");
    }
    @Override
    public void speak() {
        System.out.println("猫科动物在说话：“喵喵喵。”");
    }
    @Override
    public void fly() {
        System.out.println("猫科动物不会飞翔：因为没有翅膀。");
    }
}

// 定义人类继承动物类
class Human extends Animal {
    @Override
    public void eat() {
        System.out.println("人类在进食：使用餐具吃熟食。");
    }
    @Override
    public void sleep() {
        System.out.println("人类在睡觉：躺在床上休息。");
    }
    @Override
    public void think() {
        System.out.println("人类在思考......");
    }
    @Override
    public void speak() {
        System.out.println("人类在说话：使用语言进行交流。");
    }
    @Override
    public void fly() {
        System.out.println("人类不会飞翔：但可以发明飞机等飞行器上天。");
    }
}

// 定义鸟类继承动物类
class Bird extends Animal {
    @Override
    public void eat() {
        System.out.println("鸟类在进食：啄食谷物或虫子。");
    }
    @Override
    public void sleep() {
        System.out.println("鸟类在睡觉：在鸟巢中休息。");
    }
    @Override
    public void think() {
        System.out.println("鸟类在思考......");
    }
    @Override
    public void speak() {
        System.out.println("鸟类在说话：发出清脆的鸣叫声。");
    }
    @Override
    public void fly() {
        System.out.println("鸟类在飞翔：展开双翅在天空中翱翔。");
    }
}



public class T2Animal {
    public static void main(String[] args){
        System.out.println("----- 验证猫科类 -----");
        Animal cat=new Feline();
        cat.eat();
        cat.sleep();
        cat.think();
        cat.speak();
        cat.fly();

        System.out.println("\n----- 验证人类 -----");
        Animal human = new Human();
        human.eat();
        human.sleep();
        human.think();
        human.speak();
        human.fly();

        System.out.println("\n----- 验证鸟类 -----");
        Animal bird = new Bird();
        bird.eat();
        bird.sleep();
        bird.think();
        bird.speak();
        bird.fly();
    }
}
