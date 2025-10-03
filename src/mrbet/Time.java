package mrbet;

import java.util.Objects;
/**
 * Responsável por armazenar as informações de um time.
 */
public class Time {
	private String codigo; // indentificador de time
	private String nome; // nome de time
	private String mascote; // nome do mascote
	/**
	 * Contrutor responsavel por incializar atributos de time
	 * @param codigo indentificador de time
	 * @param nome nome do time
	 * @param mascote nome do mascote do time
	 */
	public Time(String codigo, String nome, String mascote) {
		if(codigo == null || codigo.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		if(nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		if(mascote == null || mascote.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		this.codigo = codigo;
		this.nome = nome;
		this.mascote = mascote;
	}

	public String getMascote() {
		return mascote;
	}

	public String getNome() {
		return nome;
	}
	public String getCodigo() {
		return codigo;
	}
	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Time other = (Time) obj;
		return Objects.equals(codigo, other.codigo);
	}
	/**
	 * Lista os dados do time
	 * @return String formatada de Time
	 */
	@Override
	public String toString() {
		return "[" + codigo + "] " + nome + " / "+  mascote;
	}
	
}

