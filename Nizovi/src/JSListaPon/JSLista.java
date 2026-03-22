package JSListaPon;


public class JSLista {
	Cvor prvi;
	
	public JSLista() {
		
	}
	
	public JSLista(int... nizElemenata) {
		for(int i = 0; i < nizElemenata.length; i++) {
			ubaciNaKraj(nizElemenata[i]);
		}
	}
	
	
	public void printList(Cvor prvi) {
		if (prvi == null) {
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
	
	public void ubaciNaPocetak(int podatak) {
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = podatak;
		noviCvor.sledeci = prvi;
		prvi = noviCvor;
	}
	
	public void ubaciNaKraj(int podatak) {
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = podatak;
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
	
	public void ubaciNaIndeks(int broj, int indeks) {
		if(indeks > brojElemenata() || indeks < 0) {
			throw new RuntimeException("U listi ne postoji element sa prosledjenim indeksom");
		}
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = broj;
		Cvor pom = prvi;
		if(indeks == 0) {
			noviCvor.sledeci = prvi;
			prvi = noviCvor;
			return;
		}
		for(int i = 0; i < indeks - 1; i++) {
			pom = pom.sledeci;
		}
		noviCvor.sledeci = pom.sledeci;
		pom.sledeci = noviCvor;
	}

	public int izbaciSaPocetka() {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		int izbaceni;
		izbaceni = prvi.podatak;
		prvi = prvi.sledeci;
		return izbaceni;
	}
	
	public int izbaciSaKraja() {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		int izbaceni;
		Cvor pom = prvi;
		while(pom.sledeci.sledeci != null) {
			pom = pom.sledeci;
		}
		izbaceni = pom.sledeci.podatak;
		pom.sledeci = null;
		return izbaceni;
	}
	
	public int brojElemenata() {
		int brojac = 0;
		Cvor pom = prvi;
		
		while(pom != null) {
			brojac++;
			pom = pom.sledeci;
		}
		return brojac;
	}
	
	public int getSaIndeksa(int trazeniIndeks) {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		if(trazeniIndeks > brojElemenata() - 1 || trazeniIndeks < 0) {
			throw new RuntimeException("U listi ne postoji element sa prosledjenim indeksom");
		}
//		int trenutniIndeks = 0;
//		int broj;
		Cvor pom = prvi;
//		while(pom != null) {
//			if(trenutniIndeks == trazeniIndeks) {
//				broj = pom.podatak;
//				return broj;
//			}
//			pom = pom.sledeci;
//			trenutniIndeks++;
//		}
//		return broj;
		
		for(int i = 0; i < trazeniIndeks; i++) {
			pom = pom.sledeci;
		}
		return pom.podatak;
	}
	
	public void setNaIndeks(int broj, int indeks) {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		if(indeks > brojElemenata() - 1 || indeks < 0) {
			throw new RuntimeException("U listi ne postoji element sa prosledjenim indeksom");
		}
		Cvor pom = prvi;
		for(int i = 0; i < indeks; i++) {
			pom = pom.sledeci;
		}
		pom.podatak = broj;
	}
	
	public boolean contains(int broj) {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return false;
		}
		Cvor pom = prvi;
		while(pom != null) {
			if(pom.podatak == broj) {
				return true;
			}
			pom = pom.sledeci;
		}
		return false;
	}
	
	public int izbaciSaIndeksa(int indeks) {
		if(prvi == null) {
			throw new RuntimeException("Lista je prazna");
		}
		int izbaceni;
		if(indeks == 0) {
			izbaceni = prvi.podatak;
			prvi = prvi.sledeci;
			return izbaceni;
		}
		if(indeks < 0 || indeks >= brojElemenata()) {
			throw new RuntimeException("Pogresan indeks");
		}
		
		Cvor pom = prvi;
		
		for(int i = 0; i < indeks - 1; i++) {
			pom = pom.sledeci;
		}
		izbaceni = pom.sledeci.podatak;
		pom.sledeci = pom.sledeci.sledeci;
		return izbaceni;
		
	}
	
	public void selectionSort() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		Cvor spori = prvi;
		Cvor brzi = prvi;
		while(spori.sledeci != null) {		
			brzi = spori.sledeci;
			while(brzi != null) {
				if(spori.podatak > brzi.podatak) {
					int pom = spori.podatak;
					spori.podatak = brzi.podatak;
					brzi.podatak = pom;
				}
				brzi = brzi.sledeci;
			}
			spori = spori.sledeci;
		}
	}
	
	public void sortiranoUbacivanje(int broj) {
		Cvor noviCvor = new Cvor();
		noviCvor.podatak = broj;
		
		if(prvi == null) {
			prvi = noviCvor;
			return;
		}
		
		if(broj <= prvi.podatak) {
			noviCvor.sledeci = prvi;
			prvi = noviCvor;
			return;
		}
		
		Cvor pom = prvi;
		while(pom.sledeci != null) {
			if(pom.sledeci.podatak >= broj) {
				noviCvor.sledeci = pom.sledeci;
				pom.sledeci = noviCvor;
				return;
			}
			
			pom = pom.sledeci;
		}
		pom.sledeci = noviCvor;
		
	}
	
	public void izbaciBroj(int broj) {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		if(!(contains(broj))) {
			System.out.println("Broj se ne nalazi u listi");
			return;
		}
		while(prvi.podatak == broj) {
			prvi = prvi.sledeci;
			if(prvi == null) {
				return;
			}
		}
		Cvor pom = prvi;
		while(pom.sledeci != null) {
			
			if(pom.sledeci.podatak == broj) {
				pom.sledeci = pom.sledeci.sledeci;
			}
			else {
			
				pom = pom.sledeci;
			}
		}
	}
	
	
}
