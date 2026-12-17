class T2NetUser{                                                                 
    private String userId;                                                     
    private String password;                                                   
    private String email;                                                      
    // 构造方法1.只传入必填：ID+密码                                           
    public NetUser(String userId,String password){                             
        this.userId=userId;                                                    
        this.password=password;                                                
        this.email=userId+"ncepu.edu.cn";                                      
    }                                                                          
    // 构造方法2.传入全部参数，即含自定义email                                 
    public NetUser(String userId,String password,String email){                
        this.userId=userId;                                                    
        this.password=password;                                                
        this.email=email;                                                      
    }                                                                          
    public void showUserInfo(){                                                
        System.out.println("用户ID："+userId+"，密码"+password+"，邮箱"+email);
    }                                                                          
}                                                                              