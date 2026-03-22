package JSLista;

public class JSLista {
	Cvor prvi; // ovo je samo pokazivac ne objekat Null po defaultu
	
	public JSLista() {
		
	}
	public JSLista(int... niz) {
		for(int i = 0; i < niz.length; i++) {
			ubaciNaKraj(niz[i]);
		}
	}
	
	void printList() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		Cvor pom = prvi;
		
		System.out.print("Lista je: ");
		while(pom != null) {
			
			System.out.print(pom.podatak + " ");
			pom = pom.sledeci;
		}
		System.out.println();
	}
	
	void ubaciNaPocetak(int noviBroj) {
		Cvor noviCvor = new Cvor(); // mora da se stavi new zato sto nam treba novi cvor
		//kao objekat. U suprotnom bi se samo napravio pokazivac;

		noviCvor.podatak = noviBroj;
		noviCvor.sledeci = prvi;
		prvi = noviCvor;
	}
	
	void ubaciNaPocetak(int... nizPodataka) {
		for(int i = 0; i < nizPodataka.length; i++) {
			ubaciNaPocetak(nizPodataka[i]);
//			Cvor noviCvor = new Cvor();
//			noviCvor.podatak = nizPodataka[i];
//			noviCvor.sledeci = prvi;
//			prvi = noviCvor;
		}
	}
	
	void ubaciNaKraj(int broj) {
		
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = broj;
//		noviCvor.sledeci = null; // Ne treba jer je null defaultna vrednost svakog pokazivaca
		
		if(prvi == null) {
			prvi = noviCvor;
			return;
				}
		Cvor pom = prvi;
		
		while(pom.sledeci != null) {	
			pom = pom.sledeci;
		}
		pom.sledeci = noviCvor;
	}
	
	void ubaciNaKraj(int... niz) {
		for(int i = 0; i < niz.length; i++) {
			ubaciNaKraj(niz[i]);	
		}
	}
	
	int izbaciSaPocetka() {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		int izbaceniBroj = prvi.podatak;
		prvi = prvi.sledeci;
		return izbaceniBroj;
	}
	
	int izbaciSaKraja() {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		if(prvi.sledeci == null) {
			int izbaceniBroj = prvi.podatak;
			prvi = null;
			return izbaceniBroj;
		}
		Cvor pom = prvi;
		while(pom.sledeci.sledeci != null) {
			pom = pom.sledeci;
		}
		int izbaceniBroj = pom.sledeci.podatak;
		pom.sledeci = null;
		return izbaceniBroj;
	}
	
	int brojElemenata() {
		int brojac = 0;
		
		Cvor pom = prvi;
		
		while(pom != null) {
			pom = pom.sledeci;
			brojac++;
		}
		
		return brojac;
	}
	
	int getSaIndeksa(int indeks) {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna!");
		}
		if(indeks >= brojElemenata() || indeks < 0) {
			throw new RuntimeException("Ne postoji cvor sa ovim indeksom u listi");
		}
		Cvor pom = prvi;
		for(int i = 0; i < indeks; i++) {
			pom = pom.sledeci;
		}
		return pom.podatak;
	}
	
	void setNaIndeks(int indeks, int noviBroj) {
		if(indeks < 0 || indeks >= brojElemenata()) {
			return;
		}
		
//		int izbaceniBroj;
		Cvor pom = prvi;
		
		for(int i = 0; i < indeks; i++) {
			pom = pom.sledeci;
		}
		
//		izbaceniBroj = pom.podatak;
		pom.podatak = noviBroj;
//		return izbaceniBroj;
	}
	
	boolean contains(int broj) {
		Cvor pom = prvi;
		while(pom != null) {
			if(pom.podatak == broj) {
				return true;
			}
			pom = pom.sledeci;
		}
		return false;
	}
	
	void ubaciNaIndeks(int indeks, int broj) {
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = broj;
		if(indeks < 0 || indeks > brojElemenata()) {
			System.out.println("Pogresan indeks");
			return;
		}
		if(indeks == 0) {
			noviCvor.sledeci = prvi;
			prvi = noviCvor;
			return;
		}
		Cvor pom = prvi;
		for(int i = 0; i < indeks - 1; i++) {
			pom = pom.sledeci;
		}
		noviCvor.sledeci = pom.sledeci;
		pom.sledeci = noviCvor;
	}
	
	int izbaciSaIndeksa(int indeks) {
		int izbaceniBroj;
		if(indeks == 0) {
			izbaceniBroj = prvi.podatak;
			prvi = prvi.sledeci;
			return izbaceniBroj;
		}
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		if(indeks < 0 || indeks >= brojElemenata()) {
			throw new RuntimeException("Pogresan indeks");
		}
		Cvor pom = prvi;
		
		
		for(int i = 0; i < indeks - 1; i++) {
			pom = pom.sledeci;
		}
		izbaceniBroj = pom.sledeci.podatak;
		pom.sledeci = pom.sledeci.sledeci;
		return izbaceniBroj;
	}
	
	void selectionSort(){
		if(prvi == null) {
			System.out.println("Lista je prazna.");
			return;
		}
		Cvor spori = prvi;
		Cvor brzi = prvi.sledeci;
		
		while(spori.sledeci != null) {
			
			while(brzi != null) {
				if(spori.podatak > brzi.podatak) {
					int pom;
					pom = spori.podatak;
					spori.podatak = brzi.podatak;
					brzi.podatak = pom;
				}
				brzi = brzi.sledeci;
			}
			spori = spori.sledeci;
			brzi = spori.sledeci;
			
		}
		
	}
	
	// ************ SA 1 POKAZIVACEM ************
	void sortiranoUbacivanje1(int noviBroj) {
		Cvor pom = prvi;
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = noviBroj;
		if(prvi == null) {  // Kad je lista prazna
			prvi = noviCvor;
//			noviCvor.sledeci = null; svakako jeste po defaultu
			return;
		}
		if(noviBroj <= prvi.podatak) { // Kad je prosledjeni broj <= od prvog elementa liste
			noviCvor.sledeci = prvi;
			prvi = noviCvor;
			return;
		}
//		while(pom != null) {
//			if(noviBroj >= pom.podatak && noviBroj <= pom.sledeci.podatak){
//				noviCvor.sledeci = pom.sledeci;
//				pom.sledeci = noviCvor;
//				return;
//			}
//			pom = pom.sledeci;
//			if(pom.sledeci == null) {
//				pom.sledeci = noviCvor;
//				noviCvor.sledeci = null;
//				return;
//			}
		while(pom.sledeci != null) {
			if(pom.sledeci.podatak > noviBroj) {
				noviCvor.sledeci = pom.sledeci;
				pom.sledeci = noviCvor;
				return;
			}
			pom = pom.sledeci;
		}
		pom.sledeci = noviCvor;
//		noviCvor.sledeci = null;
		
	}
	// ************ SA 2 POKAZIVACA *************
	void sortiranoUbacivanje2(int noviBroj) {
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = noviBroj;
		
		if(prvi == null) {  // Kad je lista prazna
			prvi = noviCvor;
			return;
		}
		if(noviBroj <= prvi.podatak) { // Kad je prosledjeni broj manji od prvog elementa liste
			noviCvor.sledeci = prvi;
			prvi = noviCvor;
			return;
		}
		
		// ********** UBACIVANJE NA SREDINU **********
		Cvor p1 = prvi;
		Cvor p2 = prvi.sledeci;
		
		while(p2 != null) {
			if(p2.podatak > noviBroj) {
				p1.sledeci = noviCvor;
				noviCvor.sledeci = p2;
				return;
			}
			p1 = p1.sledeci;
			p2 = p2.sledeci;
		}
		
		//********* UBACIVANJE NA KRAJ *********
		if(p2 == null) {
			p1.sledeci = noviCvor;
		}
	}
	
	void izbaciBroj(int broj) {
		if(prvi == null) {
			System.out.println("Lista je prazna!");
			return;
		}
		int brojac = 0;
		while(prvi.podatak == broj) {
			prvi = prvi.sledeci;
			if(prvi == null) {
				return;
			}
			brojac++;
		}
		Cvor pom = prvi;
//	if(prvi != null){
		while(pom.sledeci != null) {
			if(pom.sledeci.podatak == broj) {
				pom.sledeci = pom.sledeci.sledeci;
				brojac++;
			}
			else {
				pom = pom.sledeci;
			}
		}
		if(brojac == 0) {
			System.out.println("Nema ovog broja u listi.");
		}
	}
	
	
} 
