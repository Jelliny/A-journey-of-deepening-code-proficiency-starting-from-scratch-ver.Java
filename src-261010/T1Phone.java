class T1Phone{                                                                      
    // 手机属性                                                                   
    String brand;                                                                 
    String model;                                                                 
    double price;                                                                 
    double screenSize;                                                            
    // 多个构造方法                                                               
    // 1.无参数构造                                                               
    public Phone(){                                                               
        this.brand = "未知品牌";                                                  
        this.model = "未知型号";                                                  
        this.price=0.0;                                                           
        this.screenSize=0.0;                                                      
    }                                                                             
    // 2.有部分参数构造                                                           
    public Phone(String brand, String model){                                     
        this.brand=brand;                                                         
        this.model=model;                                                         
        this.price=0.0;                                                           
        this.screenSize=0.0;                                                      
    }                                                                             
    // 3.有全部参数构造                                                           
    public Phone(String brand, String model, double price, double screenSize){    
        this.brand=brand;                                                         
        this.model=model;                                                         
        this.price=price;                                                         
        this.screenSize=screenSize;                                               
    }                                                                             
    // 行为                                                                       
    // 1.打电话                                                                   
    public void call(String number){                                              
        System.out.println(this.brand+"正在给"+number+"打电话");                  
    }                                                                             
    // 2.发短信                                                                   
    public void sendMessage(String number, String message){                       
        System.out.println(this.brand+"正在给"+number+"发送短信，内容为："+message
    }                                                                             
    // 3.拍照                                                                     
    public void takePhoto(){                                                      
        System.out.println(this.brand+this.model+"正在拍照");                     
    }                                                                             
    // 4.展示手机配置                                                             
    public void showInfo(){                                                       
        System.out.println("手机配置信息：");                                     
        System.out.println("品牌"+brand);                                         
        System.out.println("型号"+model);                                         
        System.out.println("价格"+price);                                         
        System.out.println("屏幕尺寸"+screenSize);                                
    }                                                                             
}                                                                                 