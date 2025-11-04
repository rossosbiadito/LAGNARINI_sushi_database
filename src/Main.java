import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database db = null;
        try {
            db = new Database();
        } catch (SQLException e) {
            System.err.println("Errore di connessione al database: " + e.getMessage());
            System.exit(-1);
        }

        Scanner input = new Scanner(System.in);
        int scelta;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Inserisci un piatto");
            System.out.println("2. Visualizza tutti i piatti");
            System.out.println("3. Modifica un piatto");
            System.out.println("4. Elimina un piatto");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");
            scelta = input.nextInt();
            input.nextLine(); // pulizia buffer

            switch (scelta) {
                case 1:
                    System.out.print("Nome piatto: ");
                    String nome = input.nextLine();
                    System.out.print("Prezzo: ");
                    float prezzo = input.nextFloat();
                    System.out.print("Quantità: ");
                    int qta = input.nextInt();
                    if (db.insert(nome, prezzo, qta))
                        System.out.println("Piatto inserito con successo!");
                    break;

                case 2:
                    System.out.println(db.selectAll());
                    break;

                case 3:
                    System.out.print("ID del piatto da modificare: ");
                    int id = input.nextInt();
                    input.nextLine();
                    System.out.print("Nuovo nome: ");
                    String nuovoNome = input.nextLine();
                    System.out.print("Nuovo prezzo: ");
                    float nuovoPrezzo = input.nextFloat();
                    System.out.print("Nuova quantità: ");
                    int nuovaQta = input.nextInt();
                    if (db.update(id, nuovoNome, nuovoPrezzo, nuovaQta))
                        System.out.println("Piatto aggiornato con successo!");
                    else
                        System.out.println("ID non trovato.");
                    break;

                case 4:
                    System.out.print("ID del piatto da eliminare: ");
                    int idDel = input.nextInt();
                    if (db.delete(idDel))
                        System.out.println("Piatto eliminato!");
                    else
                        System.out.println("ID non trovato.");
                    break;

                case 0:
                    System.out.println("Uscita dal programma...");
                    break;

                default:
                    System.out.println("Scelta non valida!");
            }

        } while (scelta != 0);


    }
}
