import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        String longest = "";
        for (String w : s.split("\\s+")) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }
        System.out.println( longest);
    }
}