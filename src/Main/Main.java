package Main;

import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

import Authenticator.*;
import Utenti.*;

public class Main{
	
	private static final Logger logger = Logger.getLogger(Main.class.getName());
	static {
		try {
			
			FileHandler fh = new FileHandler("errori_app.log",true);
			fh.setFormatter(new SimpleFormatter());
			logger.addHandler(fh);
			logger.setUseParentHandlers(false);
			
		}catch(Exception e) {
			System.out.println("Errore nel main di creazione del logger");
		}
	}
	
	public static void main(String[] args) {
		boolean continua = true;
		Scanner in = new Scanner(System.in);
		int scelta = 0;
		boolean loginDirettore = false;
		boolean continuaDirettore = true;
		boolean continuaUtente = true;
		int sceltaDirettore = 0;
		Direttore dir = new Direttore();
		Login log = new Login();
		Utente u = null;
		boolean corretto = false;
		Registrati reg = new Registrati();
		
		System.out.println("Benvenuto cosa desidera fare:");
		while(continua) {
			corretto = false;
			System.out.println("[1] Registrati\n[2] Login\n [3] Continua come guest");
			while(!corretto){
				try {
				
				scelta = Integer.parseInt(in.nextLine());
				corretto = true;
				}catch(NumberFormatException e) {
					System.out.println("Scelta non riconosciuta");
					logger.log(Level.SEVERE,"errore parsing string to int",e);
					corretto =false;
				}
			}
			
			if (scelta!=1 && scelta !=2 && scelta!=3) {
				System.out.println("Scelta non valida...");
				continue;
			}else if(scelta == 1){
				//run Registrati
				continua = reg.signin();
			}else if(scelta == 2) {
				//login method passa un intero che se è uno logga il direttore, se è 2 logga l'utente, se è 0 il login è fallito;
				int i = 0;
				i = log.login();
				//i = log.method(); 
				if(i ==1) {
					loginDirettore = true;
					continua = false;
				}
				else if (i == 2) {
					u = new UtenteRegistrato();
					continua = false;
				}
				else {
					System.out.println("Vuoi ritentare o continuare come Guest?[C/T]");
					String scelta1 = in.nextLine();
					if(scelta1.equalsIgnoreCase("c")) {
						u = new UtenteGuest();
						continua = false;
					}else continua =true;
				}
				
			}else {
				u = new UtenteGuest();
				continua = false;
			}
			
			
		}
		
		if(loginDirettore) {
			System.out.println("Benvenuto direttore:");
			//tutti i metodi del direttore devono tornare un boolean che mi permetta di chiudere o meno il metodo del direttore;
			while(continuaDirettore) {
				corretto = false;
				
				System.out.println("Cosa vuole effettuare:\n[1] Definisci programmazione mensile\n[2] Definisci orari proiezioni\n[3] Definisci costo biglietto\n[4] Genera report mensile\n[5] Genera report film");
				while(!corretto) {
					try{ 	
						sceltaDirettore = Integer.parseInt(in.nextLine());
						corretto = true;
					}catch(NumberFormatException e) {
						System.out.println("Scelta non riconosciuta");
						logger.log(Level.SEVERE,"errore parsing string to int",e);
						corretto = false;
					}
				}
				if(sceltaDirettore == 1) {
					continuaDirettore = dir.definisciProgrammazioneMensile();
				}else if(sceltaDirettore == 2) {
					continuaDirettore = dir.definisciOrariProiezioni();
				}else if(sceltaDirettore == 3) {
					continuaDirettore = dir.definisciCostoBiglietto();
				}else if(sceltaDirettore == 4) {
					continuaDirettore = dir.generaReportMensile();
				}else if(sceltaDirettore == 5) {
					continuaDirettore = dir.generaReportFilm();
				}else {
					System.out.println("scelta non riconosciuta, ritentare...");
					continuaDirettore = true;
				}		
			}
			continua = false;
		}else if(u!= null){
			
			System.out.println("Bentornato: ");
			int sceltaUtente = 0;
			while(continuaUtente) {
				corretto = false;
				System.out.println("[1] Visualizza programmazione mensile\n[2] Cerca film\n[3] Acquista biglietto");
				while(!corretto){
					try {
					
					sceltaUtente = Integer.parseInt(in.nextLine());
					corretto = true;
					}catch(NumberFormatException e) {
						System.out.println("Scelta non riconosciuta");
						logger.log(Level.SEVERE,"errore di parsing da string a int",e);
						corretto = false;
					}
				}
				if(sceltaUtente == 1) {
					continuaUtente = u.VisualizzaProgrammazioneMensile();
				}else if(sceltaUtente ==2) {
					continuaUtente = u.CercaFilm();
				}else if(sceltaUtente ==3) {
					continuaUtente = u.acquistaBiglietto();				
				}else {System.out.println("Scelta non riconosciuta, riprovare...");
				continuaUtente=true;
				}
			}
			continua = false;
			
		}
		
	}
	
}