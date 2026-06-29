package Service;

public class JsonService {

    public static String pegarValor(String json, String chave) {
        String busca = "\"" + chave + "\":";
        int inicio = json.indexOf(busca);

        if (inicio == -1) {
            return "";
        }

        inicio += busca.length();

        while (inicio < json.length() && json.charAt(inicio) == ' ') {
            inicio++;
        }

        if (json.charAt(inicio) == '"') {
            inicio++;
            int fim = json.indexOf("\"", inicio);
            return json.substring(inicio, fim);
        }

        int fim = json.indexOf(",", inicio);
        if (fim == -1) {
            fim = json.indexOf("}", inicio);
        }

        return json.substring(inicio, fim).trim();
    }
}