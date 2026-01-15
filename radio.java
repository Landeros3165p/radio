import java.util.Scanner;

public class radio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       final  double PI = 3.1415 ;
        double radio;
        double resultado;
        

        System.out.print("ingresa el radio");
        double radio = scanner.nextDouble();
        resultado = PI * radio * radio ;

        System.out.print("area es:"+ resultado);

    }
}