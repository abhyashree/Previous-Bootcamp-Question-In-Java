
public class StringRecursion {
static void printString(String str, int index) {
        if (index == str.length()) {
            return;
        }

        System.out.print(str.charAt(index));
        printString(str, index + 1);
    }

    public static void main(String[] args) {
        String str = "SHYAM";
        printString(str, 0);
    }
}