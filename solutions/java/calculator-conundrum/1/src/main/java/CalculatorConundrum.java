class CalculatorConundrum {
    public String calculate(int operand1, int operand2, String operation) throws IllegalArgumentException, ArithmeticException,IllegalOperationException {
        if (operation == null){
            throw new IllegalArgumentException("Operation cannot be null");
        }
        if (operation == ""){
            throw new IllegalArgumentException("Operation cannot be empty");
        }
        if (operation != "+" && operation != "*" && operation != "/") {
            throw new IllegalOperationException("Operation '"+operation+"' does not exist");
        }
        if (operation == "+") {
            return String.format("%d %s %d = %d",operand1,operation,operand2,(operand1 + operand2));
        }
        else if (operation == "*" ){
            return String.format("%d %s %d = %d",operand1,operation,operand2,(operand1 * operand2));
        }
        else if (operation == "/") {
            try {
                System.out.println("pass");
                return String.format("%d %s %d = %d",operand1,operation,operand2,(operand1 / operand2));
            } catch (Exception e){
                System.out.println("failed due to "+ e.getMessage());
                System.out.println(e);
                throw new IllegalOperationException("Division by zero is not allowed",e);
            }
            
        }
        return "";
    }
}
