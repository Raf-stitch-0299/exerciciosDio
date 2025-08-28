import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Informe seu nome:");

        var name = scanner.next();
        System.out.println("informe sua idade:");
        var age = scanner.nextInt();

        System.out.println("Você e emancipado? (s/n)");



        //if e else podem ser simplificados dessa forma

        var isEmancipated = scanner.next().equalsIgnoreCase("s");



        var canDrive = (age >= 18) || (age >=16 && isEmancipated);
        var message = canDrive ?
                name + ", você pode dirigir \n" :
                name + ", você não pode dirigir \n";

        System.out.println(message);
        System.out.println("fim da execução");

    }
}
