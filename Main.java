import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            names.add(sc.nextLine());
        }

        String searchName = sc.nextLine();

        names.forEach(name -> {
            if (name.equalsIgnoreCase(searchName)) {
                System.out.println("Eureka");
            }
        });

        sc.close();
    }
}
