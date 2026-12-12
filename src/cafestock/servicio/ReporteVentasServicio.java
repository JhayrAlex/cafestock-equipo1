package cafestock.servicio;

import cafestock.modelo.Venta;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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

    public Map<String, Integer> top5(List<Venta> ventas, Map<String, String> nombresPorCodigo,
            LocalDate inicio, LocalDate fin) {
        return new LinkedHashMap<>();
    }

    public String validarRangoFechas(LocalDate fechaInicial, LocalDate fechaFinal) {
        if (fechaInicial.isAfter(fechaFinal)) {
            return "La fecha inicial no puede ser posterior a la fecha final.";
        }
        return null;
    }

    public String obtenerMensajeSinVentas(List<Venta> ventas, LocalDate fechaInicial, LocalDate fechaFinal) {
        for (Venta v : ventas) {
            LocalDate fecha = v.getFecha();
            if (!fecha.isBefore(fechaInicial) && !fecha.isAfter(fechaFinal)) {
                return null;
            }
        }
        return "No hay ventas en ese período";
    }
}