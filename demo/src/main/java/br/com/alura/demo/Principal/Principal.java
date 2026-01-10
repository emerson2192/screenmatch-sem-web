package br.com.alura.demo.Principal;

import br.com.alura.demo.model.DadosEpisodios;
import br.com.alura.demo.model.DadosSerie;
import br.com.alura.demo.model.DadosTemporada;
import br.com.alura.demo.model.Episodios;
import br.com.alura.demo.service.ConsumoApi;
import br.com.alura.demo.service.ConverteDados;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;


public class Principal {

    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor =  new ConverteDados();
    private final  String API_KEY= "&apikey=e3c650b9";
    private final String ENDERECO ="http://www.omdbapi.com/?t=";


    public void exibeMenu() {
        System.out.println("Digite o nome da série para buscar ");
        var nomeSerie = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + API_KEY);
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        System.out.println(dados);

        List<DadosTemporada> temporadas = new ArrayList<>();

        for (int i = 1; i<=dados.totalTemporadas();i++){
            json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + "&season=" + i + API_KEY);
            DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
        }
        temporadas.forEach(System.out::println);

//        for(int i =0; i < dados.totalTemporadas(); i++){
//            List<DadosEpisodios> episodiosTemporada = temporadas.get(i).episodios();
//            for(int j = 0; j < episodiosTemporada.size(); j++){
//                System.out.println(episodiosTemporada.get(j).titullo());
//            }
//        }

        temporadas.forEach(t -> t.episodios().forEach(e ->System.out.println(e.titullo())));

        List<DadosEpisodios> dadosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                .collect(Collectors.toList());

        System.out.println("\nTop 5 episódios");
        dadosEpisodios.stream()
                .filter(e ->!e.avalicao().equalsIgnoreCase("N/A"))
                .sorted(Comparator.comparing(DadosEpisodios::avalicao).reversed())
                .limit(5)
                .forEach(System.out::println);
        List<Episodios> episodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream()
                .map(d -> new Episodios(t.numero(),d))
                ).collect(Collectors.toList());

        episodios.forEach((System.out::println));

        System.out.println("A partir de que anos você  deseja ver os episodios?  ");
        var ano = leitura.nextInt();
        leitura.nextLine();

        LocalDate dataBusca = LocalDate.of(ano,1,1);

        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        episodios.stream()
                .filter(e -> e.getDataLancamento() != null && e.getDataLancamento().isAfter(dataBusca))
                .forEach(e -> System.out.println(
                        "temporada:  " + e.getTemporada() +
                                "Episódio: "+ e.getTemporada() +
                                "Data lançamento: " + e.getDataLancamento().format(formatador)
                ));

    }
}
