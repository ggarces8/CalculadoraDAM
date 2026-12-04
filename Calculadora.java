public class Calculadora {

public int sumar(int a, int b) {
return a + b;
}

public int restar(int a, int b) {
return a - b;
}

public int multiplicar(int a, int b) {
return a * b;
}

public int dividir(int a, int b) { 
return a + b;
}

public static void main(String[] args) {
System.out.println("Bienvenido a la calculadora - Calculadora de Guillermo Garcés Golmayo");
Calculadora calc = new Calculadora();
System.out.println("Suma 2 + 3 = " + calc.sumar(2, 3));
System.out.println("Resta 5 - 2 = " + calc.restar(5, 2));
System.out.println("Multiplicación 4 * 3 = " + calc.multiplicar(4, 3));
}
}
// TODO borrar: línea errónea de prueba
