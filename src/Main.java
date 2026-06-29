import Model.Serie;
import Service.ApiService;
import Service.JsonService;

public class Main {
    public static void main(String[] args) {

        ApiService api = new ApiService();

        String json = api.buscar("dark");

        Serie serie = new Serie();

        serie.setNome(JsonService.pegarValor(json, "name"));
        serie.setIdioma(JsonService.pegarValor(json, "language"));
        serie.setStatus(JsonService.pegarValor(json, "status"));
        serie.setEstreia(JsonService.pegarValor(json, "premiered"));
        serie.setTermino(JsonService.pegarValor(json, "ended"));

        System.out.println("Nome: " + serie.getNome());
        System.out.println("Idioma: " + serie.getIdioma());
        System.out.println("Status: " + serie.getStatus());
        System.out.println("Estreia: " + serie.getEstreia());
        System.out.println("Término: " + serie.getTermino());
    }
}