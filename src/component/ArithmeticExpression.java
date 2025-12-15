package component;

public class ArithmeticExpression extends Equation{
    Equation leftOperand;
    Equation rightOperand;
    OPERATION operation;

    public ArithmeticExpression(Equation leftOperand, Equation rightOperand, OPERATION operation) {
        this.leftOperand = leftOperand;
        this.rightOperand = rightOperand;
        this.operation = operation;
    }

    @Override
    public Integer evaluate() {
        if(operation==OPERATION.ADD)
        return leftOperand.evaluate() + rightOperand.evaluate();
        else if(operation==OPERATION.SUBTRACT)
            return leftOperand.evaluate() - rightOperand.evaluate();
        else  if(operation==OPERATION.MULTIPLY)
            return leftOperand.evaluate() * rightOperand.evaluate();
        else  if(operation==OPERATION.DIVISION)
            return leftOperand.evaluate() / rightOperand.evaluate();
        else return 0;
    }
}
