public class ExampleNew {
    static String classLevelVariable="This is a class level variable";
    public static void main(String args[])
        {
            displayMessage("First Custom Message");
            displayMessage(classLevelVariable);
        }
        public static void displayMessage(String message)
        {
            System.out.println(message);
        }
    }

