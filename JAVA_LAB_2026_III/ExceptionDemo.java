// EXERCISE 02 ------ JAVA


public class ExceptionDemo {

    public static void main(String[] args) {

        // Arithmetic Exception
        try {
            int a = 10, b = 0;
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }

        // Number Format Exception
        try {
            int n = Integer.parseInt("ABC");
        } catch (NumberFormatException e) {
            System.out.println("Number Format Exception");
        }

        // Array Index Out Of Bounds Exception
        try {
            int arr[] = {10, 20, 30};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Out Of Bounds Exception");
        }

        // Null Pointer Exception
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception");
        }

        // Array Store Exception
        try {
            Object obj[] = new Integer[2];
            obj[0] = "Hello";
        } catch (ArrayStoreException e) {
            System.out.println("Array Store Exception");
        }

        System.out.println("Program Executed Successfully");
    }
}