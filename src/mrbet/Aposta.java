package mrbet;
import java.text.NumberFormat;
import java.util.Locale;
/**
 * Responsável por armazenar os dados de uma aposta se relacionando 
 * com o campeonato e o time ao qual a aposta está sendo feita
 */
public class Aposta {
	private int colocacao; // posicao da aposta 
	private double preco; // valor da aposta
	private Time time_apostado; // time escolhido para aposta
	private Campeonato camp_apostado; // campeonato escolhido para apoasta
	
	/**
	 * Construtor que inicializa os atributos de Aposta
	 * @param time time escolhido para aposta
	 * @param camp campeonato escolhido para aposta
	 * @param colocacao posicao da aposta
	 * @param preco valor da aposta
	 */
	public Aposta(Time time, Campeonato camp,int colocacao, double preco) {
		this.colocacao = colocacao;
		this.preco = preco;
		this.time_apostado = time;
		this.camp_apostado = camp;
	}
	/**
	 * Listar dados de aposta
	 * @return String formatada da aposta com todos os seus dados
	 */
	@Override
	public String toString() {
		NumberFormat formato = NumberFormat.getNumberInstance(Locale.US);
	    formato.setMinimumFractionDigits(1);
	    formato.setMaximumFractionDigits(1);

		return "[" + time_apostado.getCodigo() + "] " + time_apostado.getNome() + " / " + time_apostado.getMascote() + " | " 
	             + camp_apostado.getNome() + " - " + colocacao + "/" + camp_apostado.getParticipantes() + " | "
	             + "R$" + formato.format(preco);
	}
	
	
}
