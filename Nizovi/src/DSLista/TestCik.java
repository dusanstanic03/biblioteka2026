package DSLista;

public class TestCik {

	public static void main(String[] args) {
		DSCiklicna lista = new DSCiklicna();
		lista.ubaciNaPocetak(1);
		lista.ubaciNaPocetak(2);
		lista.ubaciNaPocetak(3);
		lista.ubaciNaKraj(50);
		lista.ubaciNaKraj(90);


		lista.printList();
	}

}
