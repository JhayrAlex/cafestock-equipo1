package cafestock.servicio;

import cafestock.modelo.Venta;

import java.time.LocalDate;
import java.util.List;

/** HU-A5 · Lógica de negocio para la sugerencia de reposición de productos. */
public class CalculadoraReposicion {

    private static final int DIAS_MINIMOS = 1;
    private static final int DIAS_MAXIMOS = 30;
    private static final int DIAS_VENTANA = 7;
    private static final String MENSAJE_DIAS_FUERA_DE_RANGO = "Ingrese un número de días entre 1 y 30.";

    public String validarDias(int dias) {
        if (dias < DIAS_MINIMOS || dias > DIAS_MAXIMOS) {
            return MENSAJE_DIAS_FUERA_DE_RANGO;
        }
        return null;
    }

    public int unidadesAPedir(int vendidasEn7Dias, int diasHastaPedido, int stock) {
        double unidadesNecesarias = calcularPromedioDiario(vendidasEn7Dias) * diasHastaPedido;
        return Math.max(0, (int) Math.ceil(unidadesNecesarias - stock));
    }

    public int unidadesVendidasUltimos7Dias(List<Venta> ventas, String codigoProducto, LocalDate hoy) {
        LocalDate desde = hoy.minusDays(DIAS_VENTANA - 1);
        int total = 0;
        for (Venta venta : ventas) {
            if (esDelProductoYEstaEnVentana(venta, codigoProducto, desde, hoy)) {
                total += venta.getCantidad();
            }
        }
        return total;
    }

    private double calcularPromedioDiario(int vendidasEnVentana) {
        return vendidasEnVentana / (double) DIAS_VENTANA;
    }

    private boolean esDelProductoYEstaEnVentana(Venta venta, String codigoProducto,
            LocalDate desde, LocalDate hasta) {
        LocalDate fecha = venta.getFecha();
        return venta.getCodigoProducto().equals(codigoProducto)
                && !fecha.isBefore(desde) && !fecha.isAfter(hasta);
    }
}