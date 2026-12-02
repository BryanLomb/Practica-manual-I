import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {
    public static void main(String[] args) throws Exception {

        Registry registry = LocateRegistry.getRegistry("localhost", 1099);

        ICalculadora iCalculadora = (ICalculadora) registry.lookup("ICalculadora");

        int resultado = iCalculadora.sumar(5, 3);

        System.out.println("Resultado: " + resultado);
    }
}
