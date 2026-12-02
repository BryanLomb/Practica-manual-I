import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientTCP {
    public static void main(String[] args) {
        // se establece una conexion TCP con el programa que se escucha en el puerto establecido
        try (Socket socket = new Socket("localhost", 5000)){

            System.out.println("Conectado al servidor..");

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());

            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            salida.writeUTF("Hola servidor, soy el cliente Java");
            salida.flush();

            String respuesta = entrada.readUTF();

            System.out.println("Respuesta: " + respuesta);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}