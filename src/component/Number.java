package component;

public class Number extends Equation {
    Integer number;
    public Number(Integer number)
    {
        this.number=number;
    }

    public Integer getNumber() {
        return number;
    }

    @Override
    public Integer evaluate() {
        return number;
    }
}
