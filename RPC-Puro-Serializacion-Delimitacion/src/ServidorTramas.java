import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTramas {
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5000)) {

            System.out.println("Servidor escuchando el puerto 5000");

            while (true) {
                try (Socket cliente = server.accept()) {

                    cliente.setSoTimeout(5000);

                    DataInputStream entrada = new DataInputStream(cliente.getInputStream());

                    DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

                    String mensaje;

                    // Recibir varias operaciones en la misma conexion
                    while ((mensaje = Protocolo.recibir(entrada)) != null) {

                        System.out.println("Recibido: " + mensaje);

                        // String respuesta = procesar(mensaje);

                        // Protocolo.enviar(salida, respuesta);
                    }

                } catch (IOException e) {
                    System.out.println("Error con cliente: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error servidor: " + e.getMessage());
        }
    }
}
