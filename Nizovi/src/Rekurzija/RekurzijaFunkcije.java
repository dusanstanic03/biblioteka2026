package Rekurzija;

public class RekurzijaFunkcije {

	public void ispisiDoNule(int broj) {
		if(broj == -1) {
			return;
		}
		System.out.print(broj + " ");
		ispisiDoNule(broj - 1);
	}
	
	public int faktorijel(int broj) {
		if(broj == 0) {
			return 1;
		}
		return broj * faktorijel(broj - 1);
	}
	
	public int zbirCifara(int broj) {
		if(broj == 0) {
			return 0;  //broj % 10 - zadnja cifra
						// broj / 10 - ostatak broja bez poslednje cifre
		}
		return broj % 10 + zbirCifara(broj / 10);
	}
	public int proizvodCifara(int broj) {
		if(broj == 0) {
			return 0;
		}
		return proizvodCifaraR(Math.abs(broj));
	}
	
	public int proizvodCifaraR(int broj) {
		if(broj == 0) {
			return 1;
		}
		return broj % 10 * proizvodCifaraR(broj / 10);
	}
	
	public void ispisiNiz(int[] niz) {
		if(niz == null) {
			System.out.println("Niz ne postoji!");
			return;
		}
		if(niz.length == 0) {
			System.out.println("Niz je prazan!");
			return;
		}
		System.out.print("Niz je: ");
		ispisiNizR(niz, 0);
	}
	
	private void ispisiNizR(int[] niz, int index) {
		if(index == niz.length) {
			System.out.println();
			return;
		}
		
		System.out.print(niz[index] + " ");
		ispisiNizR(niz, index + 1);
	}
	public int zbirElemenataNiza(int[] niz) {
		if(niz == null) {
			throw new RuntimeException("Niz ne postoji");
		}
		if(niz.length == 0) {
			throw new RuntimeException("Niz je prazan");
		}
		return zbirElemenataNizaR(niz, 0);
	}
	
	private int zbirElemenataNizaR(int[] niz, int index) {
		if(index == niz.length) {
			return 0;
		}
		return niz[index] + zbirElemenataNizaR(niz, index + 1);
	}
}
