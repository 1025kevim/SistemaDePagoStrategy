// Interfaz estrategia
interface MetodoPago {
    void pagar(double cantidad);
}

// Estrategias concretas
class PagoTarjeta implements MetodoPago {
    public void pagar(double cantidad) {
        System.out.println("Pago con tarjeta: $" + cantidad);
    }
}

class PagoPayPal implements MetodoPago {
    public void pagar(double cantidad) {
        System.out.println("Pago con PayPal: $" + cantidad);
    }
}

class PagoBitcoin implements MetodoPago {
    public void pagar(double cantidad) {
        System.out.println("Pago con Bitcoin: $" + cantidad);
    }
}

// Clase que usa la estrategia
class ProcesadorPago {
    private MetodoPago metodo;

    public ProcesadorPago(MetodoPago metodo) {
        this.metodo = metodo;
    }

    public void setMetodoPago(MetodoPago metodo) {
        this.metodo = metodo;
    }

    public void procesar(double cantidad) {
        metodo.pagar(cantidad);
    }
}

// Clase principal
public class Main {
    public static void main(String[] args) {
        // Pagando con tarjeta
        MetodoPago tarjeta = new PagoTarjeta();
        ProcesadorPago procesador = new ProcesadorPago(tarjeta);
        procesador.procesar(100.0);

        // Cambiando a PayPal
        MetodoPago paypal = new PagoPayPal();
        procesador.setMetodoPago(paypal);
        procesador.procesar(150.0);

        // Ahora con Bitcoin
        MetodoPago bitcoin = new PagoBitcoin();
        procesador.setMetodoPago(bitcoin);
        procesador.procesar(200.0);
    }
}
