package ec.edu.espoch.calculadora;

public class Calculadora {

    public static void main(String[] args) {
        CalculadoraBasica calculadoraUno = new CalculadoraBasica();
        double resp = calculadoraUno.sumar(5.5, 7.8);
        System.out.println("respuesta: " + resp);
        
        CalculadoraCientifica calculadoracienUno = new CalculadoraCientifica();
        calculadoracienUno.dimension = 5.7;
        calculadoracienUno.numeroFunciones = 8;
        
        
    }
}
