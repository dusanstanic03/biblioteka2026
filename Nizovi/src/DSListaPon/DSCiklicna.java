package DSListaPon;

public class DSCiklicna {
	DSCvor prvi;
	
	public void printList() {
		if(prvi == null) {
			System.out.println("Lista je prezna");
			return;
		}		
//		System.out.print("Lista je: " + prvi.podatak + " ");
//		DSCvor pom = prvi.sledeci;
//		while(pom != prvi) {
//			System.out.print(pom.podatak);
//			pom = pom.sledeci;
//		}
		System.out.print("Lista je: ");
		DSCvor pom = prvi;
		do {
			System.out.print(pom.podatak);
			pom = pom.sledeci;
		}while(pom != null);
		System.out.println();	
	}
	
	public void ubaciNaPocetak(int broj) {
		DSCvor noviCvor = new DSCvor();
		noviCvor.podatak = broj;
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.prethodni = prvi;
			noviCvor.sledeci = prvi;
			return;
		}
		noviCvor.sledeci = prvi;
		noviCvor.prethodni = prvi.prethodni;
		prvi.prethodni.sledeci = noviCvor; //posledni cvor - prvi.prethodni
		
		prvi.prethodni = noviCvor;
		prvi = noviCvor;
		
	}
	
	public void ubaciNaKraj(int broj) {
		DSCvor noviCvor = new DSCvor();
		noviCvor.podatak = broj;
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.prethodni = prvi;
			noviCvor.sledeci = prvi;
			return;
		}
		
		prvi.prethodni.sledeci = noviCvor;
		noviCvor.prethodni = prvi.prethodni;
		noviCvor.sledeci = prvi;
		prvi.prethodni = noviCvor;
	}
	
}
