package DSLista;

public class Test {

	public static void main(String[] args) {
		DSCvor c1 = new DSCvor();
		DSCvor c2 = new DSCvor();
		DSCvor c3 = new DSCvor();
		
		c1.podatak = 1;
		c1.sledeci = c2;
//		c1.prethodni = null;  // Ovo ne mora da se pise jer je po default null ili 0
		
		c2.podatak = 2;
		c2.prethodni = c1;
		c2.sledeci = c3;
		
		c3.podatak = 3;
		c3.prethodni = c2;
//		c3.sledeci = null; // takodje ne mora da se pise
		
		DSLista lista = new DSLista(10,15,12);
//		lista.prvi = c1;
//		
//		lista.printList();
//		lista.ispisUnazad();
		lista.ubaciNaPocetak(1);
		lista.ubaciNaPocetak(2);
		lista.ubaciNaPocetak(3);
		lista.ubaciNaKraj(8);
		lista.printList();
		lista.ispisUnazad();

		
		
	}

}
