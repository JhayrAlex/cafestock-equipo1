package cafestock.servicio;
import cafestock.modelo.Venta;

import java.time.LocalDate;
import java.util.List;

public class CalculadoraReposicion {
    private static final int DIAS_VENTANA = 7;

    public String validarDias(int dias) {
        if (dias < 1 || dias > 30) {
            return "Ingrese un número de días entre 1 y 30.";
        }
        return null;
    }

    public int unidadesAPedir(int vendidasEn7Dias, int diasHastaPedido, int stock) {
        return Math.max(0, (int) Math.ceil(vendidasEn7Dias / 7.0 * diasHastaPedido - stock));
    }

    public int unidadesVendidasUltimos7Dias(List<Venta> ventas, String codigoProducto, LocalDate hoy) {
        LocalDate desde = hoy.minusDays(DIAS_VENTANA - 1);
        int total = 0;
        for (Venta venta : ventas) {
            LocalDate fecha = venta.getFecha();
            if (venta.getCodigoProducto().equals(codigoProducto)
                    && !fecha.isBefore(desde) && !fecha.isAfter(hoy)) {
                total += venta.getCantidad();
            }
        }
        return total;
    }
}
