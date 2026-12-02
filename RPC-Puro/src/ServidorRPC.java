import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorRPC {
    public static void main(String[] args) {
        
        ICalculadora servicio = new CalculadoraImpl();
        ServidorStub stub = new ServidorStub(servicio);

        try (ServerSocket server = new ServerSocket(5000)){

            System.out.println("Servidor RPC escuchando ...");

            while (true) {
                
                Socket cliente = server.accept();
                System.out.println("Cliente conectado!");

                try {
                    stub.atender(cliente);
                } catch (IOException e) {
                    System.out.println("Error de comunicacion: " + e.getMessage());
                }
            }
            
        } catch (IOException e) {
            System.out.println("Error del servidor: " + e.getMessage());
        }

    }
}
