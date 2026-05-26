package br.com.alura.streaming;

import br.com.alura.streaming.model.DadosSerie;
import br.com.alura.streaming.service.ConsumoApi;
import br.com.alura.streaming.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StreamingApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(StreamingApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoApi();
        var json = consumoApi.obterDados("https://www.omdbapi.com/?t=the+mentalist&apikey=20b868e4");
        System.out.println(json);
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = (DadosSerie) conversor.ObterDados(json, DadosSerie.class);
        System.out.println(dados);
    }
}
