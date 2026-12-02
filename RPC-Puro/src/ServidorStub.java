import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ServidorStub {

    private final ICalculadora servicio;

    public ServidorStub(ICalculadora servicio){
        this.servicio = servicio;
    }

    public void atender(Socket socket) throws IOException{

        try (socket; 
            DataInputStream entrada = new DataInputStream(socket.getInputStream()); 
            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());) {

                String operacion = entrada.readUTF();
                double a = entrada.readDouble();
                double b = entrada.readDouble();

                try {
                    double resultado = switch (operacion){
                        case "SUMAR" -> servicio.sumar(a, b);
                        case "DIVIDIR" -> servicio.dividir(a, b);
                        default -> throw new IllegalArgumentException("Operacion desconocida" );
                    };

                    salida.writeBoolean(true);
                    salida.writeDouble(resultado);

                } catch (IllegalArgumentException e) {
                    
                    salida.writeBoolean(false);
                    salida.writeUTF(e.getMessage());

                }

                salida.flush();
            }
    }
}
