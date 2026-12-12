package cafestock.servicio;

import cafestock.modelo.Venta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** HU-A4 · Lógica de negocio para el reporte de ventas por rango de fechas. */
public class ReporteVentasServicio {

    private static final int LIMITE_TOP_PRODUCTOS = 5;
    private static final String MENSAJE_SIN_VENTAS = "No hay ventas en ese período";
    private static final String MENSAJE_FECHAS_OBLIGATORIAS = "Las fechas inicial y final son obligatorias.";
    private static final String MENSAJE_FECHAS_INVERTIDAS = "La fecha inicial no puede ser posterior a la fecha final.";

    public double calcularTotalVentas(List<Venta> ventas, LocalDate fechaInicial, LocalDate fechaFinal) {
        double total = 0.0;
        for (Venta venta : filtrarVentasEnRango(ventas, fechaInicial, fechaFinal)) {
            total += venta.getTotal();
        }
        return total;
    }

    public Map<String, Integer> top5(List<Venta> ventas, Map<String, String> nombresPorCodigo,
            LocalDate fechaInicial, LocalDate fechaFinal) {
        Map<String, Integer> unidadesPorProducto = acumularUnidadesPorProducto(
                filtrarVentasEnRango(ventas, fechaInicial, fechaFinal), nombresPorCodigo);
        List<String> productosOrdenados = ordenarProductosPorCantidadYNombre(unidadesPorProducto);

        Map<String, Integer> resultado = new LinkedHashMap<>();
        int limite = Math.min(LIMITE_TOP_PRODUCTOS, productosOrdenados.size());
        for (int i = 0; i < limite; i++) {
            String nombre = productosOrdenados.get(i);
            resultado.put(nombre, unidadesPorProducto.get(nombre));
        }
        return resultado;
    }

    public String validarRangoFechas(LocalDate fechaInicial, LocalDate fechaFinal) {
        if (fechaInicial == null || fechaFinal == null) {
            return MENSAJE_FECHAS_OBLIGATORIAS;
        }
        if (fechaInicial.isAfter(fechaFinal)) {
            return MENSAJE_FECHAS_INVERTIDAS;
        }
        return null;
    }

    public String obtenerMensajeSinVentas(List<Venta> ventas, LocalDate fechaInicial, LocalDate fechaFinal) {
        if (filtrarVentasEnRango(ventas, fechaInicial, fechaFinal).isEmpty()) {
            return MENSAJE_SIN_VENTAS;
        }
        return null;
    }

    private Map<String, Integer> acumularUnidadesPorProducto(List<Venta> ventasEnRango,
            Map<String, String> nombresPorCodigo) {
        Map<String, Integer> unidadesPorProducto = new LinkedHashMap<>();
        for (Venta venta : ventasEnRango) {
            String nombre = obtenerNombreProducto(venta.getCodigoProducto(), nombresPorCodigo);
            unidadesPorProducto.put(nombre, unidadesPorProducto.getOrDefault(nombre, 0) + venta.getCantidad());
        }
        return unidadesPorProducto;
    }

    private String obtenerNombreProducto(String codigoProducto, Map<String, String> nombresPorCodigo) {
        if (nombresPorCodigo == null) {
            return codigoProducto;
        }
        return nombresPorCodigo.getOrDefault(codigoProducto, codigoProducto);
    }

    private List<String> ordenarProductosPorCantidadYNombre(Map<String, Integer> unidadesPorProducto) {
        List<String> productosOrdenados = new ArrayList<>(unidadesPorProducto.keySet());
        productosOrdenados.sort((nombreA, nombreB) -> {
            int comparacionUnidades = Integer.compare(
                    unidadesPorProducto.get(nombreB),
                    unidadesPorProducto.get(nombreA));
            return comparacionUnidades != 0 ? comparacionUnidades : nombreA.compareTo(nombreB);
        });
        return productosOrdenados;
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