package cafestock.servicio;

import cafestock.modelo.Venta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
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
        Map<String, Integer> unidades = new HashMap<>();
        for (Venta v : ventas) {
            if (v.getFecha().isBefore(inicio) || v.getFecha().isAfter(fin)) {
                continue;
            }
            String nombre = nombresPorCodigo.getOrDefault(v.getCodigoProducto(), v.getCodigoProducto());
            unidades.merge(nombre, v.getCantidad(), Integer::sum);
        }

        List<Map.Entry<String, Integer>> ordenados = new ArrayList<>(unidades.entrySet());
        ordenados.sort((a, b) -> {
            int porUnidades = Integer.compare(b.getValue(), a.getValue());
            return porUnidades != 0 ? porUnidades : a.getKey().compareToIgnoreCase(b.getKey());
        });

        Map<String, Integer> top = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> e : ordenados.subList(0, 5)) {
            top.put(e.getKey(), e.getValue());
        }
        return top;
    }
}