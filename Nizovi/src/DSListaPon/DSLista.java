package DSListaPon;

public class DSLista {
	DSCvor prvi;
	
	public DSLista() {
		
	}
	public DSLista(int... niz) {
		for(int i = 0; i < niz.length; i++) {
			ubaciNaKraj(niz[i]);
		}
	}
	
	public void printList() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		DSCvor pom = prvi;
		System.out.print("DS Lista je: ");
		while(pom != null) {
			System.out.print(pom.podatak + " ");
			pom = pom.sledeci;
		}
		System.out.println();
	}
	
	public void printUnazad() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		DSCvor pom = prvi;
		System.out.print("DS Lista ispisana unazad je: ");
		while(pom.sledeci != null) {
			pom = pom.sledeci;
		}
		while(pom != null) {
			System.out.print(pom.podatak + " ");
			pom = pom.prethodni;
		}
	}
	
	public void ubaciNaPocetak(int broj) {
		DSCvor noviCvor = new DSCvor();
		noviCvor.podatak = broj;
		if(prvi == null) {
			prvi = noviCvor;
			return;
		}
		noviCvor.sledeci = prvi;
		prvi.prethodni = noviCvor;
		prvi = noviCvor;
	}
	
	public void ubaciNaKraj(int broj) {
		DSCvor noviCvor = new DSCvor();
		noviCvor.podatak = broj;
		if(prvi == null) {
			prvi = noviCvor;
			return;
		}
		DSCvor pom = prvi;
		while(pom.sledeci != null) {
			pom = pom.sledeci;
		}
		pom.sledeci = noviCvor;
		noviCvor.prethodni = pom;
		
	}
	
}
