// UCAM21L | Session 3 | S03D1
// Add decimal 8, hexadecimal 0x6 and binary 0b100 to an integer literal set in the source.
public class DemoS03D1 {
    public static void main(String[] args) {
        int decimal = 8;
        int hexadecimal = 0x6;
        int binary = 0b100;
        int extra = 2;

        // All three notations represent integer values.
        int total = decimal + hexadecimal + binary + extra;
        System.out.println(total);
    }
}
