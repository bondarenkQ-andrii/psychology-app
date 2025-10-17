/*
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class GoogleFormCreator {
    public static void main(String[] args) {
        try {
            // URL веб-додатку
            URL url = new URL("https://script.google.com/macros/s/AKfycbxmkc16-X6CkY3_moK5hCCibR07md1LuLr54uWuTf8BpbjATcuzKIZ3w6_ffBkswbgw6g/exec");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // Встановити метод POST
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            // Тіло запиту
            String jsonInput = "{ \"name\": \"Опитування\", \"categories\": [\"Агресія\", \"Довіра\"] }";

            // Надсилання запиту
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = jsonInput.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            // Отримання відповіді
            int code = connection.getResponseCode();
            System.out.println("Response Code: " + code);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}*/
