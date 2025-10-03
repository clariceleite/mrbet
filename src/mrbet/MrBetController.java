package mrbet;
import java.util.HashMap;
import java.util.ArrayList;
/**
 * Controlador principal do sistema MrBet, responsável por gerenciar times, campeonatos e apostas. 
 * Atua como intermediária entre a interface do usuário e as regras de negócio.
 * 
 */
public class MrBetController {
	private HashMap<String, Time> times; //mapa que armazena times cadastardos (chave:codigo time)
	private HashMap<String, Campeonato> campeonatos; //mapa que armazena campeonatos castrados (chave: nome campeonato)
	private ArrayList<Aposta> apostas; //lista armazena as apostas cadastradas em ordem sequencial
	
	/**
	 * Construtor que inicializa atributos que armazenam os times, campeonatos e as apostas 
	 */
	public MrBetController() {
		this.times = new HashMap<>(); 
		this.campeonatos = new HashMap<>();
		this.apostas = new ArrayList<>();
	}
	/**
	 *  Cadastra um novo time
	 *  @param codigo indentificador de time
	 *  @param nome nome do time
	 *  @param mascote nome do mascote do time
	 *  @eturn se time foi ou não cadastrado
	 */
	public String adicionarTime(String codigo, String nome, String mascote){
		if (codigo == null || codigo.isBlank() || nome == null || nome.isBlank() || mascote == null || mascote.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		Time t = new Time(codigo, nome, mascote);
		if (temTime(codigo)) return "TIME JA EXISTE!";
		else {
			times.put(codigo, t);
			return "INCLUSAO REALIZADA!";
		}
	}
	/**
	 *  Recupera informações de um time
	 *  @param codigo indentificador do time
	 *  @return formatação das informações do time
	 */
	public String encontrarTime(String codigo){
		if(codigo == null || codigo.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		if (!temTime(codigo)) return "TIME NAO EXISTE!";
		return times.get(codigo).toString();
	}
	/**
	 *  Cadastra novo campeonato
	 *  @param nome_campeonato indentificador do campeonato 
	 *  @param participantes quantidade de participantes no campeonato
	 *  @return se campeonato foi ou não cadastrado
	 */
	public String adicionarCampeonato(String nome_campeonato, int participantes) {
		if (nome_campeonato == null || nome_campeonato.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
	    }
	
		if (temCampeonato(nome_campeonato)) return "CAMPEONATO JA EXISTE!";
		Campeonato c = new Campeonato(nome_campeonato, participantes);
		campeonatos.put(nome_campeonato, c);
		return "CAMPEONATO ADICIONADO!";
	}
	/**
	 *  Insere time em campeonato
	 *  @param codTime codigo do time
	 *  @param nomeCamp nome do campeonato
	 *  @return se o time pode ou nâo ser incluido em campeonato
	 */
	public String adicionarTimeEmCampeonato(String codTime, String nomeCamp) {
		if (codTime == null || codTime.isBlank() || nomeCamp == null || nomeCamp.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
	    }
		if (!temTime(codTime)) {
			throw new IllegalArgumentException("O TIME NAO EXISTE!");
		}
		if (!temCampeonato(nomeCamp)) {
			throw new IllegalArgumentException("CAMPEONATO NAO EXISTE!");
		}
		
		String chave = buscarChaveCorreta(nomeCamp);
		Campeonato camp = campeonatos.get(chave);
		Time t = times.get(codTime);
		
		if (camp.verificarTime(t)) {
			return "O TIME JA FOI INCLUIDO ANTERIORMENTE!";
		}
		camp.adicionarTime(t);
		return "TIME INCLUIDO NO CAMPEONATO!";
	}	
	/**
	 *  Verifica se time esta em campeonato
	 *  @param codTime codigo do time
	 *  @param nomeCamp nome do campeonato
	 *  @return se o time esta ou nâo no campeonato
	 */
	public String encontrarTimeNoCampeonato(String codTime, String nomeCamp) {
		if (codTime == null || codTime.isBlank() || nomeCamp == null || nomeCamp.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		if (!temTime(codTime)) {
			throw new IllegalArgumentException("O TIME NAO EXISTE!");
		}
		if (!temCampeonato(nomeCamp)) {
			throw new IllegalArgumentException("O CAMPEONATO NAO EXISTE!");
		}
		String chave = buscarChaveCorreta(nomeCamp);
		Campeonato camp = campeonatos.get(chave);
		Time t = times.get(codTime);
		
		if (camp.verificarTime(t)){
			return "O TIME ESTA NO CAMPEONATO!";
		}
		return "O TIME NAO ESTA NO CAMPEONATO!";
	}
	/**
	 *  Listar campeonatos dos times
	 *  @param codTime codigo do time
	 *  @return String formatada dos campeonatos dos times
	 */
	public String verificarCampeonatosDeTime(String codTime) {
		if (codTime == null || codTime.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		if (!temTime(codTime)) {
			throw new IllegalArgumentException("O TIME NAO EXISTE!");
		}
		return formatacaoCampeonato(codTime);
	}
	/*
	 *  Registrar apostas
	 *  @param codTime codigo do time
	 *  @param nomeCamp nome do campeonato
	 *  @param colocacao posicao da aposta
	 *  @param preco valor apostado
	 *  @return se aposta foi registrada ou não
	 */
	public String cadastrarAposta(String codTime, String nomeCamp, int colocacao, double preco) {
		if (codTime == null || codTime.isBlank() || nomeCamp == null || nomeCamp.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
		if (!temTime(codTime)) {
			throw new IllegalArgumentException("O TIME NAO EXISTE!");
		}
		if (!temCampeonato(nomeCamp)) {
			throw new IllegalArgumentException("CAMPEONATO NAO EXISTE!");
		}
		
		Time t = times.get(codTime);
		Campeonato c = campeonatos.get(nomeCamp);
		
		if (!c.verificarTime(t)) {
	        return "O TIME NAO ESTA NO CAMPEONATO!";
	    }
		if (!temColocacao(colocacao, c)) {
		    return "APOSTA NAO REGISTRADA!";
		}
		if (preco <= 0) {
	        return "APOSTA NAO REGISTRADA!";
	    }
		
		Aposta a = new Aposta(t, c, colocacao, preco);
		apostas.add(a);
		return "APOSTA REGISTRADA!";
	}
	
	/*
	 * Listar as apostas cadastradas
	 * @return String formatada de todas as apostas cadastradas de forma sequencial
	 */
	public String listarApostas() {
		if (apostas.size() == 0) {
		    return "NAO TEM APOSTAS REGISTRADAS!";
		}
		String saida = "Apostas:";
		for (int i = 0; i < apostas.size(); i++) {
			saida += " | " + (i + 1) + ". " + apostas.get(i).toString();
		}
		return saida;
	}
	
	/**
	 * Procura se existe uma chave igual em campeonato 
	 * ignorando letras maiúsculas e minúsculas.
	 * @param nomeCamp chave de campeonato
	 * @return retorna a chave correta encontrada na lista.
	 */
	private String buscarChaveCorreta(String nomeCamp) {
		String chaveCorreta = "";
		for(String c : campeonatos.keySet()) {
			if(c.equalsIgnoreCase(nomeCamp)) {
				chaveCorreta = c;
				break;
			}
		}
		return chaveCorreta;
		
	}
	/**
	 * Formatação de saida dos campeonatos em que time faz parte.
	 * @param codTime chave de time
	 * @return String formatada dos campeonatos que o time participa.
	 */
	private String formatacaoCampeonato(String codTime) {
		Time t = times.get(codTime);
		String resultado = "";
		for (Campeonato camp : campeonatos.values()) {
			if (camp.verificarTime(t)) {
	            resultado += " | ";
	            resultado += camp.toString();
	        }
	    }
	    if (resultado.equals("")) {
	        return "O TIME NAO ESTA EM NENHUM CAMPEONATO!";
	    }
	    return "Time: " + codTime + " | Campeonatos do " + t.getNome() + resultado;
	}
	
	private boolean temColocacao(int colocacao, Campeonato campeonato) {
		return colocacao > 0 && colocacao <= campeonato.getParticipantes();
	}
	/**
	 * Busca pela chave se existe o Campeonato ignorando letras
	 * maiúsculas e minúsculas no map de times.
	 * @param c chave de campeonatos
	 * @return se cotem campeonato no map retorna true se nao false 
	 */
	private boolean temCampeonato(String c){
		for(String chave : campeonatos.keySet()) {
			if(chave.equalsIgnoreCase(c)) {
				return true;
			}
		}
		return false;
	}
	/**
	 * Busca pela chave se existe o time no map de times.
	 * @param t chave de time
	 * @return se contem time no map retorna true se nao false. 
	 */
	private boolean temTime(String t){
		return times.containsKey(t);
	}
}
