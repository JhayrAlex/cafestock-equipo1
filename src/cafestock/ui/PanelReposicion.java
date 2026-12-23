package cafestock.ui;

import cafestock.datos.ProductoRepositorio;
import cafestock.datos.VentaRepositorio;
import cafestock.modelo.Producto;
import cafestock.modelo.Venta;
import cafestock.servicio.CalculadoraReposicion;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/** HU-A5 · Pestaña de sugerencia de reposición. */
public class PanelReposicion extends JPanel {

    private final ProductoRepositorio productoRepo;
    private final VentaRepositorio ventaRepo;
    private final CalculadoraReposicion calculadora = new CalculadoraReposicion();
    private final JTextField txtDias = new JTextField(5);
    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"Producto", "Vendidos últimos 7 días", "Stock actual", "Unidades a pedir"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    public PanelReposicion(ProductoRepositorio productoRepo, VentaRepositorio ventaRepo) {
        this.productoRepo = productoRepo;
        this.ventaRepo = ventaRepo;

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel superior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        superior.add(new JLabel("Días hasta el próximo pedido (1 a 30):"));
        superior.add(txtDias);
        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.addActionListener(e -> calcular());
        superior.add(btnCalcular);

        add(superior, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
    }

    private void calcular() {
        int dias;
        try {
            dias = Integer.parseInt(txtDias.getText().trim());
        } catch (NumberFormatException ex) {
            advertir("Ingrese un número de días entre 1 y 30.");
            return;
        }
        String error = calculadora.validarDias(dias);
        if (error != null) {
            advertir(error);
            return;
        }

        try {
            LocalDate hoy = LocalDate.now();
            LocalDate desde = hoy.minusDays(6);

            Map<String, Integer> vendidas = new HashMap<>();
            for (Venta v : ventaRepo.listar()) {
                if (!v.getFecha().isBefore(desde) && !v.getFecha().isAfter(hoy)) {
                    vendidas.merge(v.getCodigoProducto(), v.getCantidad(), Integer::sum);
                }
            }

            modelo.setRowCount(0);
            for (Producto p : productoRepo.listar()) {
                int vendidos = vendidas.getOrDefault(p.getCodigo(), 0);
                int pedir = calculadora.unidadesAPedir(vendidos, dias, p.getStock());
                modelo.addRow(new Object[]{p.getNombre(), vendidos, p.getStock(), pedir});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "No se pudieron leer los datos: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    //YA QUIERO DORMIR, MALDITA DEYSI
    private void advertir(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato no válido", JOptionPane.WARNING_MESSAGE);
    }
}