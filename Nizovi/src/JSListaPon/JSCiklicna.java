package JSListaPon;

public class JSCiklicna {
	Cvor prvi;
	
	
	public void printList() {
		if(prvi == null) {
			System.out.println("Lista je prazna");
			return;
		}
		System.out.println("Lista je: ");
		Cvor pom = prvi;		
		do {
			System.out.print(pom.podatak);
			pom = pom.sledeci;
		}while(pom != prvi);
	}
	
	public void ubaciNaPocetak(int broj) {
		Cvor novi = new Cvor();
		novi.podatak = broj;
		if(prvi == null) {
			prvi = novi;
			novi.sledeci = novi;
			return;
		}
		Cvor pom = prvi;
		do {
			pom = pom.sledeci;
		}while(pom.sledeci != prvi);
		pom.sledeci = novi;
		novi.sledeci = prvi;
		prvi = novi;
	}
	public void ubaciNaKraj(int broj) {
		Cvor novi = new Cvor();
		novi.podatak = broj;
		if(prvi == null) {
			prvi = novi;
			novi.sledeci = novi;
			return;
		}
		Cvor pom = prvi;
		do {
			pom = pom.sledeci;
		}while(pom.sledeci != prvi);
		pom.sledeci = novi;
		novi.sledeci = prvi;
	}
	
	
}
