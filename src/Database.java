import java.sql.*;

public class Database {
    //connetti
    // query
    private Connection connection;

    public Database() throws SQLException {
       String url ="jdbc:sqlite:database/sushi.db";
        connection = DriverManager.getConnection(url);
        System.out.println("Connessione Database");
    }

    public String selectAll() {
        String result="";

        //controlla errore a database
        try {
            if(connection==null|| !connection.isValid(5)){
                System.err.println("Errore Connessione Database");
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Errore Connessione Database");
            return null;
        }

        String query = "SELECT * FROM menu";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                result += rs.getString("id")+"/t";

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}
