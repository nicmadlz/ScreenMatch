package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.model.DadosEpisodio;
import br.com.alura.screenmatch.model.DadosSerie;
import br.com.alura.screenmatch.model.DadosTemporada;
import br.com.alura.screenmatch.service.ConsumoAPI;
import br.com.alura.screenmatch.service.ConverteDados;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public void exibeMenu(){
        Scanner in = new Scanner(System.in);
        ConsumoAPI consumoAPI = new ConsumoAPI();
        ConverteDados conversor = new ConverteDados();

        final String endereco = "https://www.omdbapi.com/?t=";
        final String apiKey = "&apikey=d7d28a06";

        System.out.println("Digite o nome da série para busca: ");
        var nomeSerie = in.nextLine();
        var json = consumoAPI.obterDados(endereco + nomeSerie.replace(" ", "+") + apiKey);

        DadosSerie dados = conversor.obterDados(json,DadosSerie.class);

        System.out.println(dados);

        List<DadosTemporada> temporadas = new ArrayList<>();

        for(int i = 1; i<=dados.totalTemporadas(); i++){

            json = consumoAPI.obterDados(endereco + nomeSerie.replace(" ", "+")+ "&season=" + i + apiKey);
            DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
        }
        temporadas.forEach(System.out::println);

        temporadas.forEach(t -> t.episodios().forEach(e -> System.out.println(e.titulo())));
    }
}
