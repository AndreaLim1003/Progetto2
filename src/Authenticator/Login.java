package Authenticator;

import java.sql.*;
import java.util.Scanner;

import Database.GestioneDb;

public class Login{
	
	GestioneDb db = new GestioneDb();
	String sql = "Select id from utentiregistrati where email = ? and password = ?";
	Scanner in = new Scanner(System.in);
	
	public int login() {
	
		System.out.println("Inserire il la email: ");
		String email = in.nextLine();
		System.out.println("Inserire il la password: ");
		String pw = in.nextLine();
		try(Connection conn = db.getConn(); PreparedStatement stmt = db.getStmt(conn, sql)){
			
			stmt.setString(1, email);
			stmt.setString(2, pw);
			try(ResultSet r = db.getResult(stmt)){
				
				if(r.next()) {
					return 2;
				}else return 0;
				
			}
		}catch(SQLException e) {
			System.out.println("Sql non andata a buon fine");
			e.printStackTrace();
		}
		
		return 0;
		
	}
	
}