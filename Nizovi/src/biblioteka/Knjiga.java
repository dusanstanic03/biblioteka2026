package biblioteka;

import java.util.List;

public class Knjiga {
	private String naslov;
	private Long isbn;
	private List<Autor> autori;
	
	public String getNaslov() {
		return naslov;
	}
	public void setNaslov(String naslov) {
		this.naslov = naslov;
	}
	public Long getIsbn() {
		return isbn;
	}
	public void setIsbn(Long isbn) {
		this.isbn = isbn;
	}
	public List<Autor> getAutori() {
		return autori;
	}public void setAutori(List<Autor> autori) {
		this.autori = autori;
	}
	
}
