package cafestock.servicio;

import cafestock.modelo.Venta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** HU-A4 · Lógica de negocio para el reporte de ventas por rango de fechas. */
public class ReporteVentasServicio {

    public double calcularTotalVentas(List<Venta> ventas, LocalDate fechaInicial, LocalDate fechaFinal) {
        double total = 0.0;
        for (Venta venta : filtrarVentasEnRango(ventas, fechaInicial, fechaFinal)) {
            total += venta.getTotal();
        }
        return total;
    }

    public Map<String, Integer> top5(List<Venta> ventas, Map<String, String> nombresPorCodigo,
            LocalDate inicio, LocalDate fin) {
        Map<String, Integer> unidadesPorProducto = new LinkedHashMap<>();
        for (Venta venta : filtrarVentasEnRango(ventas, inicio, fin)) {
            String codigo = venta.getCodigoProducto();
            String nombre = (nombresPorCodigo != null && nombresPorCodigo.containsKey(codigo))
                    ? nombresPorCodigo.get(codigo)
                    : codigo;
            unidadesPorProducto.put(nombre, unidadesPorProducto.getOrDefault(nombre, 0) + venta.getCantidad());
        }

        List<String> productosOrdenados = new ArrayList<>(unidadesPorProducto.keySet());
        productosOrdenados.sort((nombreA, nombreB) -> {
            int comparacionUnidades = Integer.compare(
                    unidadesPorProducto.get(nombreB),
                    unidadesPorProducto.get(nombreA));
            if (comparacionUnidades != 0) {
                return comparacionUnidades;
            }
            return nombreA.compareTo(nombreB);
        });

        Map<String, Integer> resultado = new LinkedHashMap<>();
        int limite = Math.min(5, productosOrdenados.size());
        for (int i = 0; i < limite; i++) {
            String nombre = productosOrdenados.get(i);
            resultado.put(nombre, unidadesPorProducto.get(nombre));
        }
        return resultado;
    }

    public String validarRangoFechas(LocalDate fechaInicial, LocalDate fechaFinal) {
        if (fechaInicial == null || fechaFinal == null) {
            return "Las fechas inicial y final son obligatorias.";
        }
        if (fechaInicial.isAfter(fechaFinal)) {
            return "La fecha inicial no puede ser posterior a la fecha final.";
        }
        return null;
    }

    public String obtenerMensajeSinVentas(List<Venta> ventas, LocalDate fechaInicial, LocalDate fechaFinal) {
        if (filtrarVentasEnRango(ventas, fechaInicial, fechaFinal).isEmpty()) {
            return "No hay ventas en ese período";
        }
        return null;
    }

    private List<Venta> filtrarVentasEnRango(List<Venta> ventas, LocalDate fechaInicial, LocalDate fechaFinal) {
        List<Venta> ventasFiltradas = new ArrayList<>();
        if (ventas == null || validarRangoFechas(fechaInicial, fechaFinal) != null) {
            return ventasFiltradas;
        }
        for (Venta venta : ventas) {
            if (venta != null && estaDentroDelRango(venta.getFecha(), fechaInicial, fechaFinal)) {
                ventasFiltradas.add(venta);
            }
        }
        return ventasFiltradas;
    }

    private boolean estaDentroDelRango(LocalDate fecha, LocalDate fechaInicial, LocalDate fechaFinal) {
        return fecha != null && !fecha.isBefore(fechaInicial) && !fecha.isAfter(fechaFinal);
    }
    
    //Hola Mundo
}