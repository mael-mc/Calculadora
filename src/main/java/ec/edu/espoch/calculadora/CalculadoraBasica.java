
package ec.edu.espoch.calculadora;

public class CalculadoraBasica {
    public String marca;
    public String color;
    public String modelo;
    
    
    public double sumar (double numUno, double numDos){
        
        return numUno + numDos;
    }
    
    public void imprimirDatos( CalculadoraCientifica calCien){
        double a = calCien.dimension;
        System.out.println("a");
    }
}
