package task4;
import org.json.JSONArray;
    import org.json.JSONObject;

    import java.io.IOException;
    import java.net.URI;
    import java.net.URISyntaxException;
    import java.net.http.HttpClient;
    import java.net.http.HttpRequest;
    import java.net.http.HttpResponse;
    import java.time.Duration;

    public class Main4 {
        public static void main(String[] args) {
            HttpClient client = HttpClient.newHttpClient();
            try {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(new URI("https://cbu.uz/uz/arkhiv-kursov-valyut/json/"))
                        .GET()
                        .timeout(Duration.ofSeconds(4))
                        .build();

                try {
                    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                    System.out.println(response.statusCode());


                    JSONArray jsonArray = new JSONArray(response.body());


                    for (int i = 0; i <jsonArray.length() ; i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        System.out.println(jsonObject.getString("CcyNm_UZ")+"-->:"+jsonObject.getString("Rate"));
                    }

                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            }

        }
    }

