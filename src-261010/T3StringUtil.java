class T3StringUtil {
    private T3StringUtil(){}

    // 类成员方法
    // 1.计算字符串长度
    public static int getLength(String str){
        if(str==null) return 0;
        return str.length();
    }

    // 2.判断是否包含大写字母
    public static boolean hasUpperCase(String str){
        if(str==null || str.isEmpty())return false;
        for(int i=0;i<str.length();i++){
            if(Character.isUpperCase(str.charAt(i))) return true;
        } 
        return false;
    }

    // 3.判断字符串是否为空
    public static boolean isEmpty(String str){
        return str==null || str.trim().isEmpty();
    }

    // 4.字符串反转
    public static String reverse(String str){
        if(str==null) return null;
        return new StringBuilder(str).reverse().toString();
    }
}
