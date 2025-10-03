package mrbet;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		MrBetFachada mrfachada = new MrBetFachada();
		Scanner sc = new Scanner(System.in);
		String escolha = "";
		while (true) {
			escolha = menu(sc);
			if (escolha.equals("!")) {
				System.out.println("Por hoje é só, pessoal!");
				break;
			}
			comando(escolha, mrfachada, sc);
		}
	}
	private static String menu(Scanner sc) {
		System.out.println(
				"\n---\nMR.BET\n" + 
						"(M)Minha inclusão de times\n" + 
						"(R)Recuperar time\n" + 
						"(.)Adicionar campeonato\n" + 
						"(B)Bora incluir time em campeonato e Verificar se time está em campeonato\n" +
						"(E)Exibir campeonatos que o time participa\n" +
						"(T)Tentar a sorte e status\n" +
						"(!)Já pode fechar o programa!\n" + 
						"\n" + 
						"Opção> ");
		return sc.next().toUpperCase();
	}
	private static void comando(String opcao, MrBetFachada mrfachada, Scanner sc) {
		switch (opcao) {
		case "M":
			adicionaTime(mrfachada, sc);
			break;
		case "R":
			recuperaTime(mrfachada,sc);
			break;
		case ".":
			adicionaCampeonato(mrfachada, sc);
			break;
		case "B":
			adicionaTimeEmCampeonato(mrfachada, sc);
			break;
		case "E":
			listarCampeonatosDoTime(mrfachada,sc);
			break;
		case "T":
			adicionarApostas(mrfachada,sc);
			break;
		default:
			System.out.println("Opção inválida!");
		}
	}
	private static void adicionaTime(MrBetFachada mrfachada, Scanner sc) {
		 System.out.print("Código: ");
	     String codigo = sc.next();
	     sc.nextLine();
	     System.out.print("Nome: ");
	     String nome = sc.nextLine();
	     System.out.print("Mascote: ");
	     String mascote = sc.nextLine();
	     if (codigo == null || codigo.isBlank() || nome == null || nome.isBlank() || mascote == null || mascote.isBlank()) {
			throw new IllegalArgumentException("Nao pode adicionar o vazio");
	     }
	     System.out.println(mrfachada.incluirTime(codigo, nome, mascote));
	}
	private static void recuperaTime(MrBetFachada mrfachada, Scanner sc) {
		System.out.print("Código: ");
        String codigo = sc.next();
        if (codigo == null || codigo.isBlank()) {
        	throw new IllegalArgumentException("Nao pode adicionar o vazio");
        }
        System.out.println(mrfachada.recuperarTime(codigo));
	}
	
	private static void adicionaCampeonato(MrBetFachada mrfachada, Scanner sc) {
		System.out.print("Campeonato: ");
	    sc.nextLine();
	    String nome = sc.nextLine();
	    System.out.print("Participantes: ");
	    String particip = sc.nextLine();
	    if(nome == null || nome.isBlank() || particip == null || particip.isBlank()) {
	    	throw new IllegalArgumentException("Nao pode adicionar o vazio");
		}
	    int participantes = Integer.parseInt(particip);
	    System.out.println(mrfachada.incluirCampeonato(nome, participantes));
	}
	
	private static void adicionaTimeEmCampeonato(MrBetFachada mrfachada, Scanner sc) {
		System.out.print("(I) Incluir time em campeonato ou (V) Verificar se time está em campeonato? ");
		String subopcao = sc.next().toUpperCase();
		System.out.print("Código: ");
	    String codigo = sc.next();
	    System.out.print("Campeonato: ");
	    sc.nextLine();
	    String campeonato = sc.nextLine();
	    if(codigo == null || codigo.isBlank() || campeonato == null || campeonato.isBlank()) {
	    	throw new IllegalArgumentException("Nao pode adicionar o vazio");
	    }
	    if(subopcao.equals("I")) {
	    	System.out.println(mrfachada.incluirTimeCampeonato(codigo, campeonato));
	    }
	    else if(subopcao.equals("V")) {
	    	System.out.println(mrfachada.verificaTimeCampeonato(codigo, campeonato));
	    }
	    else {
	    	System.out.println("Opção Inválida!");
	    }
	}
	private static void listarCampeonatosDoTime(MrBetFachada mrfachada, Scanner sc) {
		 System.out.print("Código: ");
	     String codigo = sc.next();
	     if(codigo == null || codigo.isBlank()) {
	    	 throw new IllegalArgumentException("Nao pode adicionar o vazio");
		 }
	     System.out.println(mrfachada.campsParticipando(codigo));
	}
	private static void adicionarApostas(MrBetFachada mrfachada, Scanner sc) {
		System.out.print("(A)Apostar ou (S)Status das Apostas? ");
		String subopcao = sc.next().toUpperCase();
		if(subopcao.equals("A")) {
			System.out.print("Código: ");
		    String codigo = sc.next();
		    System.out.print("Campeonato: ");
		    sc.nextLine();
		    String campeonato = sc.nextLine();
		    System.out.print("Colocação: ");
		    int colocacao = sc.nextInt();
		    System.out.print("Valor da Aposta: R$");
		    double preco = sc.nextDouble();
		    System.out.println(mrfachada.tentarSorte(codigo, campeonato, colocacao, preco));
		}
		else if(subopcao.equals("S")) {
			System.out.println(mrfachada.statusAposta());
		}
		else {
			System.out.println("Opção Inválida!");
		}
	}
}

