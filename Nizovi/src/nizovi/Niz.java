package nizovi;

public class Niz {
	int[] niz;
	int n;
	
	public Niz(int kapacitet) {
		niz = new int[kapacitet];
	}
	
	void ubaciNaKraj(int broj) {
		if(n == niz.length) {
			System.out.println("Niz je pun!");
			return;
		}
		niz[n++] = broj;
	}
	
	void ubaciNaKraj(int... nekiNiz) {
		for(int i = 0; i < nekiNiz.length; i++) {
			ubaciNaKraj(nekiNiz[i]);
		}
	}
	
	void printNiz() {
		System.out.print("Niz je: ");
		
		for(int i = 0; i < n; i++) {
			System.out.print(niz[i] + " ");
		}
		System.out.println();
	}
	
	int maxNiza() {
		if(n == 0)
			throw new RuntimeException("Niz je prazan");
		int maxNiza = niz[0];
		
		for(int i = 0; i < n; i++) {
			if(niz[i] > maxNiza)
				maxNiza = niz[i];
		}
		return maxNiza;
	}
	
	int maxNegativanElement() {
		/*int flag = 0;
		int pom = 0;
		for(int i = 0; i < n; i++) {
			if(niz[i] < 0) {
				flag = 1;
				pom = i;
				break;
			}
		}
		if(flag == 0)
			throw new RuntimeException("Nema negativnih elemenata u nizu");
		else {
			int maxNegEl = niz[pom];
			for(int i = 0; i < n; i++) {
				if(niz[i] < 0) {
					if(niz[i] > maxNegEl)
					maxNegEl = niz[i];
				}
			}
			return maxNegEl;
		}
		*/
		
		int max = Integer.MIN_VALUE;
//		int flag = 0;
		
		for (int i = 0; i < n; i++) {
			if(niz[i] < 0 && niz[i] > max) {
				max = niz[i];
//				flag = 1;
			}
		}
		
//		if (flag == 1)
//			return max;
		if(max != Integer.MIN_VALUE) {
			return max;
		}
		else {
			throw new RuntimeException("Niz nema negativnih elemenata");
		}
		
		
	}
	
	void ubaciNaPocetak(int broj) {
		for (int i = n; i > 0; i--) {
			niz[i] = niz[i - 1];
		}
		niz[0] = broj;
		n++;
	}

	
	void ubaciNaIndeks(int broj, int indeks) {
		if(indeks < 0 || indeks > n) {
			System.out.println("Greska! Indeks ne sme biti negativan niti moze biti veci od broja elemenata u nizu.");
			return;
		}
		if(n == niz.length) {
			System.out.println("Greska! Niz je pun.");
			return;
		}
		
		for(int i = n; i > indeks; i--) {
			niz[i] = niz[i - 1];
		}
		niz[indeks] = broj;
		n++;
	}

	
	void ubaciSortirano(int broj) {
		if(n == niz.length) {
			System.out.println("Greska! Niz je pun.");
			return;
		}
		for(int i = 0; i < n; i++) {
			if(broj < niz[i]) {
				ubaciNaIndeks(broj, i);
				return;
			}
		}
		niz[n++] = broj;

		
	}

	void sortirajNiz() {
		for(int i = 0; i < n - 1; i++){
			for(int j = i + 1; j < n; j++) {
				if(niz[i] > niz[j]) { // niz[i] < niz[j] za sortiranje u opadajucem poretku
					int pom = niz[i];
					niz[i] = niz[j];
					niz[j] = pom;
				}
			}
		}
	}

	int frekvencija(int broj){
		int frekvencija = 0;
		for(int i = 0; i < n; i++) {
			if(niz[i] == broj) {
				frekvencija++;
			}
		}
		return frekvencija;
	}
	
	static int frekvencija(int broj, int[] niz) {
		int frekvencija = 0;
		for(int i = 0; i < niz.length; i++) {
			if(niz[i] == broj) {
				frekvencija++;
			}
		}
		return frekvencija;
	}

	void unija(int[] niz1, int[] niz2) {
		niz = new int[niz1.length + niz2.length];
		n = 0;
		for(int i = 0; i < niz1.length; i++){
			if(frekvencija(niz1[i], niz) == 0) {
				niz[n++] = niz1[i];
			}
		}
		
		for(int i = 0; i < niz2.length; i++){
			if(frekvencija(niz2[i], niz) == 0) {
				niz[n++] = niz2[i];
			}
		}
	}
	
	void spajanjeSortiranihNizova(int[] niz1, int[] niz2) {
		niz = new int[niz1.length + niz2.length];
		n = 0;
		int brojac1 = 0;
		int brojac2 = 0;
//		while(n < niz.length) { // Mogao bi se i ovako zazpisao uslov ulaska u while petlju
		while( !(brojac1 == niz1.length && brojac2 == niz2.length) ) {
			
			if(brojac1 == niz1.length) {
				niz[n++] = niz2[brojac2++];
				continue;
			}
			
			if(brojac2 == niz2.length) {
				niz[n++] = niz1[brojac1++];
				continue;
			}
			
			if(niz1[brojac1] < niz2[brojac2]) {
				niz[n++] = niz1[brojac1++];
			}
			
			else {
				niz[n++] = niz2[brojac2++];
			}
		}
	}
	
	int zbirTriNajveca() {
		if(n < 3) {
			throw new RuntimeException("Niz ima manje od 3 elementa");
		}
		
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		int max3 = Integer.MIN_VALUE;
		int indeksMax1 = -1;
		int indeksMax2 = -1;
		for(int i = 0; i < n; i++) {
			if (niz[i] > max1) {
				max1 = niz[i];
				indeksMax1 = i;
			}
		}
		for(int i = 0; i < n; i++) {
			if (niz[i] > max2 && i != indeksMax1) {
				max2 = niz[i];
				indeksMax2 = i;
			}
		}
		
		for(int i = 0; i < n; i++) {
			if (niz[i] > max3 && i != indeksMax1 && i != indeksMax2) {
				max3 = niz[i];
			}
		}
		
		
		return max1 + max2 + max3;
	}
	
	int zbirTriNajvecaJedanProlaz() {
		if(n < 3) {
			throw new RuntimeException("Niz ima manje od 3 elementa");
		}
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		int max3 = Integer.MIN_VALUE;
		for(int i = 0; i < n; i++) {
			if(niz[i] >= max1) { // ne zaboraviti slucaj =
				max3 = max2;
				max2 = max1;
				max1 = niz[i];
			} 
			else if(niz[i] >= max2) { // ne zaboraviti slucaj =
				max3 = max2;
				max2 = niz[i];
			}
			else if(niz[i] >= max3){ // ovde ne mora =
				max3 = niz[i];
			}
		}
		
		return max1 + max2 + max3;
	}
}
 