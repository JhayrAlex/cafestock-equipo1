package cafestock.servicio;

import cafestock.modelo.Venta;

import java.time.LocalDate;
import java.util.List;

/** HU-A4 · Lógica de negocio para el reporte de ventas por rango de fechas. */
public class ReporteVentasServicio {

    public double calcularTotalVentas(List<Venta> ventas, LocalDate fechaInicial, LocalDate fechaFinal) {
        double total = 0.0;
        for (Venta v : ventas) {
            LocalDate fecha = v.getFecha();
            if (!fecha.isBefore(fechaInicial) && !fecha.isAfter(fechaFinal)) {
                total += v.getTotal();
            }
        }
        return total;
    }
}