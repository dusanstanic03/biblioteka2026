package Rekurzija;

import JSLista.Cvor;
import labis.cvorovi.CvorJSListe;
import labis.exception.LabisException;
import labis.liste.AJSLista;

public class JSLista extends AJSLista{

	public void printListu() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		System.out.print("Lista je: ");
		printListuR(prvi);
	}
	private void printListuR(CvorJSListe cvor) {
		if(cvor == null) {
			return;
		}
		System.out.print(cvor.podatak + " ");
		printListuR(cvor.sledeci);
	}
	
	public void printListuUnazad() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		System.out.println();
		System.out.print("Lista je: ");
		printListuUnazadR(prvi);
	}
	private void printListuUnazadR(CvorJSListe cvor) {
		if(cvor == null) {
			return;
		}
		printListuUnazadR(cvor.sledeci);
		System.out.print(cvor.podatak + " ");
		
	}
	public int brojElemenataJSListe() throws LabisException {
		if(prvi == null) {
			throw new LabisException("Lista je prazna!");
		}
		System.out.print("Broj elemenata: ");
		return brojElemenataJSListeR(prvi);
	}
	private int brojElemenataJSListeR(CvorJSListe cvor) {
		if(cvor == null) {
			return 0;
		}
		return 1 + brojElemenataJSListeR(cvor.sledeci);
	}
	public int zbirElemenataJSListe() {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		System.out.print("zbirElemenataJSListe: ");
		return zbirElemenataJSListeR(prvi);
	}
	
	private int zbirElemenataJSListeR(CvorJSListe cvor) {
		if(cvor == null) {
			return 0;
		}
		return cvor.podatak + zbirElemenataJSListeR(cvor.sledeci);
	}
	
	public int proizvodElJSListe() {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		System.out.print("Proizvod elemenata liste: ");
		return proizvodElJSListeR(prvi);
	}
	
	private int proizvodElJSListeR(CvorJSListe cvor) {
		if(cvor == null) {
			return 1;
		}
		return cvor.podatak * proizvodElJSListeR(cvor.sledeci);
	}
}
