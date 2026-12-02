import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ICalculadora extends Remote {
    int sumar(int a, int b) throws RemoteException;
}
