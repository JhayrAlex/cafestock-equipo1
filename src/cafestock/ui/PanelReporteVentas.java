package cafestock.ui;

import cafestock.datos.ProductoRepositorio;
import cafestock.datos.VentaRepositorio;
import cafestock.modelo.Producto;
import cafestock.modelo.Venta;
import cafestock.servicio.ReporteVentasServicio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** HU-A4 · Panel de Reporte de ventas conectado a ReporteVentasServicio (integrado en pestaña). */
public class PanelReporteVentas extends JPanel {

    private final ProductoRepositorio productoRepo;
    private final VentaRepositorio ventaRepo;
    private final ReporteVentasServicio servicio = new ReporteVentasServicio();

    private final JTextField txtFechaInicial = new JTextField(LocalDate.now().withDayOfMonth(1).toString(), 10);
    private final JTextField txtFechaFinal = new JTextField(LocalDate.now().toString(), 10);
    private final JButton btnGenerar = new JButton("Generar reporte");
    private final JLabel lblTotal = new JLabel("$ 0.00");
    private final JLabel lblAlerta = new JLabel(" ");

    private final DefaultTableModel modeloTop5 = new DefaultTableModel(
            new String[]{"Puesto", "Producto", "Unidades vendidas"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    public PanelReporteVentas(ProductoRepositorio productoRepo, VentaRepositorio ventaRepo) {
        this.productoRepo = productoRepo;
        this.ventaRepo = ventaRepo;
        construirPanel();
        btnGenerar.addActionListener(e -> generarReporte());
    }

    private void construirPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel filtros = new JPanel(new GridBagLayout());
        filtros.setBorder(BorderFactory.createTitledBorder("Rango de fechas"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        filtros.add(new JLabel("Fecha inicial (AAAA-MM-DD):"), c);
        c.gridx = 1;
        filtros.add(txtFechaInicial, c);

        c.gridx = 0;
        c.gridy = 1;
        filtros.add(new JLabel("Fecha final (AAAA-MM-DD):"), c);
        c.gridx = 1;
        filtros.add(txtFechaFinal, c);

        c.gridx = 1;
        c.gridy = 2;
        filtros.add(btnGenerar, c);

        c.gridx = 0;
        c.gridy = 3;
        filtros.add(new JLabel("Total vendido:"), c);
        c.gridx = 1;
        lblTotal.setFont(new Font("SansSerif", Font.BOLD, 16));
        filtros.add(lblTotal, c);

        lblAlerta.setForeground(new Color(180, 30, 30));
        lblAlerta.setFont(new Font("SansSerif", Font.BOLD, 12));

        JPanel norte = new JPanel(new BorderLayout(0, 4));
        norte.add(filtros, BorderLayout.CENTER);
        norte.add(lblAlerta, BorderLayout.SOUTH);

        JScrollPane scroll = new JScrollPane(new JTable(modeloTop5));
        scroll.setBorder(BorderFactory.createTitledBorder("Top 5 productos más vendidos"));

        add(norte, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    private void generarReporte() {
        limpiarResultados();

        LocalDate inicial;
        LocalDate fin;
        try {
            inicial = parsearFecha(txtFechaInicial.getText());
            fin = parsearFecha(txtFechaFinal.getText());
        } catch (DateTimeParseException ex) {
            lblAlerta.setText("Formato de fecha inválido. Use AAAA-MM-DD.");
            return;
        }

        String errorRango = servicio.validarRangoFechas(inicial, fin);
        if (errorRango != null) {
            lblAlerta.setText(errorRango);
            return;
        }

        List<Venta> ventas;
        Map<String, String> nombresPorCodigo = new HashMap<>();
        try {
            ventas = ventaRepo.listar();
            for (Producto p : productoRepo.listar()) {
                nombresPorCodigo.put(p.getCodigo(), p.getNombre());
            }
        } catch (IOException | RuntimeException ex) {
            lblAlerta.setText("No se pudieron cargar los datos: " + ex.getMessage());
            return;
        }

        String mensajeSinVentas = servicio.obtenerMensajeSinVentas(ventas, inicial, fin);
        if (mensajeSinVentas != null) {
            lblAlerta.setText(mensajeSinVentas);
            return;
        }

        double total = servicio.calcularTotalVentas(ventas, inicial, fin);
        lblTotal.setText(String.format(Locale.US, "$ %.2f", total));

        int puesto = 1;
        for (Map.Entry<String, Integer> fila : servicio.top5(ventas, nombresPorCodigo, inicial, fin).entrySet()) {
            modeloTop5.addRow(new Object[]{puesto++, fila.getKey(), fila.getValue()});
        }
    }

    private LocalDate parsearFecha(String texto) {
        String limpio = texto == null ? "" : texto.trim();
        if (limpio.isEmpty()) {
            return null; // el servicio responde "fechas obligatorias"
        }
        return LocalDate.parse(limpio);
    }

    private void limpiarResultados() {
        lblAlerta.setText(" ");
        lblTotal.setText("$ 0.00");
        modeloTop5.setRowCount(0);
    }
}
