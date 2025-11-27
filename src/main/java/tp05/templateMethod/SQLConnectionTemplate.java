package tp05.templateMethod;

import java.sql.*;

public abstract class SQLConnectionTemplate {
    
    /**
     * Méthode template : exécute le squelette.
     */
    public final void executer() {
        Connection connection = null;
        try {
            connection = ConnectionFactory.getInstance().getConnection();
            executerAvecConnexion(connection);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    
                }
            }
        }
    }
    
    /**
     * Méthode abstraite à implémenter par les sous-classes.
     */
    protected abstract void executerAvecConnexion(Connection c) throws SQLException;
}