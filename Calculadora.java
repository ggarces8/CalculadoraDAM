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

public static void main(String[] args) {
Calculadora calc = new Calculadora();
System.out.println("Suma 2 + 3 = " + calc.sumar(2, 3));
System.out.println("Restar 5 - 2 = " + calc.restar(5, 2));
System.out.println("Multiplicar 4 * 3 = " calc.multiplicar(4, 3));
}
}
