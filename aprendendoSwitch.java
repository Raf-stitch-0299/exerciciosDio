import java.util.Scanner;

public class aprendendoSwitch {
    public static void main(String[] args) {

        var scanner = new Scanner(System.in);
        System.out.println("informe um número de 1 até 7");
        var options = scanner.nextInt();

       var message = switch (options){
            case 1,7 -> {
                var day = options == 1 ? "Domingo" : "Sábado";
                yield String.format("Hoje é %s, fim de semanaaa eba \\n/", day );

            }
            case 2 -> "Segunda";
            case 3 -> "Terça";
            case 4 -> "Quarta";
            case 5 -> "Quinta";
            case 6 -> "Sexta";
            default -> "Opção invalida";
        };
        System.out.println(message);

    }
}
