package ud07.herencia.ej11;

public class Dog extends Mammal {

    public Dog(String name) {
        super(name);
    }
    
    public void greets() {
        System.out.println("Woof");
    }

    public void greets(Dog another) {
        another.greets();
        System.out.println("Woooof");
    }

    @Override
    public String toString() {
        return "Dog [" + super.toString() + "]";
    }

    
}
