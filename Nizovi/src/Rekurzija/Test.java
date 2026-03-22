package Rekurzija;

import labis.exception.LabisException;
import labis.liste.AJSLista;
import labis.test.ListGenerator;

public class Test {
	
	public static void main(String[] args) {
		RekurzijaFunkcije r = new RekurzijaFunkcije();
		r.ispisiDoNule(3);
		System.out.println();
		System.out.println(r.faktorijel(4));
		System.out.println(r.zbirCifara(1012));
		System.out.println(r.proizvodCifara(-124));
		
		JSLista lista = new JSLista();
		int[] niz = {1,2,3,4,5};
		ListGenerator.napraviJSListuCommon(lista, niz, false);
		
		r.ispisiNiz(niz);
		//System.out.println(r.zbirElemenataNiza(niz));
		
		lista.printListu();
		lista.printListuUnazad();
		System.out.println();
		try {
			System.out.println(lista.brojElemenataJSListe());
		} catch (LabisException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(lista.zbirElemenataJSListe());
		System.out.println(lista.proizvodElJSListe());
	}
		
}
