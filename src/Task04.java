import java.util.Scanner;

public class Task04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        int words = s.isEmpty() ? 0 : s.split("\\s+").length;
        System.out.println(words);
    }
}