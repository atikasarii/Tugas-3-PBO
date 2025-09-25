package Task1_Operator;

public class Shifting {
     public static void main(String[] args) {
        int x = 42;

        int kali2 = x << 1;

        int bagi2 = x >> 1;

        System.out.println("Left Shifting: ");
        System.out.println("X = 42 ");
        System.out.println("  = 42 x 2 " );
        System.out.println("  = 42 << 1");
        System.out.println("  = " + kali2);

        System.out.println("\nRight Shifting: ");
        System.out.println("X = 42 ");
        System.out.println("  = 42 / 1 " );
        System.out.println("  = 42 >> 1");
        System.out.println("  = " + bagi2);

    }
}
