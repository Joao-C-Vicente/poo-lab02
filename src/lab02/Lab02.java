package lab02;
import java.util.Scanner;
public class Lab02 {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        /*
        Nivel 1
        int age;
        double height;

        System.out.print("Indique a sua idade (anos)> ");
        age = input.nextInt();
        System.out.print("Indique a sua idade (metros)> ");
        height = input.nextDouble();
        System.out.println("A sua idade é " + age + " (anos). A sua altura é " + height + " (metros).");
        */

        /*
        Nivel 2
        double celsius, fahrenheit;

        System.out.print("Graus Célsius> ");
        celsius = input.nextDouble();

        fahrenheit = celsius * 9/5 + 32;
        System.out.print("Graus Fahrenheit> " + fahrenheit);*/

        //Nivel 3

        /*int first;
        int second;
        int aux;

        System.out.print("Indique valor para a variável \"first\"> ");
        first = input.nextInt();
        System.out.print("Indique valor para a variável \"second\"> ");
        second = input.nextInt();
        aux = first;
        first = second;
        second = aux;

        System.out.println("As variáveis ficaram com os valores \"first\" = " + first + " e \"second\" = " + second);*/

        //Nivel 4
        /*double nota;
        System.out.print("Indique a sua nota> ");
        nota = input.nextDouble();

        if(nota<0 || nota>20){
            System.out.println("Impossível");
        }else{
            if(nota>=0&&nota<5){
                System.out.println("Mau");
            } else if (nota >= 5 && nota <10 ) {
                System.out.println("Insuficiente");
            }else if (nota >= 10 && nota <15 ) {
                System.out.println("Suficiente");
            }else if (nota >= 15 && nota <20 ) {
                System.out.println("Bom");
            }else if (nota ==20 ) {
                System.out.println("Excelente");
            }
        }*/

        //Nivel 5
        int nota;
        System.out.print("Indique a sua nota> ");
        nota = input.nextInt();

        if (nota < 0 || nota > 20) {
            System.out.println("Impossível");
        } else {
            switch ((int) nota / 5) {
                case 0:
                    System.out.println("Mau");
                    break;
                case 1:
                    System.out.println("Insuficiente");
                    break;
                case 2:
                    System.out.println("Suficiente");
                    break;
                case 3:
                    System.out.println("Bom");
                    break;
                case 4:
                    if (nota == 20) {
                        System.out.println("Excelente");
                    } else {
                        System.out.println("Bom");
                    }
                    break;
            }
        }
    }

}