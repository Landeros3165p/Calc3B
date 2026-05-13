import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        int op;
        int on;
        int on2;

        Scanner sc = new Scanner(System.in);
        System.out.println("selecciona una opcion");
        System.out.println("ingresa tu numero 1");
        on = sc.nextInt();
        System.out.println("ingresa tu  numerop 2");
        on2 = sc.nextInt();
        System.out.println("selecciona 1:suma,2:resta,3:multiplicacion,4divison");
        op = sc.nextInt();


        Claseejemplo Sec = new Claseejemplo();

        Sec.num = on;
        Sec.num2 = on2;

        switch (op) {
            case 1:
                Sec.Suma(on, on2);
                int resultado = Sec.resultado;
                System.out.println("Resultado: "+ resultado);
                break;

            case 2:
                Sec.resta(on, on2);
                 resultado = Sec.resultado;
                System.out.println("Resultado: "+ resultado);
                break;

            case 3:
                Sec.division(on, on2);
                 resultado = Sec.resultado;
                System.out.println("Resultado: "+ resultado);
                break;

            case 4:
                Sec.multiplicacion(on, on2);
                resultado = Sec.resultado;
                System.out.println("Resultado: "+ resultado);
                break;

        }
    }

}
