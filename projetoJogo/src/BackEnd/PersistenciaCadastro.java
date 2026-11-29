package BackEnd;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.util.ArrayList;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;




public class PersistenciaCadastro {
	
	static Jogador contaLogada;
	static entrada contas = new entrada();
	static FileWriter arquivo;
	static Gson gson = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();		
	public static void setContaLogada(Jogador conta) {
		contaLogada = conta;
	}
	
	public static void Cadastrar(Jogador conta) {
		
		try { 	
			refreshArray();
			contas.contasCadastradas.add(conta);
			String entrada = gson.toJson(contas.contasCadastradas);
			arquivo = new FileWriter("contas.json");
			BufferedWriter out = new BufferedWriter(arquivo);	
			out.write(entrada);
			out.flush();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void Inicializar() {
		
		try {
			arquivo = new FileWriter("contas.json", true);
			refreshArray();
			
		}catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	/*
	public static Jogador getCadastro(String user) throws Exception {
		
		try (FileReader reader = new FileReader("contas.json")){
			
			Jogador conta = gson.fromJson(reader, Jogador.class);
			return conta;
			
		} catch (Exception e) {
			throw e;
		}
		
	}
	*/
	private static void refreshArray() throws Exception {
		
		try (FileReader reader = new FileReader("contas.json")){
			ArrayList<Jogador> lista = gson.fromJson(reader, new TypeToken<ArrayList<Jogador>>(){}.getType());
			if (lista == null) {
				lista = new ArrayList<>();
			}
			contas.contasCadastradas = lista;
		
		} catch (Exception e) {
			throw e;
		}
	}
	
	public static Jogador getConta(String usuario, String senha) throws Exception{
		try {
			refreshArray();
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		for (Jogador x : contas.contasCadastradas) {
			if (x.getLogin().equals(usuario)) {
				if (x.getSenha().equals(senha)){
					return x;
				}
			}
		}
		throw new ContaNaoEncontradaException();
	}
	
	private static class entrada{
		private ArrayList<Jogador> contasCadastradas = new ArrayList<>();
	}
	
	
}