package BackEnd;

import java.io.BufferedWriter;
import java.io.FileWriter;

import com.google.gson.*;

public class PersistenciaCadastro {
	
	static FileWriter arquivo;
	static Gson gson = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();	
	
	public static void Cadastrar(Usuario conta) {
		String output = gson.toJson(conta);
		System.out.println(output);
		
		try { 	
			BufferedWriter out = new BufferedWriter(arquivo);
			out.write(output);
			System.out.println("Escreveu");
			out.flush();
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void Inicializar() {
		try {
			arquivo = new FileWriter("contas.json",true);
			
		}catch (Exception e) {
			
			System.out.println("erro");
		}
	}
}