package JSLista;

public class Test {

	public static void main(String[] args) {
//		Cvor c1 = new Cvor();
//		Cvor c2 = new Cvor();
//		Cvor c3 = new Cvor();
//		
//		c1.podatak = 1;
//		c1.sledeci = c2;
//		
//		c2.podatak = 2;
//		c2.sledeci = c3;
//		
//		c3.podatak = 3;
//		c3.sledeci = null;
		
		JSLista lista = new JSLista(7,7,7);
//		
//		lista.printList();
//		lista.setNaIndeks(3, 2);
//		lista.printList();
		
//		for(int i = 0; i < lista.brojElemenata(); i++) {
//			if(i % 2 == 0) {
//				lista.setNaIndeks(i, 10);
//			}
//		}
		lista.printList();
//		System.out.println(lista.contains(5));
//		lista.ubaciNaIndeks(0, 10);
//		System.out.println(lista.izbaciSaIndeksa(3));
//		lista.sortiranoUbacivanje1(10);
//		lista.sortiranoUbacivanje2(4);
		lista.izbaciBroj(7);
		lista.printList();
		

	}

}
