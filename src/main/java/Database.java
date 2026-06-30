import java.sql.*;

public class Database {

    static final String URL =
            "jdbc:mysql://localhost:3306/restaurante";

    static final String USER = "root";

    static final String PASSWORD = "melotodsy";

    public static void guardarVoto(
            int mozoId,
            String calificacion){

        String sql =
                "INSERT INTO votos(mozo_id, calificacion) VALUES(?, ?)";

        try(

                Connection con =
                        DriverManager.getConnection(
                                URL,
                                USER,
                                PASSWORD);

                PreparedStatement ps =
                        con.prepareStatement(sql)

        ){

            ps.setInt(1, mozoId);
            ps.setString(2, calificacion);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}