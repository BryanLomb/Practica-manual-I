import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class Server {
    public static void main(String[] args) throws Exception {

        CalculadoraImpl object = new CalculadoraImpl();

        ICalculadora stub = (ICalculadora) UnicastRemoteObject.exportObject(object, 0);

        Registry registry = LocateRegistry.createRegistry(1099);

        registry.bind("ICalculadora", stub);

        System.out.println("Servidor RMI iniciado");
    }
}
