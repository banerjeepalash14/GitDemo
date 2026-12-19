public class Answer {
    public static void main(String args[])
    {
        String name="Sohom Banerjee";
        int roll_no=14;
        print_name(name);
        print_roll_no(roll_no);
        System.out.println(get_greetings());
        Calculator cal=new Calculator();
        System.out.println(cal.add(150,100));
        System.out.println(cal.sub(150,100));
        System.out.println(cal.mul(150,100));
        System.out.println(cal.div(150,100));
    }
    public static void print_name(String name)
    {
        System.out.println("The name is: "+name);
    }
    public static void print_roll_no(int roll_no)
    {
        System.out.println("The roll no is:" +roll_no);
    }
    public static String get_greetings()
    {
        return "Hello!!! Welcome to java";
    }
}
