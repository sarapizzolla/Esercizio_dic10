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
		System.out.println("Importo non valido: puoi ricaricare solo 5, 10 o 25 euro.");
	}
}
	public void impostaTariffa(int nuovaTariffa) {
		tariffa = nuovaTariffa;
		System.out.println("SMS: tariffa impostata a " + tariffa + " centesimi al minuto.");
	}
	
	public void chiama(String numero, int minuti) {
		double costo = minuti*tariffa / 100.0;
		if (costo > creditoDisponibile) { //se il credito non basta
			int minutiEffettuati = (int) (creditoDisponibile / (tariffa / 100.0));
			creditoDisponibile = 0;
			System.out.println("SMS: la chiamata al numero " + numero + " è stata interrotta dopo " + minutiEffettuati + " minuti per credito insufficiente. Credito disponibile: 0 euro");
		} else { //se il credito basta 
			creditoDisponibile = creditoDisponibile - costo;
			creditoDisponibile = Math.floor(creditoDisponibile * 100 + 0.5) / 100;
			System.out.println("Chiamata al numero " + numero + " terminata. Durata: " + minuti + " minuti, costo: " + costo + " euro");
		}
		chiamateEffettuate++; // in entrambi i casi la chiamata viene contata
	}
		
	public void visualizzaCredito() {
		System.out.println("Credito disponibile: " + creditoDisponibile + " euro.");
	}
	
	public void visualizzaChiamate() {
		System.out.println("Chiamate effettuate: " + chiamateEffettuate);
	}
	
	public void azzeraChiamate() {
		chiamateEffettuate = 0;
		System.out.println("SMS: il contatore delle chiamate è stato azzerato");
	}
	
	public void spegni() {
		System.out.println("Il cellulare si sta spegnendo.");
	}
	
	public void accendi() {
		Scanner input = new Scanner(System.in);
		int scelta = 0; //opzione scelta dall'utente
		double importo; //importo della ricarica
		int nuovaTariffa; //tariffa in centesimi al minuto
		String numero; //numero da chiamare
		int minuti; //durata della chiamata
		
		System.out.println("Cellulare acceso.");
		
		while (scelta !=7) {
			menu();
			scelta = input.nextInt();
			
			switch (scelta) {
			case 1:
				System.out.println("Quanto vuoi ricaricare? (5, 10, o 25 euro?)");
				importo = input.nextDouble();
				ricarica(importo);
				break;
			case 2:
				do { //richiede la tariffa finchè è negativa
					System.out.println("Inserisci la tariffa in centesimi al minuto: ");
					nuovaTariffa = input.nextInt();
				} while (nuovaTariffa < 0);
					impostaTariffa(nuovaTariffa);
				break;
			case 3:
				if (creditoDisponibile == 0 || tariffa == 0) {//controllo credito e tariffa
					System.out.println("Impossibile chiamare: credito esaurito o tariffa non impostata.");
					} else { //richiedo numeri e minuti solo se si può chiamare
						System.out.println("Digita il numero da chiamare: ");
						numero = input.next();
						System.out.println("Quanti minuti vuoi parlare?");
						minuti = input.nextInt();
						chiama(numero, minuti);
					}
						break;
			case 4:
				visualizzaCredito();
				break;
			case 5:
				visualizzaChiamate();
				break;
			case 6:
				azzeraChiamate();
				break;
			case 7:
				spegni();
				break;
			}
		}
		input.close();
	}
}
