package cafestock.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

/** HU-A4 · Panel de Reporte de ventas (solo componentes visuales, integrado en pestaña). */
public class PanelReporteVentas extends JPanel {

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

    public PanelReporteVentas() {
        construirPanel();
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
}
