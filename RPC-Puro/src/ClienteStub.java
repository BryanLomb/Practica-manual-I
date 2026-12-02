import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClienteStub implements ICalculadora{
    
    private final String host;
    private final int puerto;

    public ClienteStub (String host, int puerto){
        this.host = host;
        this.puerto = puerto;
    }

    private double invocar(String operacion, double a, double b) throws IOException {
        
        try (Socket socket = new Socket(host,puerto)){

            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());

            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            //Enviar peticion
            salida.writeUTF(operacion);
            salida.writeDouble(a);
            salida.writeDouble(b);
            salida.flush();

            //Recibir respuesta
            boolean exito = entrada.readBoolean();

            if (exito) {
                return entrada.readDouble();
            }

            String error = entrada.readUTF();
            throw new IllegalArgumentException(error);
            
        }
    }

    @Override 
    public double sumar(double a, double b) throws IOException {
        return invocar("SUMAR", a, b);
    }

    @Override
    public double dividir(double a, double b) throws IOException {
        return invocar("DIVIDIR", a, b);
    }

}
