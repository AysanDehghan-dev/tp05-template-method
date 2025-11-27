package tp05.templateMethod;


import java.sql.*;

public abstract class SQLConnectionTemplatee<T> {
    
    /**
     * Méthode template générique.
     */
    public final T executer() {
        Connection connection = null;
        try {
            connection = ConnectionFactory.getInstance().getConnection();
            return executerAvecConnexion(connection);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    // ignorer
                }
            }
        }
    }
    
    /**
     * Méthode abstraite : retourne maintenant une valeur.
     */
    protected abstract T executerAvecConnexion(Connection c) throws SQLException;
}