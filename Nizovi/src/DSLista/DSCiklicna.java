package DSLista;

public class DSCiklicna {
	DSCvor prvi;
	
	void printList() {
		if(prvi == null) {
			System.out.println("Lista je prazna.");
			return;
		}
		DSCvor pom = prvi;
		System.out.print("Lista je: ");
		do {
			System.out.print(pom.podatak + " ");
			pom = pom.sledeci;
		}while(pom != prvi);
		System.out.println();
	}
	
	void ubaciNaPocetak(int broj) {
		DSCvor noviCvor = new DSCvor();
		noviCvor.podatak = broj;
		
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.sledeci = noviCvor;
			noviCvor.prethodni = noviCvor;
			return;
		}
		
		
		DSCvor poslednji = prvi.prethodni;
		
//		do {
//			pom = pom.sledeci;
//		}while(pom.sledeci != prvi);
		noviCvor.sledeci = prvi;
		prvi.prethodni = noviCvor;
		
		poslednji.sledeci = noviCvor;
		noviCvor.prethodni = poslednji;
		prvi = noviCvor;
	}
	
	void ubaciNaKraj(int broj) {
		DSCvor noviCvor = new DSCvor();
		noviCvor.podatak = broj;
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.sledeci = noviCvor;
			noviCvor.prethodni = noviCvor;
			return;
		}
		
		DSCvor poslednji = prvi.prethodni;
		
		noviCvor.prethodni = poslednji;
		poslednji.sledeci = noviCvor;
		noviCvor.sledeci = prvi;
		prvi.prethodni = noviCvor;
		
	}
}
