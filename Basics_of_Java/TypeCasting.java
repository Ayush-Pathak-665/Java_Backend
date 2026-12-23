public class TypeCasting {
    public static void main(String[] args) {
        byte a = (byte)128;
        System.out.println(a);

        int b = 129;
        float c = b;
        System.out.println(b);
        System.out.println(c);


        byte a1 = 10;
        byte b1 = 20;
        // byte result = a1 * b1;//will give error because going out of range
        int result = a1 * b1; // will not give error because it will promote
        System.out.println(result);
    }
}
