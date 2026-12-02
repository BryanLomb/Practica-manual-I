import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerTCP {
    public static void main(String[] args) {

        // Se crea un servidor TCP que escucha al puerto 5000
        try (ServerSocket servidor = new ServerSocket(5000)){
            
            System.out.println("Servidor esperando en puerto 5000...");

            // Bloque la conexion mientras espera otra, cuando un cliente se conecta, devuelve un Socket que representa esa conexión
            try (Socket cliente = servidor.accept()){

                System.out.println("Cliente conectado!");

                //Se permite leer bytes que llegan del cliente y la salida enviar bytes hacia el 
                InputStream flujoEntrada = cliente.getInputStream();
                OutputStream flujoSalida = cliente.getOutputStream();

                //Aqui envolvemos los flujos
                DataInputStream entrada = new DataInputStream(flujoEntrada);
                DataOutputStream salida = new DataOutputStream(flujoSalida);

                // readUTF() lee la cadena enviada con ese formato
                String mensaje = entrada.readUTF();

                System.out.println("Mensaje recibido: " + mensaje);

                // writeUTF()Se escribe la cadena con ese formato
                salida.writeUTF("Hola señor cliente!");

                // Se fuerza la salida de los datos almacenados en buferes de Java
                salida.flush();
            }

        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}