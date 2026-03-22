package JSLista;

public class TestCik {

	public static void main(String[] args) {
		JSCiklicna lista = new JSCiklicna();
		Cvor c1 = new Cvor();
		Cvor c2 = new Cvor();
		Cvor c3 = new Cvor();
		Cvor c4 = new Cvor();
		
		
//		c1.podatak = 1;
//		c1.sledeci = c2;
//		
//		c2.podatak = 2;
//		c2.sledeci = c3;
//		
//		c3.podatak = 3;
//		c3.sledeci = c4;
//		
//		c4.podatak = 4;
//		c4.sledeci = c1;
//		
//		lista.prvi = c1;
		lista.printList();
//		lista.ubaciNaPocetak(5);
//		lista.ubaciNaPocetak(7);
		lista.ubaciNaKraj(19);
		lista.printList();
	}

}
