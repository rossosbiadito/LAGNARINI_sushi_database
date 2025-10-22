import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Database db;
        try{
        db = new Database();
    } catch(SQLException e){
            System.err.println("Errore di connessione al database"+ e.getMessage());
            System.exit(-1);
        }

        System.out.println(db.selectAll());

    }
}
