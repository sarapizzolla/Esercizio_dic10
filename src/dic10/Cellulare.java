package dic10;

import java.util.Scanner;

public class Cellulare {
	//variabili globali private
	private double creditoDisponibile;
	private int chiamateEffettuate;
	private int tariffa;
	
	//stampa del menù del cellulare
	public void menu() {
		System.out.println();
		System.out.println("1 Ricarica");
		System.out.println("2 Imposta tariffa");
		System.out.println("3 Chiama");
		System.out.println("4 Credito");
		System.out.println("5 Contatore chiamate");
		System.out.println("6 Azzera chiamate");
		System.out.println("7 Spegni");
		System.out.println("Scegli un'opzione: ");
	}
	public void ricarica (double importo) {
		if(importo == 5 || importo == 10 || importo == 25) {
			creditoDisponibile = creditoDisponibile + importo;
		creditoDisponibile = Math.floor(creditoDisponibile * 100 + 0.5) /100; //arrotondo in centesimi
		System.out.println("SMS: ricarica di " + importo + " euro effettuata. Credito disponibile: " + creditoDisponibile + " euro");
	} else {
		System.out.println("Importo non vadilo: puoi ricaricare solo 5, 10 o 25 euro.");
	}
}
	public void impostaTariffa(int nuovaTariffa) {
		tariffa = nuovaTariffa;
		System.out.println("SMS: tariffa impostata a " + tariffa + " centesimi al minuto.");
	}
	
	public void chiama(String numero, int minuti) {
		if (creditoDisponibile == 0 || tariffa == 0) {
			System.out.println("Impossibile chiamare: credito esaurito o tariffa non impostata.");
		} else {
			double costo = minuti * tariffa / 100.0;
			if (costo > creditoDisponibile) {
				int minutiEffettuati = (int) (creditoDisponibile / tariffa / 100.0);
				creditoDisponibile = 0;
				chiamateEffettuate++;
				System.out.println("SMS: la chiamata al numero " + numero + " è stata interrotta dopo " + minutiEffettuati + " minuti per credito insufficiente. credito disponibile: 0 euro.");
			} else { 
				creditoDisponibile = creditoDisponibile - costo;
				creditoDisponibile = Math.floor(creditoDisponibile * 100 + 0.5) / 100;
				chiamateEffettuate++;
				System.out.println("Chiamata al numero " + numero + " terminata. Durata: " + minuti + " minuti, costo :" + costo + " euro");
			}
		}
	}
	
	public void visualizzaCredito() {
		System.out.println("Credito disponibile: " + creditoDisponibile + " euro.");
	}
	
	public void visualizzaChiamate() {
		System.out.println("Chiamate effettuate:" + chiamateEffettuate);
	}
	
	public void azzeraChiamate() {
		chiamateEffettuate = 0;
		System.out.println("SMS: il contatore delle chiamate è stato azzerato");
	}
	
	public void spegni() {
		System.out.println("Il cellulare si sta spegnendo.");
	}
}
	
