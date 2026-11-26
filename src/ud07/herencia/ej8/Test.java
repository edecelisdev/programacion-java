package ud07.herencia.ej8;

public class Test {
    public static void main(String[] args) {
        Student stu = new Student("Pepe", "Dirección 1", "Química", 3, 2500);
        Staff sta = new Staff("Paco", "Dirección 2", "Cambridge", 1800);
        System.out.println(stu);
        System.out.println(sta);
    }
}