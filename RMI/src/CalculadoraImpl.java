import java.rmi.RemoteException;

public class CalculadoraImpl implements ICalculadora {

    @Override
    public int sumar(int a, int b) throws RemoteException {

        System.out.println("Ejecutando suma remota");

        return a + b;
    }
}