import java.io.IOException;
import java.net.ConnectException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Scanner;

public class ClienteHTTP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce URL: ");
        String url = sc.nextLine();

        HttpClient cliente = HttpClient.newHttpClient();

        try {
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .timeout(Duration.ofSeconds(4))
                    .build();
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());

            int codigo = respuesta.statusCode();
            System.out.println("Código de estado: " + codigo);
            System.out.println("Caracteres: " + respuesta.body().length());

            if (codigo >= 200 && codigo < 300) {
                System.out.println("Éxito");
            } else if (codigo >= 300 && codigo < 400) {
                System.out.println("Redirección");
            } else if (codigo >= 400 && codigo < 500) {
                System.out.println("Error del cliente");
            } else if (codigo >= 500 && codigo < 600) {
                System.out.println("Error del servidor");
            }

            if (codigo == 200) {
                Files.writeString(Path.of("pagina.html"), respuesta.body());
                System.out.println("HTML guardado en pagina.html");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("La URL está mal escrita. Debe empezar por http:// o https://");
        } catch (HttpTimeoutException e) {
            System.out.println("Tiempo agotado: el servidor tarda demasiado");
        } catch (ConnectException e) {
            System.out.println("No se pudo conectar. Revisa la dirección o tu conexión");
        } catch (IOException e) {
            System.out.println("Error de red o al guardar el archivo "+e);
        } catch (InterruptedException e) {
            System.out.println("Petición interrumpida");
        }
    }
}