import java.io.IOException;

public class ClienteRPC {
    public static void main(String[] args) {
        
        ICalculadora calculadora = new ClienteStub("localhost", 5000);

        try {

            System.out.println("7 + 5 = " + calculadora.sumar(7, 5));
            System.out.println("10 / 4 = " + calculadora.dividir(10, 4));
            System.out.println("1 / 0 = " + calculadora.dividir(1, 0));

        } catch (IllegalArgumentException e) {

            System.out.println("Error remoto: " + e.getMessage());

        } catch (IOException e) {

            System.out.println("Error de red: " + e.getMessage());
            
        }
    }
}
