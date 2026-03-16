package main;

public class Ejercicio4 {

    public static double calcularDescuento(String tipoCliente, double montoCompra) {
        double descuento;

        switch (tipoCliente) {
            case "NORMAL":
                descuento = montoCompra * 0.05;
                break;

            case "VIP":
                descuento = montoCompra * 0.10;
                break;

            case "EMPRESA":
                descuento = montoCompra * 0.15;
                break;

            case "SOCIO":
                descuento = montoCompra * 0.20;
                break;

            default:
                descuento = 0;
        }

        return descuento;
    }

    public static void main(String[] args) {

        double compra = 100;
        String tipo = "VIP";

        double descuento = calcularDescuento(tipo, compra);

        System.out.println("Monto de compra: " + compra);
        System.out.println("Tipo de cliente: " + tipo);
        System.out.println("Descuento aplicado: " + descuento);
    }
}