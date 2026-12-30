package contable;

public class Facturacion {
  public static double calcular(double subtotal, double descuento) {
    double base = subtotal - descuento;
    double iva = base * 0.15D;
    return base + iva;
  }
}
