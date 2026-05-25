package Authenticator;

import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import Database.*;

public class Registrati{
	GestioneDb db = new GestioneDb();
	boolean terminaLogin = false;
	Scanner in = new Scanner(System.in);
	String sql = "Insert into UtentiRegistrati (username, password, email, cartadicredito) values (?,?,?,?)";
	int inserimento = 1;
	
	private static final Logger logger = Logger.getLogger(Registrati.class.getName());
	
	static {
		try {
			FileHandler fh = new FileHandler("errori_app.log",true);
			fh.setFormatter(new SimpleFormatter());
			logger.addHandler(fh);
			logger.setUseParentHandlers(false);
			
		}catch(Exception e) {
			System.out.println("Errore nella creazione del file di log");
		}
	}

	public boolean signin() {
		
		
		while(!terminaLogin) {
			System.out.println("Inserire nome utente: ");
			String nome = in.nextLine();
			System.out.println("Inserire email: ");
			String email = in.nextLine();
			System.out.println("Inserire password: ");
			String pw = in.nextLine();
			System.out.println("Inserire cartadicredito: ");
			String cartadicredito = in.nextLine();
			
			try(Connection conn = db.getConn(); PreparedStatement stmt = db.getStmt(conn,sql)){
				
				stmt.setString(1, nome);
				stmt.setString(2, pw);
				stmt.setString(3, email);
				stmt.setString(4, cartadicredito);
				
				inserimento = stmt.executeUpdate();
				if(inserimento>0)System.out.println("Grazie, registrazione avvenuta con successo.");
				terminaLogin = true;
			}catch(SQLException e) {
				logger.log(Level.SEVERE,"verificato errore durante la registrazione", e);
				System.out.println("Errore nell'inserimento sql");
				System.out.println("Ritentare? [S/N]");
				if(in.nextLine().equalsIgnoreCase("s"))terminaLogin = false;
				else terminaLogin= true;
			}
		}
		System.out.println("si vogliono effettuare altre operazioni?[S/N]");
		if(in.nextLine().equalsIgnoreCase("s"))return true;
		else return false;
		
	}
	
}
