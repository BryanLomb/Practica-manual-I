public class CalculadoraImpl implements ICalculadora{
    
    @Override 
    public double sumar(double a, double b){
        return a + b;
    }

    @Override 
    public double dividir(double a, double b){

        if(b == 0){
            throw new IllegalArgumentException("Division entre cero");
        }

        return a / b;

    }

}
