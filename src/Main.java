import component.ArithmeticExpression;
import component.OPERATION;
import component.Number;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArithmeticExpression arithmeticExpression1=new ArithmeticExpression(new Number(5),new Number(2), OPERATION.SUBTRACT);
        ArithmeticExpression arithmeticExpression2=new ArithmeticExpression(new Number(3), arithmeticExpression1, OPERATION.ADD);
        System.out.println("result:"+arithmeticExpression2.evaluate());
    }
}