package mrbet;
import java.util.HashSet;
import java.util.Objects;
/**
 * Responsável por armazenar as informações de um campeonato e de 
 * armazenar os times que compõe o campeonato
 */
public class Campeonato {
	private String nome; // indentificador nome do campeonato
	private int participantes; // quantidade de participantes
	private HashSet<Time> listaTimes; // lista de times com indetificador unico
	/**
	 * Construtor responsavel por incializar atributos de Campeonato
	 * @param nome indentificador de campeonato
	 * @param participantes quantidade de participante no campeonato
	 */
	public Campeonato(String nome, int participantes) {
		if(nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		this.nome = nome;
		this.participantes = participantes;
		this.listaTimes = new HashSet<>();
	}
	
	/**
	 * Cadastrar time na lista
	 * @param time indentificador de time
	 * @return se permitir adicionar time return true se não false
	 */
	public boolean adicionarTime(Time time) {
		if(listaTimes.size() < participantes) {
			listaTimes.add(time);
			return true;
		}
		return false;

	}
	
	/**
	 * Buscar time na lista de times
	 * @param codTime indetificador de time 
	 * @return se time existe na lista return true se não false
	 */
	public boolean verificarTime(Time codTime) {
		return listaTimes.contains(codTime);
	}

	public String getNome() {
		return nome;
	}
	
	public int getParticipantes() {
		return participantes;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nome);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Campeonato other = (Campeonato) obj;
		return Objects.equals(nome, other.nome);
	}
	/**
	 * Lista os dados de campeonato
	 * @return String formatada de campeonato
	 */
	@Override
	public String toString() {
		return "* "+ nome + " - " + listaTimes.size() +"/"+ participantes;
	}
}