import java.util.Scanner;

public class radio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//aqui definimos las variables y constante
       final  double PI = 3.1415 ;
        double resultado;
        
//aqui pedimos el valor al usuario
        System.out.print("ingresa el radio");
        double radio = scanner.nextDouble();

        resultado = PI * (radio * radio);
// AQUI CONCATENAMOS EL RESULTADO
        System.out.print("area es:"+ resultado);

    }
}