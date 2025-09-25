package Task1_Operator;

public class Penambahan {
    public static void main(String[] args) {
        int x, y, z;
        x = 42;
        y = x++; 
        
        System.out.println("Setelah y = x++ :");
        System.out.println("x = " + x + "\ny = " + y);

        z = ++x;   // pre-increment

        System.out.println("Setelah z = ++x :");
        System.out.println("x = " + x + "\nz = " + z);
    }
}

