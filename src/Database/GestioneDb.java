package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GestioneDb {
	
	String dbName = "./database";
	String admin = "sa";
	String passwordDB = "";
	
	public Connection getConn() throws SQLException {
		
		return DriverManager.getConnection("jdbc:h2:"+dbName+";AUTO_SERVER=TRUE",admin,passwordDB);
		
	}
	
	public PreparedStatement getStmt(Connection conn, String sql) throws SQLException{
		
		return conn.prepareStatement(sql);
		
	}
	
	public ResultSet getResult(PreparedStatement stmt) throws SQLException{
		
		return stmt.executeQuery();
		
	}
	
}