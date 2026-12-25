public class StackHeap {
    public static void main(String[] args) {
        String s1 = "ICTU";
        String s2 = "ICTU";
        String s3 = new String("ICTU");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));
    }
}