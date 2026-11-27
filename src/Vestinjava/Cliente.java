package Vestinjava;

public class Cliente {
	int id;
	boolean nuovoCliente;
	double importo;
	
	public void displayInfoCliente() {
	    System.out.println("ID: " + id + " | " );
	    System.out.println("Nuovo cliente: " + nuovoCliente + " | ");
	    System.out.println("Importo: " + importo + "$1 |");
	}
	
	public void stampaId() {
		System.out.println("L'id del cliente è " + id );
	}
	
	public void stampaImporto() {
		System.out.println("l'importo totale è + importo");
		
	}
	

}
