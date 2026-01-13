package br.com.alura.demo.Principal;

import br.com.alura.demo.model.DadosEpisodios;
import br.com.alura.demo.model.DadosSerie;
import br.com.alura.demo.model.DadosTemporada;
import br.com.alura.demo.model.Episodios;
import br.com.alura.demo.service.ConsumoApi;
import br.com.alura.demo.service.ConverteDados;

import javax.management.PersistentMBean;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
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
//        System.out.println(dados);

        List<DadosTemporada> temporadas = new ArrayList<>();

        for (int i = 1; i<=dados.totalTemporadas();i++){
            json = consumo.obterDados(ENDERECO + nomeSerie.replace(" ", "+") + "&season=" + i + API_KEY);
            DadosTemporada dadosTemporada = conversor.obterDados(json, DadosTemporada.class);
            temporadas.add(dadosTemporada);
        }
//        temporadas.forEach(System.out::println);

//        for(int i =0; i < dados.totalTemporadas(); i++){
//            List<DadosEpisodios> episodiosTemporada = temporadas.get(i).episodios();
//            for(int j = 0; j < episodiosTemporada.size(); j++){
//                System.out.println(episodiosTemporada.get(j).titullo());
//            }
//        }

//        temporadas.forEach(t -> t.episodios().forEach(e ->System.out.println(e.titullo())));

        List<DadosEpisodios> dadosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                .collect(Collectors.toList());

//        System.out.println("\nTop 5 episódios");
//        dadosEpisodios.stream()
//                .filter(e ->!e.avalicao().equalsIgnoreCase("N/A"))
//                .peek(e -> System.out.println("Primeiro filtro(N/A " + e))
//                .sorted(Comparator.comparing(DadosEpisodios::avalicao).reversed())
//                .peek(e -> System.out.println("Ordenação " + e))
//                .limit(5)
//                .peek(e -> System.out.println("Limite " + e))
//                .map(e -> e.titullo().toUpperCase())
//                .peek(e -> System.out.println("Mapeamento " + e))
//                .forEach(System.out::println);

        List<Episodios> episodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream()
                .map(d -> new Episodios(t.numero(),d))
                ).collect(Collectors.toList());

        episodios.forEach((System.out::println));

//        System.out.println("Digete um trecho do titulo do episódio ");
//        var trechoTitulo = leitura.next();
//        Optional<Episodios> episodioBuscado = episodios.stream()
//                .filter(e -> e.getTitullo().toUpperCase().contains(trechoTitulo.toUpperCase()))
//                .findFirst();
//
//        if (episodioBuscado.isPresent()){
//            System.out.println("Episodio encontrado!");
//            System.out.println("Temporada" + episodioBuscado.get().getTemporada());
//        }else{
//            System.out.println("Episódio não encontrado! ");
//        }

//        System.out.println("A partir de que anos você  deseja ver os episodios?  ");
//        var ano = leitura.nextInt();
//        leitura.nextLine();
//
//        LocalDate dataBusca = LocalDate.of(ano,1,1);
//
//        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//        episodios.stream()
//                .filter(e -> e.getDataLancamento() != null && e.getDataLancamento().isAfter(dataBusca))
//                .forEach(e -> System.out.println(
//                        "temporada:  " + e.getTemporada() +
//                                "Episódio: "+ e.getTemporada() +
//                                "Data lançamento: " + e.getDataLancamento().format(formatador)
//                ));

        Map<Integer, Double> avaliacoesPorTemporadas = episodios.stream()
                .filter(e -> e.getAvalicao()>0.0)
                .collect(Collectors.groupingBy(Episodios::getTemporada
                        ,Collectors.averagingDouble(Episodios::getAvalicao)));
        System.out.println(avaliacoesPorTemporadas);

        DoubleSummaryStatistics est = episodios.stream()
                .filter(e -> e.getAvalicao() > 0.0)
                .collect(Collectors.summarizingDouble(Episodios::getAvalicao));
        System.out.println("Média " + est.getAverage());
        System.out.println("O melhor episódio " + est.getMax());
        System.out.println("O pior episódio " + est.getMin());
        System.out.println("Quantidade " + est.getCount());


    }
}
