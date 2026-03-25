package calculator;

import java.util.Scanner;

public class CalculatorTest {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Calculator is on");


        while(true){
            Calculator calculator=new Calculator(0);
            System.out.println(calculator.init());

            String linija="";
            while (true){
                linija=sc.nextLine();

                if (linija.equals("r")){
                    System.out.println("Final result"+calculator.getResult());
                    break;
                }
                String [] niza;
                niza=linija.split(" ");
                char operator=niza[0].charAt(0);
                double value=Double.parseDouble(niza[1]);

                try {
                    System.out.println(calculator.execute(operator,value));
                } catch (UnknownOperatorException e) {
                    System.out.println(e.getMessage());
                }
            }

            System.out.println("Again? (y/n)");
            linija=sc.nextLine();
            if (linija.equals("n")){
                break;
            }

        }
    }
}
