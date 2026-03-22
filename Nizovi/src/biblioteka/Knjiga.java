package biblioteka;

import java.util.List;
import java.util.Objects;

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
	@Override
	public int hashCode() {
		return Objects.hash(autori, isbn, naslov);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Knjiga other = (Knjiga) obj;
		return Objects.equals(autori, other.autori) && Objects.equals(isbn, other.isbn)
				&& Objects.equals(naslov, other.naslov);
	}
	
}
