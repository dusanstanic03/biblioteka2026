package JSListaPon;


public class TestPon {

	public static void main(String[] args) {
		JSLista lista = new JSLista(4,4,1,2,2,3);
		lista.printList(lista.prvi);
		System.out.println(lista.brojElemenata());
		lista.izbaciBroj(2);
		lista.printList(lista.prvi);
	}

}
