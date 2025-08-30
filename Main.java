

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
      int operador =0;
      double number1=0;
      double number2=0;
      
      Scanner entrada= new Scanner(System.in);
      Scanner numero= new Scanner(System.in);
      System.out.println("digite o operador logico para iniciar a calculadora!!!(1=*,2=/,3=+,4=-)");
      
     
  operador = entrada.nextInt();
  
  switch (operador){
      case 1:
          System.out.println("digite o primeiro numero a ser somado");
          number1 = numero.nextDouble();
          System.out.println("digite o segundo numero");
          number2 = numero.nextDouble();
          double total1= number1*number2;
         System.out.println(number1+" * "+number2+" = "+total1);
         break;
           case 2:
          System.out.println("digite o primeiro numero a ser somado");
          number1 = numero.nextDouble();
          System.out.println("digite o segundo numero");
          number2 = numero.nextDouble();
          double total2= number1/number2;
         System.out.println(number1+" / "+number2+" = "+total2);
         break;
           case 3:
          System.out.println("digite o primeiro numero a ser somado");
          number1 = numero.nextDouble();
          System.out.println("digite o segundo numero");
          number2 = numero.nextDouble();
          double total3= number1+number2;
         System.out.println(number1+" + "+number2+" = "+total3);
         break;
           case 4:
          System.out.println("digite o primeiro numero a ser somado");
          number1 = numero.nextDouble();
          System.out.println("digite o segundo numero");
          number2 = numero.nextDouble();
          double total4= number1-number2;
         System.out.println(number1+" - "+number2+" = "+total4);
         break;
  }
  
    }
    
}
