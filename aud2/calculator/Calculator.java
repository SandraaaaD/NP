package calculator;//package calculator;
//
//public class Calculator {
//    private double result;
//
//    public Calculator(double result) {
//        this.result = result;
//    }
//
//    public double getResult() {
//        return result;
//    }
//
//    @Override
//    public String toString() {
//        return String.format("updated result = %.2f", result);
//    }
//
//    public String init() {
//        return String.format("result = %.2f", result);
//    }
//
//    public String execute(char operator, double value){
//        if (operator == '+'){
//            Operation op = (r,v) ->this.result+value;
//        }
//        else if (operator == '-'){
//            Operation op = (r,v) ->this.result-value;
//        }
//        else if (operator == '*'){
//            Operation op = (r,v) ->this.result*value;
//        }
//        else if (operator == '/'){
//            if (value != 0){
//                Operation op = (r,v) ->this.result/value;
//            }
//        }
//    }
//
//
//
//
//}
