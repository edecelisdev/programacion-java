package ud08.ej_excepciones_3;

public class Fraction {
    private int num;
    private int denom;

    public Fraction(int num, int denom) throws NullDenominatorException {
        if (denom == 0)
            throw new NullDenominatorException();
        this.num = num;
        this.denom = denom;
    }

    public int getNum() {
        return num;
    }

    public int getDenom() {
        return denom;
    }

    
}
