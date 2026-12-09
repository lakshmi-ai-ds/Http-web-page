import java.net.*;
import java.io.*;

public class HttpWebPage {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.google.com");
            HttpURLConnection con =
                (HttpURLConnection) url.openConnection();

            con.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            con.disconnect();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
