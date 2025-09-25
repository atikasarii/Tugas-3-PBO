package Task1_Operator;

public class Perbandingan {
     public static void main(String[] args) {
        int age = 36;

        boolean hasilBanding1 = age < 25;
        boolean hasilBanding2 = age != 26;

        System.out.println("Age = 36");
        System.out.println("\nPerbandingan 1 = age < 25?");
        System.out.println("Jawab: " + hasilBanding1);

        System.out.println("\nPerbandingan 2 = age != 26?");
        System.out.println("Jawab: " + hasilBanding2);
     }
}
