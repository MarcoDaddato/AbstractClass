import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //double base = inputLato(scanner, "Inserisci la lunghezza della base: ");
        //double altezza = inputLato(scanner,"Inserisci il valore dell'altezza: ");


        Rettangolo rettangolo = new Rettangolo(inputLato(scanner,"Inserisci il valore della base: "), inputLato(scanner,"Inserisci il valore dell'altezza: "));
        rettangolo.calcolaArea();

        Triangolo triangolo = new Triangolo(inputLato(scanner,"Inerisci il valore della base: "),inputLato(scanner,"Inserisci il valore dell'altezza: "));
        triangolo.calcolaArea();

    }

    public static double inputLato(Scanner scanner, String message){
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Inserisci un valore valido");
                scanner.next();
            }
        }
    }
}
