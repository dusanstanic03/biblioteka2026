package JSLista;

public class JSCiklicna {
	Cvor prvi;
	
	void printList() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		System.out.print("Lista je: ");
		Cvor pom = prvi;
		
//		while(pom.sledeci != prvi) {
//			System.out.print(pom.podatak + " ");
//			pom = pom.sledeci;
//		}
//		System.out.println(pom.podatak);
		
		do {
			System.out.print(pom.podatak + " ");
			pom = pom.sledeci;
		}while(pom != prvi);
	}
	
	void ubaciNaPocetak(int broj) {
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = broj;
		noviCvor.sledeci = prvi;
		
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.sledeci = noviCvor;
			return;
		}
		
		Cvor pom = prvi;
		do {
			pom = pom.sledeci;
		}while(pom.sledeci != prvi);
		pom.sledeci = noviCvor;
		prvi = noviCvor;
	}
	
	void ubaciNaKraj(int broj) {
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = broj;
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.sledeci = noviCvor;
			return;
		}
		Cvor pom = prvi;
		do {
			pom = pom.sledeci;
		}while(pom.sledeci != prvi);
		pom.sledeci = noviCvor;
		noviCvor.sledeci = prvi;
	}
}
