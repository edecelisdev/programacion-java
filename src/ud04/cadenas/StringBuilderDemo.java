package ud04.cadenas;

public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder(20);

        sb.append("Hello...");
        System.out.println("Después del append/\"Hello...\"): " + sb);

        sb.append('!');
        System.out.println("Después del append('!'): " + sb);

        sb.insert(8, " Java");
        System.out.println("Después de insert(8, \" Java\"): " + sb);

        sb.delete(5, 8);
        System.out.println("Después de delete(5, 8): " + sb);
    }
}
