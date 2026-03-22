package nizovi;

public class Test {

	public static void main(String[] args) {
		Niz niz1 = new Niz(10);
//		niz1.ubaciNaKraj(5);
//		niz1.ubaciNaKraj(2);
//		niz1.ubaciNaKraj(3);
//		niz1.printNiz();
		niz1.ubaciNaKraj(1, 7, 5);
		niz1.printNiz();
//		System.out.println("\n" + niz1.maxNiza());
		//System.out.println(niz1.maxNegativanElement());
//		niz1.ubaciNaPocetak(10);
//		niz1.ubaciNaIndeks(10, 0);
//		niz1.ubaciSortirano(100);
//		niz1.sortirajNiz();
//		niz1.printNiz();
//		System.out.println(niz1.frekvencija(1));
//		System.out.println(Niz.frekvencija(1, niz1.niz));
		int[] niz2 = {1, 3 , 5, 6};
		int[] niz3 = {2, 4 ,7, 8};
//		niz1.unija(niz2, niz3);
//		niz1.spajanjeSortiranihNizova(niz2, niz3);
		System.out.println(niz1.zbirTriNajvecaJedanProlaz());
		niz1.printNiz();
	}

}
