import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class Protocolo {
    
    private static final int MAX_BYTES = 1024;

    private Protocolo() {}

    public static void enviar( DataOutputStream salida, String mensaje) throws IOException{

        byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);

        if (datos.length == 0 || datos.length > MAX_BYTES) {
            throw new IOException("Longitud de mensaje invalida");
        }

        //Primero para saber cuantos bytes enviaremos
        salida.writeInt(datos.length);

        //Despues enviamos los datos
        salida.write(datos);
        salida.flush();

        }
    
        public static String recibir(DataInputStream entrada) throws IOException {

            int b0 = entrada.read();

            if (b0 == -1) {
                return null;
            }

            //Completar los 4 bytes de la longitud
            int b1 = entrada.readUnsignedByte();
            int b2 = entrada.readUnsignedByte();
            int b3 = entrada.readUnsignedByte();

            int longitud = (b0 << 24) | (b1 << 16) | (b2 << 8) | b3;

            if (longitud <= 0 || longitud > MAX_BYTES) {
                throw new IOException("Trama invalida");
            }

            byte[] datos = new byte[longitud];

            //Leer excatamente la cantidad indicada
            entrada.readFully(datos);

            return new String(datos, StandardCharsets.UTF_8);
        }

}
