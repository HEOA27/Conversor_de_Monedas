import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class EjemploGson {
    public static void main(String[] args) {
        // Crear un objeto Map para serializar
        Map<String, Object> datos = new HashMap<>();
        datos.put("nombre", "Juan");
        datos.put("edad", 30);
        datos.put("activo", true);

        // Crear instancia de Gson
        Gson gson = new Gson();

        // Serializar el objeto a JSON
        String json = gson.toJson(datos);
        System.out.println("JSON serializado: " + json);

        // Deserializar el JSON a un Map
        Map deserializado = gson.fromJson(json, Map.class);
        System.out.println("Objeto deserializado: " + deserializado);

        // Consumo de la API ExchangeRate-API
        try {
            String apiKey = "da0ba9c8be05ba02311b5c72"; // Tu clave de API
            String urlStr = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/USD";
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // Parsear el JSON con Gson
                Map respuesta = gson.fromJson(response.toString(), Map.class);
                System.out.println("Respuesta de la API:");
                System.out.println(respuesta);

                // Mostrar solo las tasas de cambio
                Map rates = (Map) respuesta.get("conversion_rates");
                System.out.println("Tasas de cambio desde USD:");
                System.out.println(rates);
            } else {
                System.out.println("Error en la solicitud. Código: " + responseCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
