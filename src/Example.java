public class Example {
    static String classLevelVariable="This is a class level variable";
    public static void main(String args[])
    {
        //datatypes
        String greeting="Hello world";
        int num=14;
        boolean isJavaFun=true;
        System.out.println(greeting);
        System.out.println(num);
        System.out.println(isJavaFun);
        System.out.println(classLevelVariable);
        display();// calling from the main method
    }
    public static void display()
    {
        String localMessage="This is a local Messsage";
        System.out.println(localMessage);
        System.out.println(classLevelVariable);
    }
}


